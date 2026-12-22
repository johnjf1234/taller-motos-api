package com.uisrael.tallermotos.presentacion.dto;

import com.uisrael.tallermotos.dominio.entidades.Rol;

import jakarta.validation.constraints.*;

import lombok.Data;

@Data
public class UsuarioRequestDTO {
	@NotBlank
	private String nombre;
	@Email
	private String email;
	private String telefono;
	@NotNull
	private Rol rol;
}
