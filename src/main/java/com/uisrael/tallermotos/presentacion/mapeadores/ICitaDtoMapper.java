package com.uisrael.tallermotos.presentacion.mapeadores;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.uisrael.tallermotos.dominio.entidades.Avance;
import com.uisrael.tallermotos.dominio.entidades.Cita;
import com.uisrael.tallermotos.dominio.entidades.Notificacion;
import com.uisrael.tallermotos.presentacion.dto.*;

@Mapper(componentModel = "spring")
public interface ICitaDtoMapper {

	default Cita toDomain(CitaRequestDTO dto, Integer clienteId) {
		return Cita.agendar(clienteId, dto.getPlaca(), dto.getModeloMoto(), dto.getKilometraje(), dto.getKmMensual(),
				dto.getServicio(), dto.getFechaHora(), dto.getTiempoEstimadoMin());
	}

	@Mapping(target = "puntualidad", expression = "java(cita.puntualidad())")
	@Mapping(target = "fechaFinEstimada", expression = "java(cita.fechaFinEstimada())")
	@Mapping(target = "kmProximoMantenimiento", expression = "java(cita.kmProximoMantenimiento())")
	@Mapping(target = "fechaProximoMantenimiento", expression = "java(cita.fechaProximoMantenimiento())")
	CitaResponseDTO toResponse(Cita cita);

	List<CitaResponseDTO> toResponseList(List<Cita> citas);

	AvanceResponseDTO toResponse(Avance avance);

	List<AvanceResponseDTO> toAvanceList(List<Avance> avances);

	List<NotificacionResponseDTO> toNotificacionList(List<Notificacion> notificaciones);
}
