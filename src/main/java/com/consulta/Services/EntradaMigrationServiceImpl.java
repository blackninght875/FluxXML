package com.consulta.Services;

import com.consulta.Model.Entrada;
import com.consulta.Repostiry.EntradaRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathFactory;

import org.w3c.dom.*;
import org.xml.sax.InputSource;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class EntradaMigrationServiceImpl implements EntradaMigrationService {

    private static final Logger log = LoggerFactory.getLogger(EntradaMigrationServiceImpl.class);
    private static final Logger migrationLog = LoggerFactory.getLogger("MigrationLogger");

    private final EntradaRepository entradaRepository;

    // Si quieres evitar <provincia/> y forzar <provincia></provincia>, activa esto:
    private static final boolean FORCE_OPEN_CLOSE_EMPTY_TAGS = true;
    private static final String NBSP = "\u00A0"; // espacio no separable

    public EntradaMigrationServiceImpl(EntradaRepository entradaRepository) {
        this.entradaRepository = entradaRepository;
    }

    @Override
    @Transactional
    public boolean migrateById(Integer id) {
        log.info("Intentando migrar Entrada ID {}", id);
        Optional<Entrada> opt = entradaRepository.findById(id);
        if (opt.isEmpty()) {
            log.warn("Entrada {} no encontrada", id);
            return false;
        }
        Entrada e = opt.get();
        String xml = e.getContenidoXml();
        log.debug("Contenido XML original para ID {}: {}", id, xml.length() > 500 ? xml.substring(0, 500) + "..." : xml);
        String updated = convertIfOldFormat(xml);

        if (updated != null && !updated.equals(xml)) {
            e.setContenidoXml(updated);
            entradaRepository.save(e);
            log.info("Entrada {} migrada exitosamente.", id);
            migrationLog.info("{}", id); // Log for migration file
            log.debug("Contenido XML actualizado para ID {}: {}", id, updated.length() > 500 ? updated.substring(0, 500) + "..." : updated);
            return true;
        } else {
            log.debug("Entrada {} sin cambio (ya era nuevo o no se detectó viejo).", id);
            return false;
        }
    }

    @Override
    @Transactional
    public int migrateAll() {
        log.info("Iniciando migración de todos los registros pendientes.");
        int migrated = 0;
        List<Entrada> allEntries = entradaRepository.findAll();
        log.info("Se encontraron {} registros en total para posible migración.", allEntries.size());
        for (Entrada e : allEntries) {
            log.debug("Procesando Entrada ID {} en migración masiva.", e.getId());
            String xml = e.getContenidoXml();
            String updated = convertIfOldFormat(xml);
            if (updated != null && !updated.equals(xml)) {
                e.setContenidoXml(updated);
                entradaRepository.save(e);
                migrated++;
                migrationLog.info("{}", e.getId()); // Log for migration file
                log.debug("Entrada {} migrada en lote.", e.getId());
            } else {
                log.debug("Entrada {} sin cambio en lote.", e.getId());
            }
        }
        log.info("Migración de todos los registros completada. Total de registros migrados: {}.", migrated);
        return migrated;
    }

    // ===== Conversión Viejo -> Nuevo =====

    private static final class ParseResult {
        final boolean parsed, wrapped; final Document doc;
        ParseResult(boolean p, boolean w, Document d){ this.parsed=p; this.wrapped=w; this.doc=d; }
    }

    private String convertIfOldFormat(String xml) {
        log.debug("Intentando convertir XML. XML original (truncado): {}", xml.length() > 500 ? xml.substring(0, 500) + "..." : xml);
        if (xml == null || xml.trim().isEmpty()) {
            log.debug("XML es nulo o vacío. No se realiza conversión.");
            return null;
        }

        // Si ya tiene <direccion>, no tocar
        if (xml.toLowerCase().contains("<direccion")) {
            log.debug("XML ya contiene la etiqueta <direccion>. Se asume formato nuevo, no se realiza conversión.");
            return xml;
        }

        ParseResult pr = parseXmlBestEffort(xml);
        if (!pr.parsed) {
            log.warn("No se pudo parsear el XML. No se realiza conversión.");
            return xml;
        }
        log.debug("XML parseado exitosamente. Envuelto: {}", pr.wrapped);

        XPath xp = XPathFactory.newInstance().newXPath();

        // Leer valores (vacío si no existe)
        String provincia = textOrEmpty(xp, pr, "//codificador_seleccion_simple[@nombre='Provincia']/valor/text()");
        String distrito  = textOrEmpty(xp, pr, "//codificador_seleccion_simple[@nombre='Distrito']/valor/text()");
        String correg    = textOrEmpty(xp, pr, "//texto[@nombre='Corregimiento']/valor/text()");
        String poblado   = textOrEmpty(xp, pr, "//texto[@nombre='Lugar, Poblado o Barriada']/valor/text()");
        log.debug("Valores extraídos: Provincia='{}', Distrito='{}', Corregimiento='{}', Poblado='{}'", provincia, distrito, correg, poblado);

        // Migrar si EXISTE cualquiera de los nodos viejos, aunque estén vacíos
        boolean existeAlguno =
            nodeOrNull(xp, pr, "//codificador_seleccion_simple[@nombre='Provincia']") != null ||
            nodeOrNull(xp, pr, "//codificador_seleccion_simple[@nombre='Distrito']")  != null ||
            nodeOrNull(xp, pr, "//texto[@nombre='Corregimiento']")                    != null ||
            nodeOrNull(xp, pr, "//texto[@nombre='Lugar, Poblado o Barriada']")        != null;

        if (!existeAlguno) {
            log.debug("No se detectó estructura vieja (nodos de provincia, distrito, corregimiento o poblado). No se realiza conversión.");
            return xml; // No se detectó estructura vieja
        }
        log.debug("Se detectó estructura vieja. Procediendo con la conversión.");

        Document doc = pr.doc;
        Element root = doc.getDocumentElement();

        // Tomar atributos del nodo Provincia si existen (para heredar metadata)
        Element provinciaNode = (Element) nodeOrNull(xp, pr, "//codificador_seleccion_simple[@nombre='Provincia']");
        String categoria = getAttrOrDefault(provinciaNode, "categoria", "Localización de la Vivienda");
        String obligatorio = getAttrOrDefault(provinciaNode, "obligatorio", "false");
        String editable = getAttrOrDefault(provinciaNode, "editable", "true");
        String ocultarVacio = getAttrOrDefault(provinciaNode, "ocultar_vacio", "false");
        String mostrarAlIngresar = getAttrOrDefault(provinciaNode, "mostrar_al_ingresar", "false");
        String poderBuscar = getAttrOrDefault(provinciaNode, "poder_buscar", "false");
        String etiqueta = getAttrOrDefault(provinciaNode, "etiqueta", "1.12");
        if (etiqueta.endsWith(" Provincia")) {
            etiqueta = etiqueta.replace(" Provincia", "");
        }
        log.debug("Atributos heredados de Provincia: Categoria='{}', Obligatorio='{}', Editable='{}', OcultarVacio='{}', MostrarAlIngresar='{}', PoderBuscar='{}', Etiqueta='{}'", categoria, obligatorio, editable, ocultarVacio, mostrarAlIngresar, poderBuscar, etiqueta);

        // Construir <direccion>
        Element direccion = doc.createElement("direccion");
        direccion.setAttribute("nombre", "provincia");
        direccion.setAttribute("categoria", categoria);
        direccion.setAttribute("obligatorio", obligatorio);
        direccion.setAttribute("editable", editable);
        direccion.setAttribute("ocultar_vacio", ocultarVacio);
        direccion.setAttribute("mostrar_al_ingresar", mostrarAlIngresar);
        direccion.setAttribute("poder_buscar", poderBuscar);
        direccion.setAttribute("etiqueta", etiqueta);
        log.debug("Elemento <direccion> construido.");

        // Crear <valor> con los 4 campos SIEMPRE (aunque queden vacíos)
        Element valor = doc.createElement("valor");
        appendText(doc, valor, "provincia", provincia);
        appendText(doc, valor, "distrito", distrito);
        appendText(doc, valor, "corregimiento", correg);
        appendText(doc, valor, "poblado", poblado);
        direccion.appendChild(valor);
        log.debug("Elemento <valor> con campos de dirección añadido a <direccion>.");

        // Eliminar nodos viejos
        removeNodeIfExists((Element) nodeOrNull(xp, pr, "//codificador_seleccion_simple[@nombre='Provincia']"));
        removeNodeIfExists((Element) nodeOrNull(xp, pr, "//codificador_seleccion_simple[@nombre='Distrito']"));
        removeNodeIfExists((Element) nodeOrNull(xp, pr, "//texto[@nombre='Corregimiento']"));
        removeNodeIfExists((Element) nodeOrNull(xp, pr, "//texto[@nombre='Lugar, Poblado o Barriada']"));
        log.debug("Nodos viejos de dirección eliminados.");

        // Insertar UNA sola vez: después del combobox ancla o al final del root
        Node anchor = nodeOrNull(xp, pr, "//combobox[@nombre='Recibe Pensión - Otro']");
        if (anchor != null && anchor.getParentNode() != null) {
            Node parent = anchor.getParentNode();
            Node next = anchor.getNextSibling();
            if (next != null) parent.insertBefore(direccion, next);
            else parent.appendChild(direccion);
            log.debug("Elemento <direccion> insertado después del nodo ancla.");
        } else {
            root.appendChild(direccion);
            log.debug("Elemento <direccion> insertado al final del nodo raíz.");
        }

        String convertedXml = pr.wrapped ? serializeInner(doc.getDocumentElement()) : toString(doc);
        log.debug("Conversión de XML finalizada. XML convertido (truncado): {}", convertedXml.length() > 500 ? convertedXml.substring(0, 500) + "..." : convertedXml);
        return convertedXml;
    }

    // ===== Helpers XML =====

    private ParseResult parseXmlBestEffort(String xml) {
        try {
            log.debug("Intentando parsear XML directamente.");
            Document doc = newDocumentFromString(xml, false);
            log.debug("XML parseado directamente con éxito.");
            return new ParseResult(true, false, doc);
        } catch (Exception ex) {
            log.debug("Fallo al parsear XML directamente. Intentando envolverlo en <root>...</root>. Error: {}", ex.getMessage());
            try {
                Document doc = newDocumentFromString("<root>"+xml+"</root>", false);
                log.debug("XML parseado con éxito después de envolverlo.");
                return new ParseResult(true, true, doc);
            } catch (Exception ex2) {
                log.error("Fallo al parsear XML incluso después de envolverlo. Error: {}", ex2.getMessage());
                return new ParseResult(false, false, null);
            }
        }
    }

    private Document newDocumentFromString(String xml, boolean namespaceAware) throws Exception {
        log.debug("Creando nuevo DocumentBuilder para parsear XML. NamespaceAware: {}", namespaceAware);
        DocumentBuilderFactory f = DocumentBuilderFactory.newInstance();
        f.setNamespaceAware(namespaceAware);
        try { f.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true); } catch (ParserConfigurationException ignored) { log.debug("Feature disallow-doctype-decl no soportada."); }
        try { f.setFeature("http://xml.org/sax/features/external-general-entities", false); } catch (ParserConfigurationException ignored) { log.debug("Feature external-general-entities no soportada."); }
        try { f.setFeature("http://xml.org/sax/features/external-parameter-entities", false); } catch (ParserConfigurationException ignored) { log.debug("Feature external-parameter-entities no soportada."); }
        f.setXIncludeAware(false);
        f.setExpandEntityReferences(false);
        DocumentBuilder b = f.newDocumentBuilder();
        log.debug("DocumentBuilder creado. Parseando XML.");
        return b.parse(new InputSource(new StringReader(xml)));
    }

    private String textOrEmpty(XPath xp, ParseResult pr, String expr) {
        try {
            String v = (String) xp.evaluate(expr, pr.doc, XPathConstants.STRING);
            return (v != null) ? v.trim() : "";
        } catch (Exception e) { return ""; }
    }

    private Node nodeOrNull(XPath xp, ParseResult pr, String expr) {
        try { return (Node) xp.evaluate(expr, pr.doc, XPathConstants.NODE); }
        catch (Exception e) { return null; }
    }

    private void removeNodeIfExists(Element el) {
        if (el != null && el.getParentNode() != null) el.getParentNode().removeChild(el);
    }

    private String getAttrOrDefault(Element el, String attr, String def) {
        return (el != null && el.hasAttribute(attr)) ? el.getAttribute(attr) : def;
    }

    private void appendText(Document doc, Element parent, String tag, String text) {
        Element n = doc.createElement(tag);

        // Si quieres evitar <tag/> y forzar <tag></tag>, coloca NBSP cuando el texto esté vacío
        if (FORCE_OPEN_CLOSE_EMPTY_TAGS && (text == null || text.isEmpty())) {
            n.setTextContent(NBSP);
        } else {
            n.setTextContent(text == null ? "" : text);
        }
        parent.appendChild(n);
    }

    private String toString(Document doc) {
        try {
            Transformer t = TransformerFactory.newInstance().newTransformer();
            t.setOutputProperty(OutputKeys.OMIT_XML_DECLARATION, "yes");
            t.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
            t.setOutputProperty(OutputKeys.INDENT, "no");
            StringWriter sw = new StringWriter();
            t.transform(new DOMSource(doc), new StreamResult(sw));
            return sw.toString();
        } catch (Exception e) { return null; }
    }

    private String serializeInner(Element root) {
        StringBuilder sb = new StringBuilder();
        NodeList list = root.getChildNodes();
        for (int i = 0; i < list.getLength(); i++) sb.append(nodeToString(list.item(i)));
        return sb.toString();
    }

    private String nodeToString(Node node) {
        try {
            Transformer t = TransformerFactory.newInstance().newTransformer();
            t.setOutputProperty(OutputKeys.OMIT_XML_DECLARATION, "yes");
            t.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
            t.setOutputProperty(OutputKeys.INDENT, "no");
            StringWriter sw = new StringWriter();
            t.transform(new DOMSource(node), new StreamResult(sw));
            return sw.toString();
        } catch (Exception e) { return ""; }
    }

    @Override
    @Transactional
    public int migrateFromCsv(MultipartFile file) throws IOException {
        log.info("Iniciando migración desde archivo CSV. Nombre: {}, Tamaño: {} bytes.", file.getOriginalFilename(), file.getSize());
        if (file.isEmpty()) {
            log.warn("Archivo CSV vacío recibido para migración. No se realizará ninguna acción.");
            return 0;
        }

        int migratedCount = 0;
        List<Integer> idsToMigrate = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(file.getInputStream()))) {
            String line;
            while ((line = reader.readLine()) != null) {
                log.debug("Leyendo línea del CSV: {}", line);
                try {
                    String[] parts = line.split(",");
                    if (parts.length > 0 && !parts[0].trim().isEmpty()) {
                        Integer id = Integer.parseInt(parts[0].trim());
                        idsToMigrate.add(id);
                        log.debug("ID '{}' extraído del CSV.", id);
                    } else {
                        log.warn("Línea vacía o sin ID en CSV: '{}'. Saltando.", line);
                    }
                } catch (NumberFormatException e) {
                    log.warn("Línea inválida en CSV (no es un número entero): '{}'. Saltando. Error: {}", line, e.getMessage());
                }
            }
        } catch (IOException e) {
            log.error("Error de lectura del archivo CSV: {}", e.getMessage(), e);
            throw e;
        }

        log.info("Se encontraron {} IDs en el archivo CSV para migrar.", idsToMigrate.size());

        for (Integer id : idsToMigrate) {
            if (migrateById(id)) {
                migratedCount++;
            }
        }
        log.info("Migración desde CSV completada. Total de registros migrados: {}.", migratedCount);
        return migratedCount;
    }
}
