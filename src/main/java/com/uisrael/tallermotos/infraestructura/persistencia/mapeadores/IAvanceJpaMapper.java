package com.uisrael.tallermotos.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.uisrael.tallermotos.dominio.entidades.Avance;
import com.uisrael.tallermotos.infraestructura.persistencia.jpa.CitaJpa;
import com.uisrael.tallermotos.infraestructura.persistencia.jpa.AvanceJpa;

@Mapper(componentModel = "spring")
public interface IAvanceJpaMapper {

	@Mapping(target = "citaId", source = "cita.idCita")
	Avance toDomain(AvanceJpa entidad);

	@Mapping(target = "cita", source = "citaId")
	AvanceJpa toEntity(Avance dominio);

	default CitaJpa citaDesdeId(Integer id) {
		if (id == null) return null;
		CitaJpa e = new CitaJpa();
		e.setIdCita(id);
		return e;
	}
}
