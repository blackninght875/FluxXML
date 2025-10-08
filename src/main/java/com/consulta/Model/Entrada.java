package com.consulta.Model;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "Entradas")
public class Entrada {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id")
    private Integer id;

    @Column(name = "Id_Oficina")
    private Integer idOficina;

    @Column(name = "Fecha_Entrada_Real")
    private LocalDateTime fechaEntradaReal;

    @Column(name = "Numero_Entrada")
    private Integer numeroEntrada;

    @Column(name = "Subindice")
    private Integer subindice;

    @Column(name = "Modo_Presentacion")
    private Integer modoPresentacion;

    @Column(name = "Destino_Entrada")
    private Integer destinoEntrada;

    @Column(name = "Tipo_Tramite")
    private Integer tipoTramite;

    @Column(name = "Id_Accion_Fecha_Vencimiento")
    private Integer idAccionFechaVencimiento;

    @Column(name = "Id_Presentante")
    private Long idPresentante;

    @Column(name = "Presentante_Nombre")
    private String presentanteNombre;

    @Column(name = "Presentante_Primer_Apellido")
    private String presentantePrimerApellido;

    @Column(name = "Presentante_Segundo_Apellido")
    private String presentanteSegundoApellido;

    @Column(name = "Presentante_Apellidos")
    private String presentanteApellidos;

    @Column(name = "Presentante_Tipo_Identificacion")
    private String presentanteTipoIdentificacion;

    @Column(name = "Presentante_Numero_Identificacion")
    private String presentanteNumeroIdentificacion;

    @Column(name = "Id_Notario")
    private Long idNotario;

    @Column(name = "Notario_Nombre")
    private String notarioNombre;

    @Column(name = "Notario_Primer_Apellido")
    private String notarioPrimerApellido;

    @Column(name = "Notario_Segundo_Apellido")
    private String notarioSegundoApellido;

    @Column(name = "Notario_Apellidos")
    private String notarioApellidos;

    @Column(name = "Notario_Tipo_Identificacion")
    private String notarioTipoIdentificacion;

    @Column(name = "Notario_Numero_Identificacion")
    private String notarioNumeroIdentificacion;

    @Column(name = "Fecha_Presentacion")
    private LocalDateTime fechaPresentacion;

    @Column(name = "Observaciones")
    private String observaciones;

    @Column(name = "Id_Entrada_Original")
    private Long idEntradaOriginal;

    @Column(name = "Fecha_Termino")
    private LocalDateTime fechaTermino;

    @Column(name = "Id_Reserva")
    private Integer idReserva;

    @Column(name = "Id_Persona_Responsable")
    private Long idPersonaResponsable;

    @Column(name = "Id_Registrador_Encargado")
    private Long idRegistradorEncargado;

    @Column(name = "Id_Preparador_Encargado")
    private Long idPreparadorEncargado;

    @Column(name = "Id_Accion_Estado_Actual")
    private Integer idAccionEstadoActual;

    @Column(name = "Id_Calificacion_Actual")
    private Integer idCalificacionActual;

    @Column(name = "Accion_Reserva_En_Curso")
    private Integer accionReservaEnCurso;

    @Column(name = "Año")
    private Integer anio;

    @Column(name = "Id_Subdireccion_RPP_Destino")
    private Integer idSubdireccionRppDestino;

    @Column(name = "Notario_Numero_Notario")
    private Integer notarioNumeroNotario;

    @Column(name = "Id_Primer_Aviso_Preventivo")
    private Long idPrimerAvisoPreventivo;

    @Column(name = "Id_Segundo_Aviso_Preventivo")
    private Long idSegundoAvisoPreventivo;

    @Column(name = "Id_Forma_Entrega")
    private Integer idFormaEntrega;

    @Column(name = "Presentante_Tipo_Tratamiento")
    private String presentanteTipoTratamiento;

    @Column(name = "Notario_Tipo_Tratamiento")
    private String notarioTipoTratamiento;

    @Column(name = "Cod_Imp")
    private String codImp;

    @Column(name = "Reduccion_Global")
    private Integer reduccionGlobal;

    @Column(name = "Id_Notaria")
    private Integer idNotaria;

    @Column(name = "Numero_Entrada_Sistema_Anterior")
    private String numeroEntradaSistemaAnterior;

    @Column(name = "Id_Accion_Nivel_Atencion")
    private Integer idAccionNivelAtencion;

    @Column(name = "Id_Entidad")
    private Integer idEntidad;

