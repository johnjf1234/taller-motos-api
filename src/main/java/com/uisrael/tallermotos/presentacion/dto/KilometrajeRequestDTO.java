package com.uisrael.tallermotos.presentacion.dto;

import jakarta.validation.constraints.*;

import lombok.Data;

@Data
public class KilometrajeRequestDTO {
	@NotNull @PositiveOrZero
	private Integer kilometraje;
	@NotNull @Positive
	private Integer kmMensual;
}
