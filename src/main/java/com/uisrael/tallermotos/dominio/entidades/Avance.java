package com.uisrael.tallermotos.dominio.entidades;

import java.math.BigDecimal;
import java.time.LocalDateTime;

// Entidad de dominio: sin Spring ni JPA
public class Avance {
	private Integer idAvance;
	private String descripcion;
	private String repuesto;
	private Integer cantidad;
	private BigDecimal costo;
	private String foto;
	private LocalDateTime fecha;
	private Integer citaId;

	// El técnico reporta el avance: repuesto utilizado (opcional) y foto (opcional)
	public static Avance crear(Integer citaId, String descripcion, String repuesto, Integer cantidad, BigDecimal costo, String foto) {
		if (descripcion == null || descripcion.isBlank()) throw new IllegalArgumentException("La descripción del avance es obligatoria");
		Avance a = new Avance();
		a.citaId = citaId;
		a.descripcion = descripcion;
		a.repuesto = repuesto;
		a.cantidad = cantidad;
		a.costo = costo;
		a.foto = foto;
		a.fecha = LocalDateTime.now();
		return a;
	}

	public Integer getIdAvance() { return idAvance; }
	public void setIdAvance(Integer idAvance) { this.idAvance = idAvance; }
	public String getDescripcion() { return descripcion; }
	public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
	public String getRepuesto() { return repuesto; }
	public void setRepuesto(String repuesto) { this.repuesto = repuesto; }
	public Integer getCantidad() { return cantidad; }
	public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }
	public BigDecimal getCosto() { return costo; }
	public void setCosto(BigDecimal costo) { this.costo = costo; }
	public String getFoto() { return foto; }
	public void setFoto(String foto) { this.foto = foto; }
	public LocalDateTime getFecha() { return fecha; }
	public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }
	public Integer getCitaId() { return citaId; }
	public void setCitaId(Integer citaId) { this.citaId = citaId; }
}
