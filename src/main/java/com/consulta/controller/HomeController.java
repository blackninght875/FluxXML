package com.consulta.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.consulta.Model.Entrada;
import com.consulta.Repostiry.EntradaRepository;
import com.consulta.Services.EntradaMigrationService;
import com.consulta.Services.LogService; // Importar LogService
import com.consulta.Services.EnvironmentService; // Importar EnvironmentService

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.springframework.http.HttpStatus;

@Controller
@RequestMapping("/migracion")
public class HomeController {

    private static final Logger log = LoggerFactory.getLogger(HomeController.class);

    private final EntradaMigrationService service;
    private final EntradaRepository repo;
    private final LogService logService; // Inyectar LogService
    private final EnvironmentService environmentService; // Inyectar EnvironmentService

    // Constructor actualizado
    public HomeController(EntradaMigrationService service, EntradaRepository repo, LogService logService, EnvironmentService environmentService) {
        this.service = service;
        this.repo = repo;
        this.logService = logService;
        this.environmentService = environmentService;
    }

    @GetMapping
    public String index(Model model,
                        @RequestParam(value = "ok", required = false) String ok,
                        @RequestParam(value = "msg", required = false) String msg) {
        log.info("Accediendo a la página de inicio. ok={}, msg={}", ok, msg);
        long total = repo.count();
        long migratedCount = 0;
        try {
            migratedCount = logService.countMigratedRecords();
        } catch (IOException e) {
            log.error("Error al contar los registros migrados.", e);
        }
        model.addAttribute("pendientes", -1);
        model.addAttribute("total", total);
        model.addAttribute("migratedCount", migratedCount); // Add migrated count to model
        model.addAttribute("currentEnvironment", environmentService.getCurrentEnvironment()); // Add current environment
        model.addAttribute("ok", ok);
        model.addAttribute("msg", msg);
        return "home";
    }

    @PostMapping("/uno")
    public String migrarUno(@RequestParam("id") Integer id) {
        log.info("Solicitud de migración para ID: {}", id);
        boolean done = service.migrateById(id);
        String msg = done ? ("Migrado ID " + id) : ("Sin cambio para ID " + id);
        log.info("Resultado de migración para ID {}: {}", id, msg);
        return "redirect:/migracion?ok=" + String.valueOf(done) + "&msg=" + encode(msg);
    }

    @PostMapping("/todos")
    public String migrarTodos() {
        log.info("Solicitud de migración de todos los registros.");
        int n = service.migrateAll();
        String msg = "Migrados: " + n;
        log.info("Resultado de migración de todos los registros: {}", msg);
        return "redirect:/migracion?ok=true&msg=" + encode(msg);
    }

    @PostMapping("/uploadCsv")
    public String uploadCsvForMigration(@RequestParam("file") MultipartFile file, RedirectAttributes attributes) {
        log.info("Solicitud de carga de archivo CSV. Nombre: {}, Tamaño: {}", file.getOriginalFilename(), file.getSize());
        if (file.isEmpty()) {
            log.warn("Intento de carga de archivo CSV vacío.");
            return "redirect:/migracion?ok=false&msg=" + encode("Error: Archivo CSV vacío.");
        }
        try {
            int migratedCount = service.migrateFromCsv(file);
            log.info("Migración desde CSV completada. Registros migrados: {}", migratedCount);
            return "redirect:/migracion?ok=true&msg=" + encode("Migración desde CSV completada. Registros migrados: " + migratedCount);
        } catch (IOException e) {
            log.error("Error al procesar el archivo CSV: {}", e.getMessage(), e);
            return "redirect:/migracion?ok=false&msg=" + encode("Error al procesar el archivo CSV: " + e.getMessage());
        } catch (Exception e) {
            log.error("Error inesperado durante la migración desde CSV: {}", e.getMessage(), e);
            return "redirect:/migracion?ok=false&msg=" + encode("Error inesperado durante la migración desde CSV.");
        }
    }

    @GetMapping("/logs")
    public ResponseEntity<String> getMigrationLogs() {
        log.info("Solicitud de descarga de logs de migración.");
        try {
            String logs = logService.getMigrationLogs();
            return ResponseEntity.ok()
                    .header("Content-Disposition", "attachment; filename=\"migration_logs.txt\"")
                    .body(logs);
        } catch (IOException e) {
            log.error("Error al leer los logs de migración", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error al leer el archivo de logs.");
        }
    }

    private String encode(String s) {
        return URLEncoder.encode(s, StandardCharsets.UTF_8);
    }

    @GetMapping("/lastIdPreview")
    public ResponseEntity<Map<String, String>> getLastIdPreview() {
        log.info("Solicitud de vista previa del último ID migrado.");
        Map<String, String> response = new HashMap<>();
        try {
            Integer lastMigratedId = logService.getLastMigratedId();
            if (lastMigratedId != null) {
                Optional<Entrada> lastEntrada = repo.findById(lastMigratedId);
                if (lastEntrada.isPresent()) {
                    Entrada entrada = lastEntrada.get();
                    response.put("id", entrada.getId().toString());
                    response.put("contenidoXml", entrada.getContenidoXml());
                    log.info("Último registro migrado encontrado. ID: {}", entrada.getId());
                    return ResponseEntity.ok(response);
                } else {
                    response.put("error", "El último ID migrado (" + lastMigratedId + ") no se encontró en la base de datos.");
                    log.warn("El último ID migrado ({}) no se encontró en la base de datos.", lastMigratedId);
                    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
                }
            } else {
                response.put("error", "No se encontró ningún ID migrado en los logs.");
                log.warn("No se encontró ningún ID migrado en los logs.");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            }
        } catch (IOException e) {
            log.error("Error al leer el último ID migrado de los logs.", e);
            response.put("error", "Error interno al leer los logs de migración.");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PostMapping("/switch-env")
    public String switchEnvironment(@RequestParam("env") String env) {
        log.info("Cambiando entorno a: {}", env);
        environmentService.setEnvironment(env);
        return "redirect:/migracion";
    }
}
