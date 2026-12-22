package com.uisrael.tallermotos.presentacion.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class NotificacionResponseDTO {
	private Integer idNotificacion;
	private String mensaje;
	private LocalDateTime fecha;
}
