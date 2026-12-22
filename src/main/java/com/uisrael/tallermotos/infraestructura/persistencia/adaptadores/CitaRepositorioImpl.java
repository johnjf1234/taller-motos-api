package com.uisrael.tallermotos.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;
import com.uisrael.tallermotos.dominio.entidades.EstadoCita;

import com.uisrael.tallermotos.dominio.entidades.Cita;
import com.uisrael.tallermotos.dominio.entidades.ICitaRepositorio;
import com.uisrael.tallermotos.infraestructura.persistencia.mapeadores.ICitaJpaMapper;
import com.uisrael.tallermotos.infraestructura.repositorio.ICitaJpaRepository;

public class CitaRepositorioImpl implements ICitaRepositorio {
	private final ICitaJpaRepository jpa;
	private final ICitaJpaMapper mapper;

	public CitaRepositorioImpl(ICitaJpaRepository jpa, ICitaJpaMapper mapper) {
		this.jpa = jpa;
		this.mapper = mapper;
	}

	@Override
	public Cita guardar(Cita cita) {
		return mapper.toDomain(jpa.save(mapper.toEntity(cita)));
	}

	@Override
	public Optional<Cita> buscarPorId(int id) {
		return jpa.findById(id).map(mapper::toDomain);
	}

	@Override
	public List<Cita> listarPorEstado(EstadoCita estado) {
		return jpa.buscarPorEstado(estado.name()).stream().map(mapper::toDomain).toList();
	}

	@Override
	public List<Cita> listarPorCliente(int clienteId) {
		return jpa.buscarPorCliente(clienteId).stream().map(mapper::toDomain).toList();
	}

	@Override
	public List<Cita> listarPorTecnico(int tecnicoId) {
		return jpa.buscarPorTecnico(tecnicoId).stream().map(mapper::toDomain).toList();
	}

	@Override
	public long contarPorTecnico(int tecnicoId) {
		return jpa.contarPorTecnico(tecnicoId);
	}

	@Override
	public List<Integer> listarCalificaciones() {
		return jpa.buscarCalificaciones();
	}
}
