package com.uisrael.tallermotos.dominio.entidades;

import java.util.List;
import java.util.Optional;

// Puerto del dominio: lo implementa el adaptador de infraestructura
public interface ICitaRepositorio {
	Cita guardar(Cita cita);
	Optional<Cita> buscarPorId(int id);
	List<Cita> listarPorEstado(EstadoCita estado);
	List<Cita> listarPorCliente(int clienteId);
	List<Cita> listarPorTecnico(int tecnicoId);
	long contarPorTecnico(int tecnicoId);
	List<Integer> listarCalificaciones();
}
