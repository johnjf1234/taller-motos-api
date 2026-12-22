package com.uisrael.tallermotos.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.uisrael.tallermotos.dominio.entidades.Cita;
import com.uisrael.tallermotos.infraestructura.persistencia.jpa.UsuarioJpa;
import com.uisrael.tallermotos.infraestructura.persistencia.jpa.CitaJpa;

@Mapper(componentModel = "spring")
public interface ICitaJpaMapper {

	@Mapping(target = "clienteId", source = "cliente.idUsuario")
	@Mapping(target = "tecnicoId", source = "tecnico.idUsuario")
	Cita toDomain(CitaJpa entidad);

	@Mapping(target = "cliente", source = "clienteId")
	@Mapping(target = "tecnico", source = "tecnicoId")
	@Mapping(target = "avances", ignore = true)
	CitaJpa toEntity(Cita dominio);

	default UsuarioJpa usuarioDesdeId(Integer id) {
		if (id == null) return null;
		UsuarioJpa e = new UsuarioJpa();
		e.setIdUsuario(id);
		return e;
	}
}
