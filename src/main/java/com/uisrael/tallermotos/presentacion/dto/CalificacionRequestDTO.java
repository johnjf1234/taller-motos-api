package com.uisrael.tallermotos.presentacion.dto;

import jakarta.validation.constraints.*;

import lombok.Data;

@Data
public class CalificacionRequestDTO {
	@NotNull @Min(0) @Max(10)
	private Integer nps;
	private String comentario;
}
