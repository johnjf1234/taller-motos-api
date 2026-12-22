package com.uisrael.tallermotos.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.uisrael.tallermotos.dominio.entidades.Usuario;
import com.uisrael.tallermotos.infraestructura.persistencia.jpa.UsuarioJpa;

@Mapper(componentModel = "spring")
public interface IUsuarioJpaMapper {


	Usuario toDomain(UsuarioJpa entidad);


	UsuarioJpa toEntity(Usuario dominio);
}
