package com.uisrael.tallermotos.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.uisrael.tallermotos.dominio.entidades.Notificacion;
import com.uisrael.tallermotos.infraestructura.persistencia.jpa.CitaJpa;
import com.uisrael.tallermotos.infraestructura.persistencia.jpa.UsuarioJpa;
import com.uisrael.tallermotos.infraestructura.persistencia.jpa.NotificacionJpa;

@Mapper(componentModel = "spring")
public interface INotificacionJpaMapper {

	@Mapping(target = "clienteId", source = "cliente.idUsuario")
	@Mapping(target = "citaId", source = "cita.idCita")
	Notificacion toDomain(NotificacionJpa entidad);

	@Mapping(target = "cliente", source = "clienteId")
	@Mapping(target = "cita", source = "citaId")
	NotificacionJpa toEntity(Notificacion dominio);

	default UsuarioJpa usuarioDesdeId(Integer id) {
		if (id == null) return null;
		UsuarioJpa e = new UsuarioJpa();
		e.setIdUsuario(id);
		return e;
	}

	default CitaJpa citaDesdeId(Integer id) {
		if (id == null) return null;
		CitaJpa e = new CitaJpa();
		e.setIdCita(id);
		return e;
	}
}
