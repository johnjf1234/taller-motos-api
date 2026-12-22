package com.uisrael.tallermotos.aplicacion.casosuso.entrada;

import java.util.List;

import com.uisrael.tallermotos.dominio.entidades.Rol;
import com.uisrael.tallermotos.dominio.entidades.Usuario;

public interface IUsuarioUseCase {
	Usuario crear(Usuario usuario);
	Usuario actualizar(int id, String nombre, String email, String telefono);
	String eliminar(int id);
	Usuario obtenerPorId(int id);
	List<Usuario> listarPorRol(Rol rol);
	long contarRequerimientos(int tecnicoId);
	Usuario verificarRol(Integer usuarioId, Rol... roles);
}
