package com.uisrael.tallermotos.infraestructura.repositorio;

import java.util.List;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.uisrael.tallermotos.infraestructura.persistencia.jpa.AvanceJpa;

public interface IAvanceJpaRepository extends JpaRepository<AvanceJpa, Integer> {

	@Query("SELECT a FROM AvanceJpa a WHERE a.cita.idCita = :citaId ORDER BY a.fecha")
	List<AvanceJpa> buscarPorCita(@Param("citaId") int citaId);
}
