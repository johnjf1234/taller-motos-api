package com.uisrael.tallermotos.infraestructura.persistencia.jpa;

import com.uisrael.tallermotos.dominio.entidades.Rol;

import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;

@Data
@Entity
@Table(name = "usuario")
public class UsuarioJpa {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer idUsuario;

	private String nombre;

	private String email;

	private String telefono;

	@Enumerated(EnumType.STRING)
	private Rol rol;

	private boolean activo;
}