    @Column(name = "Id_Persona_Entrega")
    private Long idPersonaEntrega;

    @Column(name = "Subnumero")
    private Integer subnumero;

    @Column(name = "Id_Calificacion_En_Curso")
    private Integer idCalificacionEnCurso;

  

    @Column(name = "Id_Interes_Legitimo")
    private Integer idInteresLegitimo;

    @Column(name = "Correo_Notificaciones")
    private String correoNotificaciones;

    @Column(name = "Contenido_XML")
    private String contenidoXml;

    @Column(name = "Id_Oficina_Origen")
    private Integer idOficinaOrigen;

    @Column(name = "Utiliza_Tramites")
    private Integer utilizaTramites;

    @Column(name = "Utiliza_Documentos_Entrada")
    private Integer utilizaDocumentosEntrada;

    @Column(name = "Utiliza_Ingresos")
    private Integer utilizaIngresos;

    @Column(name = "Utiliza_Participantes")
    private Integer utilizaParticipantes;

    @Column(name = "Por_Categorias")
    private Integer porCategorias;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Integer getIdOficina() {
		return idOficina;
	}

	public void setIdOficina(Integer idOficina) {
		this.idOficina = idOficina;
	}

	public LocalDateTime getFechaEntradaReal() {
		return fechaEntradaReal;
	}

	public void setFechaEntradaReal(LocalDateTime fechaEntradaReal) {
		this.fechaEntradaReal = fechaEntradaReal;
	}

	public Integer getNumeroEntrada() {
		return numeroEntrada;
	}

	public void setNumeroEntrada(Integer numeroEntrada) {
		this.numeroEntrada = numeroEntrada;
	}

	public Integer getSubindice() {
		return subindice;
	}

	public void setSubindice(Integer subindice) {
		this.subindice = subindice;
	}

	public Integer getModoPresentacion() {
		return modoPresentacion;
	}

	public void setModoPresentacion(Integer modoPresentacion) {
		this.modoPresentacion = modoPresentacion;
	}

	public Integer getDestinoEntrada() {
		return destinoEntrada;
	}

	public void setDestinoEntrada(Integer destinoEntrada) {
		this.destinoEntrada = destinoEntrada;
	}

	public Integer getTipoTramite() {
		return tipoTramite;
	}

	public void setTipoTramite(Integer tipoTramite) {
		this.tipoTramite = tipoTramite;
	}

	public Integer getIdAccionFechaVencimiento() {
		return idAccionFechaVencimiento;
	}

	public void setIdAccionFechaVencimiento(Integer idAccionFechaVencimiento) {
		this.idAccionFechaVencimiento = idAccionFechaVencimiento;
	}

	public Long getIdPresentante() {
		return idPresentante;
	}

	public void setIdPresentante(Long idPresentante) {
		this.idPresentante = idPresentante;
	}

	public String getPresentanteNombre() {
		return presentanteNombre;
	}

	public void setPresentanteNombre(String presentanteNombre) {
		this.presentanteNombre = presentanteNombre;
	}

	public String getPresentantePrimerApellido() {
		return presentantePrimerApellido;
	}

	public void setPresentantePrimerApellido(String presentantePrimerApellido) {
		this.presentantePrimerApellido = presentantePrimerApellido;
	}

	public String getPresentanteSegundoApellido() {
		return presentanteSegundoApellido;
	}

	public void setPresentanteSegundoApellido(String presentanteSegundoApellido) {
		this.presentanteSegundoApellido = presentanteSegundoApellido;
	}

	public String getPresentanteApellidos() {
		return presentanteApellidos;
	}

	public void setPresentanteApellidos(String presentanteApellidos) {
		this.presentanteApellidos = presentanteApellidos;
	}

	public String getPresentanteTipoIdentificacion() {
		return presentanteTipoIdentificacion;
	}

	public void setPresentanteTipoIdentificacion(String presentanteTipoIdentificacion) {
		this.presentanteTipoIdentificacion = presentanteTipoIdentificacion;
	}

	public String getPresentanteNumeroIdentificacion() {
		return presentanteNumeroIdentificacion;
	}

	public void setPresentanteNumeroIdentificacion(String presentanteNumeroIdentificacion) {
		this.presentanteNumeroIdentificacion = presentanteNumeroIdentificacion;
	}

	public Long getIdNotario() {
		return idNotario;
	}

	public void setIdNotario(Long idNotario) {
		this.idNotario = idNotario;
	}

