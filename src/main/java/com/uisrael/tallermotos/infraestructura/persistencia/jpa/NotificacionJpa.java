package com.uisrael.tallermotos.infraestructura.persistencia.jpa;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;

@Data
@Entity
@Table(name = "notificacion")
public class NotificacionJpa {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer idNotificacion;

	private String mensaje;

	private LocalDateTime fecha;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "id_cliente")
	private UsuarioJpa cliente;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "id_cita")
	private CitaJpa cita;
}
