package com.uisrael.tallermotos.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.tallermotos.aplicacion.casosuso.entrada.IUsuarioUseCase;
import com.uisrael.tallermotos.aplicacion.excepciones.NoEncontradoException;
import com.uisrael.tallermotos.dominio.entidades.ICitaRepositorio;
import com.uisrael.tallermotos.dominio.entidades.IUsuarioRepositorio;
import com.uisrael.tallermotos.dominio.entidades.Rol;
import com.uisrael.tallermotos.dominio.entidades.Usuario;

public class UsuarioUseCaseImpl implements IUsuarioUseCase {
	private final IUsuarioRepositorio usuarioRepositorio;
	private final ICitaRepositorio citaRepositorio;

	public UsuarioUseCaseImpl(IUsuarioRepositorio usuarioRepositorio, ICitaRepositorio citaRepositorio) {
		this.usuarioRepositorio = usuarioRepositorio;
		this.citaRepositorio = citaRepositorio;
	}

	@Override
	public Usuario crear(Usuario usuario) {
		return usuarioRepositorio.guardar(usuario);
	}

	@Override
	public Usuario actualizar(int id, String nombre, String email, String telefono) {
		Usuario usuario = obtenerPorId(id);
		usuario.actualizar(nombre, email, telefono);
		return usuarioRepositorio.guardar(usuario);
	}

	// Un técnico con citas no se borra (se perdería el historial): se desactiva
	@Override
	public String eliminar(int id) {
		Usuario usuario = obtenerPorId(id);
		if (usuario.getRol() == Rol.TECNICO && citaRepositorio.contarPorTecnico(id) > 0) {
			usuario.setActivo(false);
			usuarioRepositorio.guardar(usuario);
			return "El técnico tiene requerimientos: se desactivó";
		}
		usuarioRepositorio.eliminar(id);
		return "Usuario eliminado";
	}

	@Override
	public Usuario obtenerPorId(int id) {
		return usuarioRepositorio.buscarPorId(id).orElseThrow(() -> new NoEncontradoException("Usuario no encontrado: " + id));
	}

	@Override
	public List<Usuario> listarPorRol(Rol rol) {
		return usuarioRepositorio.listarPorRol(rol);
	}

	@Override
	public long contarRequerimientos(int tecnicoId) {
		return citaRepositorio.contarPorTecnico(tecnicoId);
	}

	@Override
	public Usuario verificarRol(Integer usuarioId, Rol... roles) {
		if (usuarioId == null) throw new SecurityException("Envíe el encabezado X-Usuario-Id");
		Usuario usuario = usuarioRepositorio.buscarPorId(usuarioId).orElseThrow(() -> new SecurityException("Usuario no registrado"));
		if (!usuario.tieneRol(roles)) throw new SecurityException("El rol " + usuario.getRol() + " no tiene permiso");
		return usuario;
	}
}