	public String getNotarioNombre() {
		return notarioNombre;
	}

	public void setNotarioNombre(String notarioNombre) {
		this.notarioNombre = notarioNombre;
	}

	public String getNotarioPrimerApellido() {
		return notarioPrimerApellido;
	}

	public void setNotarioPrimerApellido(String notarioPrimerApellido) {
		this.notarioPrimerApellido = notarioPrimerApellido;
	}

	public String getNotarioSegundoApellido() {
		return notarioSegundoApellido;
	}

	public void setNotarioSegundoApellido(String notarioSegundoApellido) {
		this.notarioSegundoApellido = notarioSegundoApellido;
	}

	public String getNotarioApellidos() {
		return notarioApellidos;
	}

	public void setNotarioApellidos(String notarioApellidos) {
		this.notarioApellidos = notarioApellidos;
	}

	public String getNotarioTipoIdentificacion() {
		return notarioTipoIdentificacion;
	}

	public void setNotarioTipoIdentificacion(String notarioTipoIdentificacion) {
		this.notarioTipoIdentificacion = notarioTipoIdentificacion;
	}

	public String getNotarioNumeroIdentificacion() {
		return notarioNumeroIdentificacion;
	}

	public void setNotarioNumeroIdentificacion(String notarioNumeroIdentificacion) {
		this.notarioNumeroIdentificacion = notarioNumeroIdentificacion;
	}

	public LocalDateTime getFechaPresentacion() {
		return fechaPresentacion;
	}

	public void setFechaPresentacion(LocalDateTime fechaPresentacion) {
		this.fechaPresentacion = fechaPresentacion;
	}

