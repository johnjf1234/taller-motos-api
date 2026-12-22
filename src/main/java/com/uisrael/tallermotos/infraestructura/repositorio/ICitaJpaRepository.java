package com.uisrael.tallermotos.infraestructura.repositorio;

import java.util.List;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.uisrael.tallermotos.infraestructura.persistencia.jpa.CitaJpa;

public interface ICitaJpaRepository extends JpaRepository<CitaJpa, Integer> {

	// SQL nativo
	@Query(value = "SELECT * FROM cita WHERE estado = :estado ORDER BY fecha_hora", nativeQuery = true)
	List<CitaJpa> buscarPorEstado(@Param("estado") String estado);

	@Query("SELECT c FROM CitaJpa c WHERE c.cliente.idUsuario = :clienteId ORDER BY c.fechaHora DESC")
	List<CitaJpa> buscarPorCliente(@Param("clienteId") int clienteId);

	@Query("SELECT c FROM CitaJpa c WHERE c.tecnico.idUsuario = :tecnicoId ORDER BY c.fechaHora DESC")
	List<CitaJpa> buscarPorTecnico(@Param("tecnicoId") int tecnicoId);

	@Query("SELECT COUNT(c) FROM CitaJpa c WHERE c.tecnico.idUsuario = :tecnicoId")
	long contarPorTecnico(@Param("tecnicoId") int tecnicoId);

	@Query("SELECT c.calificacionNps FROM CitaJpa c WHERE c.calificacionNps IS NOT NULL")
	List<Integer> buscarCalificaciones();
}
