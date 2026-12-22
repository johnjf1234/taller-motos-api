package com.uisrael.tallermotos.presentacion.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class AvanceResponseDTO {
	private Integer idAvance;
	private Integer citaId;
	private String descripcion;
	private String repuesto;
	private Integer cantidad;
	private BigDecimal costo;
	private String foto;
	private LocalDateTime fecha;
}
