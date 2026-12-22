package com.uisrael.tallermotos.aplicacion.casosuso.impl;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import com.uisrael.tallermotos.aplicacion.casosuso.entrada.ICitaUseCase;
import com.uisrael.tallermotos.aplicacion.excepciones.NoEncontradoException;
import com.uisrael.tallermotos.dominio.entidades.*;

public class CitaUseCaseImpl implements ICitaUseCase {
	private final ICitaRepositorio citaRepositorio;
	private final IUsuarioRepositorio usuarioRepositorio;
	private final IAvanceRepositorio avanceRepositorio;
	private final INotificacionRepositorio notificacionRepositorio;

	public CitaUseCaseImpl(ICitaRepositorio citaRepositorio, IUsuarioRepositorio usuarioRepositorio,
			IAvanceRepositorio avanceRepositorio, INotificacionRepositorio notificacionRepositorio) {
		this.citaRepositorio = citaRepositorio;
		this.usuarioRepositorio = usuarioRepositorio;
		this.avanceRepositorio = avanceRepositorio;
		this.notificacionRepositorio = notificacionRepositorio;
	}

	@Override
	public Cita agendar(Cita cita) {
		Cita guardada = citaRepositorio.guardar(cita);
		notificar(guardada, "Su cita quedó agendada para " + guardada.getFechaHora());
		return guardada;
	}

	@Override
	public Cita asignarTecnico(int idCita, int tecnicoId) {
		Cita cita = obtenerPorId(idCita);
		Usuario tecnico = usuarioRepositorio.buscarPorId(tecnicoId)
				.filter(u -> u.tieneRol(Rol.TECNICO))
				.orElseThrow(() -> new NoEncontradoException("Técnico activo no encontrado: " + tecnicoId));
		cita.asignarTecnico(tecnicoId);
		Cita guardada = citaRepositorio.guardar(cita);
		notificar(guardada, "El técnico " + tecnico.getNombre() + " atenderá su moto");
		return guardada;
	}

	@Override
	public Cita iniciar(int idCita, int tecnicoId) {
		Cita cita = obtenerPorId(idCita);
		cita.iniciar(tecnicoId);
		Cita guardada = citaRepositorio.guardar(cita);
		notificar(guardada, "Su servicio inició. Entrega estimada: " + guardada.fechaFinEstimada());
		return guardada;
	}

	// El técnico reporta repuestos utilizados y/o sube una foto; el cliente recibe cómo va el servicio
	@Override
	public Avance reportarAvance(int idCita, int tecnicoId, Avance avance, String nombreFoto, byte[] foto) {
		Cita cita = obtenerPorId(idCita);
		cita.validarEnProceso(tecnicoId);
		avance.setCitaId(idCita);
		if (foto != null && foto.length > 0) avance.setFoto(guardarFoto(idCita, nombreFoto, foto));
		Avance guardado = avanceRepositorio.guardar(avance);
		notificar(cita, "Avance: " + avance.getDescripcion() + ". Su servicio va " + cita.puntualidad());
		return guardado;
	}

	@Override
	public Cita finalizar(int idCita, int tecnicoId) {
		Cita cita = obtenerPorId(idCita);
		cita.finalizar(tecnicoId);
		Cita guardada = citaRepositorio.guardar(cita);
		notificar(guardada, "Su moto está lista (" + guardada.puntualidad() + "). Del 0 al 10, ¿nos recomendaría? Califique la atención.");
		return guardada;
	}

	@Override
	public void solicitarInformacion(int idCita) {
		notificar(obtenerPorId(idCita), "Por favor indique el kilometraje actual y cuántos km recorre al mes para calcular su próximo mantenimiento");
	}

	@Override
	public Cita actualizarKilometraje(int idCita, int clienteId, Integer kilometraje, Integer kmMensual) {
		Cita cita = obtenerDelCliente(idCita, clienteId);
		cita.actualizarKilometraje(kilometraje, kmMensual);
		return citaRepositorio.guardar(cita);
	}

	@Override
	public Cita calificar(int idCita, int clienteId, Integer nps, String comentario) {
		Cita cita = obtenerDelCliente(idCita, clienteId);
		cita.calificar(nps, comentario);
		return citaRepositorio.guardar(cita);
	}

	@Override
	public Cita obtenerPorId(int idCita) {
		return citaRepositorio.buscarPorId(idCita).orElseThrow(() -> new NoEncontradoException("Cita no encontrada: " + idCita));
	}

	@Override
	public List<Cita> listarPorEstado(EstadoCita estado) { return citaRepositorio.listarPorEstado(estado); }

	@Override
	public List<Cita> listarPorCliente(int clienteId) { return citaRepositorio.listarPorCliente(clienteId); }

	@Override
	public List<Cita> listarPorTecnico(int tecnicoId) { return citaRepositorio.listarPorTecnico(tecnicoId); }

	@Override
	public List<Avance> listarAvances(int idCita) { return avanceRepositorio.listarPorCita(idCita); }

	@Override
	public List<Notificacion> listarNotificaciones(int clienteId) { return notificacionRepositorio.listarPorCliente(clienteId); }

	// NPS = % promotores (9-10) - % detractores (0-6)
	@Override
	public double calcularNps() {
		List<Integer> notas = citaRepositorio.listarCalificaciones();
		if (notas.isEmpty()) return 0;
		long promotores = notas.stream().filter(n -> n >= 9).count();
		long detractores = notas.stream().filter(n -> n <= 6).count();
		return (promotores - detractores) * 100.0 / notas.size();
	}

	private Cita obtenerDelCliente(int idCita, int clienteId) {
		Cita cita = obtenerPorId(idCita);
		if (!cita.getClienteId().equals(clienteId)) throw new SecurityException("La cita no pertenece al cliente");
		return cita;
	}

	private void notificar(Cita cita, String mensaje) {
		notificacionRepositorio.guardar(Notificacion.crear(cita.getClienteId(), cita.getIdCita(), "Cita #" + cita.getIdCita() + " (" + cita.getPlaca() + "): " + mensaje));
	}

	private String guardarFoto(int idCita, String nombre, byte[] contenido) {
		String archivo = System.currentTimeMillis() + "_" + (nombre == null ? "foto.jpg" : nombre.replaceAll("[^A-Za-z0-9._-]", "_"));
		try {
			Path carpeta = Path.of("uploads", "cita-" + idCita);
			Files.createDirectories(carpeta);
			Files.write(carpeta.resolve(archivo), contenido);
		} catch (IOException e) {
			throw new IllegalStateException("No se pudo guardar la foto");
		}
		return "/uploads/cita-" + idCita + "/" + archivo;
	}
}
