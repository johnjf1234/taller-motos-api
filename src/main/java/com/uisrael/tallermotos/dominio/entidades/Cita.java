package com.uisrael.tallermotos.dominio.entidades;

import java.time.LocalDateTime;

// Entidad de dominio: sin Spring ni JPA
public class Cita {
	private Integer idCita;
	private String placa;
	private String modeloMoto;
	private Integer kilometraje;
	private Integer kmMensual;
	private String servicio;
	private LocalDateTime fechaHora;
	private Integer tiempoEstimadoMin;
	private EstadoCita estado;
	private LocalDateTime fechaInicio;
	private LocalDateTime fechaFin;
	private Integer calificacionNps;
	private String comentario;
	private Integer clienteId;
	private Integer tecnicoId;

	public static final int INTERVALO_KM = 3000;

	public static Cita agendar(Integer clienteId, String placa, String modeloMoto, Integer kilometraje, Integer kmMensual,
			String servicio, LocalDateTime fechaHora, Integer tiempoEstimadoMin) {
		if (placa == null || placa.isBlank()) throw new IllegalArgumentException("La placa es obligatoria");
		if (fechaHora == null || fechaHora.isBefore(LocalDateTime.now())) throw new IllegalArgumentException("La cita debe ser en una fecha futura");
		if (tiempoEstimadoMin == null || tiempoEstimadoMin <= 0) throw new IllegalArgumentException("El tiempo estimado debe ser mayor a 0");
		Cita c = new Cita();
		c.clienteId = clienteId;
		c.placa = placa.toUpperCase();
		c.modeloMoto = modeloMoto;
		c.kilometraje = kilometraje;
		c.kmMensual = kmMensual;
		c.servicio = servicio;
		c.fechaHora = fechaHora;
		c.tiempoEstimadoMin = tiempoEstimadoMin;
		c.estado = EstadoCita.AGENDADA;
		return c;
	}

	public void asignarTecnico(Integer tecnicoId) {
		if (estado != EstadoCita.AGENDADA && estado != EstadoCita.ASIGNADA) throw new IllegalStateException("La cita ya está " + estado);
		this.tecnicoId = tecnicoId;
		this.estado = EstadoCita.ASIGNADA;
	}

	// El técnico inicia de acuerdo a la cita: desde 30 minutos antes de la hora agendada
	public void iniciar(Integer tecnicoId) {
		validarTecnico(tecnicoId, EstadoCita.ASIGNADA);
		if (LocalDateTime.now().isBefore(fechaHora.minusMinutes(30))) throw new IllegalStateException("Aún no es la hora de la cita: " + fechaHora);
		this.fechaInicio = LocalDateTime.now();
		this.estado = EstadoCita.EN_PROCESO;
	}

	public void validarEnProceso(Integer tecnicoId) {
		validarTecnico(tecnicoId, EstadoCita.EN_PROCESO);
	}

	public void finalizar(Integer tecnicoId) {
		validarTecnico(tecnicoId, EstadoCita.EN_PROCESO);
		this.fechaFin = LocalDateTime.now();
		this.estado = EstadoCita.FINALIZADA;
	}

	private void validarTecnico(Integer tecnicoId, EstadoCita estadoEsperado) {
		if (!tecnicoId.equals(this.tecnicoId)) throw new IllegalStateException("La cita no está asignada a este técnico");
		if (estado != estadoEsperado) throw new IllegalStateException("La cita debe estar " + estadoEsperado + " y está " + estado);
	}

	public void calificar(Integer nps, String comentario) {
		if (estado != EstadoCita.FINALIZADA) throw new IllegalStateException("Solo se califican servicios finalizados");
		if (nps == null || nps < 0 || nps > 10) throw new IllegalArgumentException("La calificación NPS va de 0 a 10");
		this.calificacionNps = nps;
		this.comentario = comentario;
	}

	// Información que el cliente entrega para calcular su siguiente mantenimiento
	public void actualizarKilometraje(Integer kilometraje, Integer kmMensual) {
		if (kilometraje == null || kilometraje < 0 || kmMensual == null || kmMensual <= 0)
			throw new IllegalArgumentException("Kilometraje y recorrido mensual deben ser válidos");
		this.kilometraje = kilometraje;
		this.kmMensual = kmMensual;
	}

	public LocalDateTime fechaFinEstimada() {
		return (fechaInicio != null ? fechaInicio : fechaHora).plusMinutes(tiempoEstimadoMin);
	}

	public String puntualidad() {
		return switch (estado) {
			case AGENDADA, ASIGNADA -> "PENDIENTE DE INICIO";
			case EN_PROCESO -> LocalDateTime.now().isAfter(fechaFinEstimada()) ? "DEMORADO" : "A TIEMPO";
			case FINALIZADA -> fechaFin.isAfter(fechaFinEstimada()) ? "FINALIZADO CON RETRASO" : "FINALIZADO A TIEMPO";
		};
	}

	public Integer kmProximoMantenimiento() {
		return kilometraje == null ? null : (kilometraje / INTERVALO_KM + 1) * INTERVALO_KM;
	}

	public LocalDateTime fechaProximoMantenimiento() {
		if (kilometraje == null || kmMensual == null || kmMensual <= 0) return null;
		double meses = (double) (kmProximoMantenimiento() - kilometraje) / kmMensual;
		return LocalDateTime.now().plusDays(Math.round(meses * 30));
	}

	public Integer getIdCita() { return idCita; }
	public void setIdCita(Integer idCita) { this.idCita = idCita; }
	public String getPlaca() { return placa; }
	public void setPlaca(String placa) { this.placa = placa; }
	public String getModeloMoto() { return modeloMoto; }
	public void setModeloMoto(String modeloMoto) { this.modeloMoto = modeloMoto; }
	public Integer getKilometraje() { return kilometraje; }
	public void setKilometraje(Integer kilometraje) { this.kilometraje = kilometraje; }
	public Integer getKmMensual() { return kmMensual; }
	public void setKmMensual(Integer kmMensual) { this.kmMensual = kmMensual; }
	public String getServicio() { return servicio; }
	public void setServicio(String servicio) { this.servicio = servicio; }
	public LocalDateTime getFechaHora() { return fechaHora; }
	public void setFechaHora(LocalDateTime fechaHora) { this.fechaHora = fechaHora; }
	public Integer getTiempoEstimadoMin() { return tiempoEstimadoMin; }
	public void setTiempoEstimadoMin(Integer tiempoEstimadoMin) { this.tiempoEstimadoMin = tiempoEstimadoMin; }
	public EstadoCita getEstado() { return estado; }
	public void setEstado(EstadoCita estado) { this.estado = estado; }
	public LocalDateTime getFechaInicio() { return fechaInicio; }
	public void setFechaInicio(LocalDateTime fechaInicio) { this.fechaInicio = fechaInicio; }
	public LocalDateTime getFechaFin() { return fechaFin; }
	public void setFechaFin(LocalDateTime fechaFin) { this.fechaFin = fechaFin; }
	public Integer getCalificacionNps() { return calificacionNps; }
	public void setCalificacionNps(Integer calificacionNps) { this.calificacionNps = calificacionNps; }
	public String getComentario() { return comentario; }
	public void setComentario(String comentario) { this.comentario = comentario; }
	public Integer getClienteId() { return clienteId; }
	public void setClienteId(Integer clienteId) { this.clienteId = clienteId; }
	public Integer getTecnicoId() { return tecnicoId; }
	public void setTecnicoId(Integer tecnicoId) { this.tecnicoId = tecnicoId; }
}
