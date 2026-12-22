package com.uisrael.tallermotos.presentacion.dto;

import java.time.LocalDateTime;

import com.uisrael.tallermotos.dominio.entidades.EstadoCita;

import lombok.Data;

@Data
public class CitaResponseDTO {
	private Integer idCita;
	private Integer clienteId;
	private Integer tecnicoId;
	private String placa;
	private String modeloMoto;
	private String servicio;
	private LocalDateTime fechaHora;
	private Integer tiempoEstimadoMin;
	private EstadoCita estado;
	private String puntualidad;
	private LocalDateTime fechaInicio;
	private LocalDateTime fechaFinEstimada;
	private LocalDateTime fechaFin;
	private Integer kilometraje;
	private Integer kmMensual;
	private Integer kmProximoMantenimiento;
	private LocalDateTime fechaProximoMantenimiento;
	private Integer calificacionNps;
	private String comentario;
}
