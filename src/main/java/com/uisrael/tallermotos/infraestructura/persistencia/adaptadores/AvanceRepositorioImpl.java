package com.uisrael.tallermotos.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;


import com.uisrael.tallermotos.dominio.entidades.Avance;
import com.uisrael.tallermotos.dominio.entidades.IAvanceRepositorio;
import com.uisrael.tallermotos.infraestructura.persistencia.mapeadores.IAvanceJpaMapper;
import com.uisrael.tallermotos.infraestructura.repositorio.IAvanceJpaRepository;

public class AvanceRepositorioImpl implements IAvanceRepositorio {
	private final IAvanceJpaRepository jpa;
	private final IAvanceJpaMapper mapper;

	public AvanceRepositorioImpl(IAvanceJpaRepository jpa, IAvanceJpaMapper mapper) {
		this.jpa = jpa;
		this.mapper = mapper;
	}

	@Override
	public Avance guardar(Avance avance) {
		return mapper.toDomain(jpa.save(mapper.toEntity(avance)));
	}

	@Override
	public List<Avance> listarPorCita(int citaId) {
		return jpa.buscarPorCita(citaId).stream().map(mapper::toDomain).toList();
	}
}
