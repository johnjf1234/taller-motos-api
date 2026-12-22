package com.uisrael.tallermotos.aplicacion.casosuso.entrada;

import java.util.List;

import com.uisrael.tallermotos.dominio.entidades.Avance;
import com.uisrael.tallermotos.dominio.entidades.Cita;
import com.uisrael.tallermotos.dominio.entidades.EstadoCita;
import com.uisrael.tallermotos.dominio.entidades.Notificacion;

public interface ICitaUseCase {
	Cita agendar(Cita cita);
	Cita asignarTecnico(int idCita, int tecnicoId);
	Cita iniciar(int idCita, int tecnicoId);
	Avance reportarAvance(int idCita, int tecnicoId, Avance avance, String nombreFoto, byte[] foto);
	Cita finalizar(int idCita, int tecnicoId);
	void solicitarInformacion(int idCita);
	Cita actualizarKilometraje(int idCita, int clienteId, Integer kilometraje, Integer kmMensual);
	Cita calificar(int idCita, int clienteId, Integer nps, String comentario);
	Cita obtenerPorId(int idCita);
	List<Cita> listarPorEstado(EstadoCita estado);
	List<Cita> listarPorCliente(int clienteId);
	List<Cita> listarPorTecnico(int tecnicoId);
	List<Avance> listarAvances(int idCita);
	List<Notificacion> listarNotificaciones(int clienteId);
	double calcularNps();
}
