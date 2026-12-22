package com.uisrael.tallermotos.presentacion.mapeadores;

import java.util.List;

import org.mapstruct.Mapper;

import com.uisrael.tallermotos.dominio.entidades.Usuario;
import com.uisrael.tallermotos.presentacion.dto.UsuarioRequestDTO;
import com.uisrael.tallermotos.presentacion.dto.UsuarioResponseDTO;

@Mapper(componentModel = "spring")
public interface IUsuarioDtoMapper {

	default Usuario toDomain(UsuarioRequestDTO dto) {
		return Usuario.crear(dto.getNombre(), dto.getEmail(), dto.getTelefono(), dto.getRol());
	}

	UsuarioResponseDTO toResponse(Usuario usuario);

	List<UsuarioResponseDTO> toResponseList(List<Usuario> usuarios);
}
