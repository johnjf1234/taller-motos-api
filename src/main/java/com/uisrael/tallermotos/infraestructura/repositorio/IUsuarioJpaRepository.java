package com.uisrael.tallermotos.infraestructura.repositorio;

import java.util.List;
import com.uisrael.tallermotos.dominio.entidades.Rol;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.uisrael.tallermotos.infraestructura.persistencia.jpa.UsuarioJpa;

public interface IUsuarioJpaRepository extends JpaRepository<UsuarioJpa, Integer> {

	@Query("SELECT u FROM UsuarioJpa u WHERE u.rol = :rol ORDER BY u.nombre")
	List<UsuarioJpa> buscarPorRol(@Param("rol") Rol rol);
}
