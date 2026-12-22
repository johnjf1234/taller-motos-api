package com.uisrael.tallermotos.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;


import com.uisrael.tallermotos.dominio.entidades.Notificacion;
import com.uisrael.tallermotos.dominio.entidades.INotificacionRepositorio;
import com.uisrael.tallermotos.infraestructura.persistencia.mapeadores.INotificacionJpaMapper;
import com.uisrael.tallermotos.infraestructura.repositorio.INotificacionJpaRepository;

public class NotificacionRepositorioImpl implements INotificacionRepositorio {
	private final INotificacionJpaRepository jpa;
	private final INotificacionJpaMapper mapper;

	public NotificacionRepositorioImpl(INotificacionJpaRepository jpa, INotificacionJpaMapper mapper) {
		this.jpa = jpa;
		this.mapper = mapper;
	}

	@Override
	public Notificacion guardar(Notificacion notificacion) {
		return mapper.toDomain(jpa.save(mapper.toEntity(notificacion)));
	}

	@Override
	public List<Notificacion> listarPorCliente(int clienteId) {
		return jpa.buscarPorCliente(clienteId).stream().map(mapper::toDomain).toList();
	}
}
