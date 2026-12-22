package com.uisrael.tallermotos.dominio.entidades;

import java.util.List;
import java.util.Optional;

// Puerto del dominio: lo implementa el adaptador de infraestructura
public interface INotificacionRepositorio {
	Notificacion guardar(Notificacion notificacion);
	List<Notificacion> listarPorCliente(int clienteId);
}