	public String getObservaciones() {
		return observaciones;
	}

	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}

	public Long getIdEntradaOriginal() {
		return idEntradaOriginal;
	}

	public void setIdEntradaOriginal(Long idEntradaOriginal) {
		this.idEntradaOriginal = idEntradaOriginal;
	}

	public LocalDateTime getFechaTermino() {
		return fechaTermino;
	}

	public void setFechaTermino(LocalDateTime fechaTermino) {
		this.fechaTermino = fechaTermino;
	}

	public Integer getIdReserva() {
		return idReserva;
	}

	public void setIdReserva(Integer idReserva) {
		this.idReserva = idReserva;
	}

	public Long getIdPersonaResponsable() {
		return idPersonaResponsable;
	}

	public void setIdPersonaResponsable(Long idPersonaResponsable) {
		this.idPersonaResponsable = idPersonaResponsable;
	}

	public Long getIdRegistradorEncargado() {
		return idRegistradorEncargado;
	}

	public void setIdRegistradorEncargado(Long idRegistradorEncargado) {
		this.idRegistradorEncargado = idRegistradorEncargado;
	}

	public Long getIdPreparadorEncargado() {
		return idPreparadorEncargado;
	}

	public void setIdPreparadorEncargado(Long idPreparadorEncargado) {
		this.idPreparadorEncargado = idPreparadorEncargado;
	}

	public Integer getIdAccionEstadoActual() {
		return idAccionEstadoActual;
	}

	public void setIdAccionEstadoActual(Integer idAccionEstadoActual) {
		this.idAccionEstadoActual = idAccionEstadoActual;
	}

	public Integer getIdCalificacionActual() {
		return idCalificacionActual;
	}

	public void setIdCalificacionActual(Integer idCalificacionActual) {
		this.idCalificacionActual = idCalificacionActual;
	}

	public Integer getAccionReservaEnCurso() {
		return accionReservaEnCurso;
	}

	public void setAccionReservaEnCurso(Integer accionReservaEnCurso) {
		this.accionReservaEnCurso = accionReservaEnCurso;
	}

	public Integer getAnio() {
		return anio;
	}

	public void setAnio(Integer anio) {
		this.anio = anio;
	}

	public Integer getIdSubdireccionRppDestino() {
		return idSubdireccionRppDestino;
	}

	public void setIdSubdireccionRppDestino(Integer idSubdireccionRppDestino) {
		this.idSubdireccionRppDestino = idSubdireccionRppDestino;
	}

	public Integer getNotarioNumeroNotario() {
		return notarioNumeroNotario;
	}

	public void setNotarioNumeroNotario(Integer notarioNumeroNotario) {
		this.notarioNumeroNotario = notarioNumeroNotario;
	}

	public Long getIdPrimerAvisoPreventivo() {
		return idPrimerAvisoPreventivo;
	}

	public void setIdPrimerAvisoPreventivo(Long idPrimerAvisoPreventivo) {
		this.idPrimerAvisoPreventivo = idPrimerAvisoPreventivo;
	}

	public Long getIdSegundoAvisoPreventivo() {
		return idSegundoAvisoPreventivo;
	}

	public void setIdSegundoAvisoPreventivo(Long idSegundoAvisoPreventivo) {
		this.idSegundoAvisoPreventivo = idSegundoAvisoPreventivo;
	}

	public Integer getIdFormaEntrega() {
		return idFormaEntrega;
	}

	public void setIdFormaEntrega(Integer idFormaEntrega) {
		this.idFormaEntrega = idFormaEntrega;
	}

	public String getPresentanteTipoTratamiento() {
		return presentanteTipoTratamiento;
	}

	public void setPresentanteTipoTratamiento(String presentanteTipoTratamiento) {
		this.presentanteTipoTratamiento = presentanteTipoTratamiento;
	}

	public String getNotarioTipoTratamiento() {
		return notarioTipoTratamiento;
	}

	public void setNotarioTipoTratamiento(String notarioTipoTratamiento) {
		this.notarioTipoTratamiento = notarioTipoTratamiento;
	}

	public String getCodImp() {
		return codImp;
	}

	public void setCodImp(String codImp) {
		this.codImp = codImp;
	}

	public Integer getReduccionGlobal() {
		return reduccionGlobal;
	}

	public void setReduccionGlobal(Integer reduccionGlobal) {
		this.reduccionGlobal = reduccionGlobal;
	}

	public Integer getIdNotaria() {
		return idNotaria;
	}

	public void setIdNotaria(Integer idNotaria) {
		this.idNotaria = idNotaria;
	}

	public String getNumeroEntradaSistemaAnterior() {
		return numeroEntradaSistemaAnterior;
	}

	public void setNumeroEntradaSistemaAnterior(String numeroEntradaSistemaAnterior) {
		this.numeroEntradaSistemaAnterior = numeroEntradaSistemaAnterior;
	}

	public Integer getIdAccionNivelAtencion() {
		return idAccionNivelAtencion;
	}

	public void setIdAccionNivelAtencion(Integer idAccionNivelAtencion) {
		this.idAccionNivelAtencion = idAccionNivelAtencion;
	}

	public Integer getIdEntidad() {
		return idEntidad;
	}

	public void setIdEntidad(Integer idEntidad) {
		this.idEntidad = idEntidad;
	}

	public Long getIdPersonaEntrega() {
		return idPersonaEntrega;
	}

	public void setIdPersonaEntrega(Long idPersonaEntrega) {
		this.idPersonaEntrega = idPersonaEntrega;
	}

	public Integer getSubnumero() {
		return subnumero;
	}

	public void setSubnumero(Integer subnumero) {
		this.subnumero = subnumero;
	}

	public Integer getIdCalificacionEnCurso() {
		return idCalificacionEnCurso;
	}

	public void setIdCalificacionEnCurso(Integer idCalificacionEnCurso) {
		this.idCalificacionEnCurso = idCalificacionEnCurso;
	}


	public Integer getIdInteresLegitimo() {
		return idInteresLegitimo;
	}

	public void setIdInteresLegitimo(Integer idInteresLegitimo) {
		this.idInteresLegitimo = idInteresLegitimo;
	}

	public String getCorreoNotificaciones() {
		return correoNotificaciones;
	}

	public void setCorreoNotificaciones(String correoNotificaciones) {
		this.correoNotificaciones = correoNotificaciones;
	}

	public String getContenidoXml() {
		return contenidoXml;
	}

	public void setContenidoXml(String contenidoXml) {
		this.contenidoXml = contenidoXml;
	}

	public Integer getIdOficinaOrigen() {
		return idOficinaOrigen;
	}

	public void setIdOficinaOrigen(Integer idOficinaOrigen) {
		this.idOficinaOrigen = idOficinaOrigen;
	}


	public Integer getUtilizaTramites() {
		return utilizaTramites;
	}

	public void setUtilizaTramites(Integer utilizaTramites) {
		this.utilizaTramites = utilizaTramites;
	}

	public Integer getUtilizaDocumentosEntrada() {
		return utilizaDocumentosEntrada;
	}

	public void setUtilizaDocumentosEntrada(Integer utilizaDocumentosEntrada) {
		this.utilizaDocumentosEntrada = utilizaDocumentosEntrada;
	}

	public Integer getUtilizaIngresos() {
		return utilizaIngresos;
	}

	public void setUtilizaIngresos(Integer utilizaIngresos) {
		this.utilizaIngresos = utilizaIngresos;
	}

	public Integer getUtilizaParticipantes() {
		return utilizaParticipantes;
	}

	public void setUtilizaParticipantes(Integer utilizaParticipantes) {
		this.utilizaParticipantes = utilizaParticipantes;
	}

	public Integer getPorCategorias() {
		return porCategorias;
	}

	public void setPorCategorias(Integer porCategorias) {
		this.porCategorias = porCategorias;
	}

	@Override
	public String toString() {
		return "Entrada [id=" + id + ", idOficina=" + idOficina + ", fechaEntradaReal=" + fechaEntradaReal
				+ ", numeroEntrada=" + numeroEntrada + ", subindice=" + subindice + ", modoPresentacion="
				+ modoPresentacion + ", destinoEntrada=" + destinoEntrada + ", tipoTramite=" + tipoTramite
				+ ", idAccionFechaVencimiento=" + idAccionFechaVencimiento + ", idPresentante=" + idPresentante
				+ ", presentanteNombre=" + presentanteNombre + ", presentantePrimerApellido="
				+ presentantePrimerApellido + ", presentanteSegundoApellido=" + presentanteSegundoApellido
				+ ", presentanteApellidos=" + presentanteApellidos + ", presentanteTipoIdentificacion="
				+ presentanteTipoIdentificacion + ", presentanteNumeroIdentificacion=" + presentanteNumeroIdentificacion
				+ ", idNotario=" + idNotario + ", notarioNombre=" + notarioNombre + ", notarioPrimerApellido="
				+ notarioPrimerApellido + ", notarioSegundoApellido=" + notarioSegundoApellido + ", notarioApellidos="
				+ notarioApellidos + ", notarioTipoIdentificacion=" + notarioTipoIdentificacion
				+ ", notarioNumeroIdentificacion=" + notarioNumeroIdentificacion + ", fechaPresentacion="
				+ fechaPresentacion + ", observaciones=" + observaciones + ", idEntradaOriginal=" + idEntradaOriginal
				+ ", fechaTermino=" + fechaTermino + ", idReserva=" + idReserva + ", idPersonaResponsable="
				+ idPersonaResponsable + ", idRegistradorEncargado=" + idRegistradorEncargado
				+ ", idPreparadorEncargado=" + idPreparadorEncargado + ", idAccionEstadoActual=" + idAccionEstadoActual
				+ ", idCalificacionActual=" + idCalificacionActual + ", accionReservaEnCurso=" + accionReservaEnCurso
				+ ", anio=" + anio + ", idSubdireccionRppDestino=" + idSubdireccionRppDestino
				+ ", notarioNumeroNotario=" + notarioNumeroNotario + ", idPrimerAvisoPreventivo="
				+ idPrimerAvisoPreventivo + ", idSegundoAvisoPreventivo=" + idSegundoAvisoPreventivo
				+ ", idFormaEntrega=" + idFormaEntrega + ", presentanteTipoTratamiento=" + presentanteTipoTratamiento
				+ ", notarioTipoTratamiento=" + notarioTipoTratamiento + ", codImp=" + codImp + ", reduccionGlobal="
				+ reduccionGlobal + ", idNotaria=" + idNotaria + ", numeroEntradaSistemaAnterior="
				+ numeroEntradaSistemaAnterior + ", idAccionNivelAtencion=" + idAccionNivelAtencion + ", idEntidad="
				+ idEntidad + ", idPersonaEntrega=" + idPersonaEntrega + ", subnumero=" + subnumero
				+ ", idCalificacionEnCurso=" + idCalificacionEnCurso + ", idInteresLegitimo=" + idInteresLegitimo
				+ ", correoNotificaciones=" + correoNotificaciones + ", contenidoXml=" + contenidoXml
				+ ", idOficinaOrigen=" + idOficinaOrigen + ", utilizaTramites=" + utilizaTramites
				+ ", utilizaDocumentosEntrada=" + utilizaDocumentosEntrada + ", utilizaIngresos=" + utilizaIngresos
				+ ", utilizaParticipantes=" + utilizaParticipantes + ", porCategorias=" + porCategorias + "]";
	}

	
    
}

  


