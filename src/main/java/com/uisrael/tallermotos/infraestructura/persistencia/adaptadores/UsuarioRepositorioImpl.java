package com.uisrael.tallermotos.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;
import com.uisrael.tallermotos.dominio.entidades.Rol;

import com.uisrael.tallermotos.dominio.entidades.Usuario;
import com.uisrael.tallermotos.dominio.entidades.IUsuarioRepositorio;
import com.uisrael.tallermotos.infraestructura.persistencia.mapeadores.IUsuarioJpaMapper;
import com.uisrael.tallermotos.infraestructura.repositorio.IUsuarioJpaRepository;

public class UsuarioRepositorioImpl implements IUsuarioRepositorio {
	private final IUsuarioJpaRepository jpa;
	private final IUsuarioJpaMapper mapper;

	public UsuarioRepositorioImpl(IUsuarioJpaRepository jpa, IUsuarioJpaMapper mapper) {
		this.jpa = jpa;
		this.mapper = mapper;
	}

	@Override
	public Usuario guardar(Usuario usuario) {
		return mapper.toDomain(jpa.save(mapper.toEntity(usuario)));
	}

	@Override
	public Optional<Usuario> buscarPorId(int id) {
		return jpa.findById(id).map(mapper::toDomain);
	}

	@Override
	public List<Usuario> listarPorRol(Rol rol) {
		return jpa.buscarPorRol(rol).stream().map(mapper::toDomain).toList();
	}

	@Override
	public void eliminar(int id) {
		jpa.deleteById(id);
	}
}
