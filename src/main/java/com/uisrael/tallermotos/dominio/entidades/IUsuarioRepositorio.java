package com.uisrael.tallermotos.dominio.entidades;

import java.util.List;
import java.util.Optional;

// Puerto del dominio: lo implementa el adaptador de infraestructura
public interface IUsuarioRepositorio {
	Usuario guardar(Usuario usuario);
	Optional<Usuario> buscarPorId(int id);
	List<Usuario> listarPorRol(Rol rol);
	void eliminar(int id);
}
