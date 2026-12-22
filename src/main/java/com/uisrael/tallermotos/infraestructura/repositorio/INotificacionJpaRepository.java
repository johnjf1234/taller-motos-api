package com.uisrael.tallermotos.infraestructura.repositorio;

import java.util.List;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.uisrael.tallermotos.infraestructura.persistencia.jpa.NotificacionJpa;

public interface INotificacionJpaRepository extends JpaRepository<NotificacionJpa, Integer> {

	@Query("SELECT n FROM NotificacionJpa n WHERE n.cliente.idUsuario = :clienteId ORDER BY n.fecha DESC")
	List<NotificacionJpa> buscarPorCliente(@Param("clienteId") int clienteId);
}
