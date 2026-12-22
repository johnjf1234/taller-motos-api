package com.uisrael.tallermotos.dominio.entidades;

import java.time.LocalDateTime;

// Entidad de dominio: sin Spring ni JPA
public class Notificacion {
	private Integer idNotificacion;
	private String mensaje;
	private LocalDateTime fecha;
	private Integer clienteId;
	private Integer citaId;

	public static Notificacion crear(Integer clienteId, Integer citaId, String mensaje) {
		Notificacion n = new Notificacion();
		n.clienteId = clienteId;
		n.citaId = citaId;
		n.mensaje = mensaje;
		n.fecha = LocalDateTime.now();
		return n;
	}

	public Integer getIdNotificacion() { return idNotificacion; }
	public void setIdNotificacion(Integer idNotificacion) { this.idNotificacion = idNotificacion; }
	public String getMensaje() { return mensaje; }
	public void setMensaje(String mensaje) { this.mensaje = mensaje; }
	public LocalDateTime getFecha() { return fecha; }
	public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }
	public Integer getClienteId() { return clienteId; }
	public void setClienteId(Integer clienteId) { this.clienteId = clienteId; }
	public Integer getCitaId() { return citaId; }
	public void setCitaId(Integer citaId) { this.citaId = citaId; }
}
