package com.uisrael.tallermotos.presentacion.dto;

import com.uisrael.tallermotos.dominio.entidades.Rol;

import lombok.Data;

@Data
public class UsuarioResponseDTO {
	private Integer idUsuario;
	private String nombre;
	private String email;
	private String telefono;
	private Rol rol;
	private boolean activo;
}
