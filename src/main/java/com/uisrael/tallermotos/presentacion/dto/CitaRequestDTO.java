package com.uisrael.tallermotos.presentacion.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.*;

import lombok.Data;

@Data
public class CitaRequestDTO {
	@NotBlank
	private String placa;
	private String modeloMoto;
	@PositiveOrZero
	private Integer kilometraje;
	@Positive
	private Integer kmMensual;
	@NotBlank
	private String servicio;
	@NotNull @Future
	private LocalDateTime fechaHora;
	@NotNull @Positive
	private Integer tiempoEstimadoMin;
}
