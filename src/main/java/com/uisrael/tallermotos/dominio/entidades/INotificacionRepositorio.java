package com.uisrael.tallermotos.dominio.entidades;

import java.util.List;


// Puerto del dominio: lo implementa el adaptador de infraestructura
public interface INotificacionRepositorio {
	Notificacion guardar(Notificacion notificacion);
	List<Notificacion> listarPorCliente(int clienteId);
}
