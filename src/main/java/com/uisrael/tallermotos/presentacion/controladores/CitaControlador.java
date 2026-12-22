package com.uisrael.tallermotos.presentacion.controladores;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.uisrael.tallermotos.aplicacion.casosuso.entrada.ICitaUseCase;
import com.uisrael.tallermotos.aplicacion.casosuso.entrada.IUsuarioUseCase;
import com.uisrael.tallermotos.dominio.entidades.Avance;
import com.uisrael.tallermotos.dominio.entidades.EstadoCita;
import com.uisrael.tallermotos.dominio.entidades.Rol;
import com.uisrael.tallermotos.presentacion.dto.*;
import com.uisrael.tallermotos.presentacion.mapeadores.ICitaDtoMapper;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/citas")
public class CitaControlador {
	private final ICitaUseCase citaUseCase;
	private final IUsuarioUseCase usuarioUseCase;
	private final ICitaDtoMapper mapper;

	public CitaControlador(ICitaUseCase citaUseCase, IUsuarioUseCase usuarioUseCase, ICitaDtoMapper mapper) {
		this.citaUseCase = citaUseCase;
		this.usuarioUseCase = usuarioUseCase;
		this.mapper = mapper;
	}

	// ---------- CLIENTE
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public CitaResponseDTO agendar(@RequestHeader("X-Usuario-Id") Integer usuarioId, @Valid @RequestBody CitaRequestDTO request) {
		usuarioUseCase.verificarRol(usuarioId, Rol.CLIENTE);
		return mapper.toResponse(citaUseCase.agendar(mapper.toDomain(request, usuarioId)));
	}

	@GetMapping("/mis-citas")
	public List<CitaResponseDTO> misCitas(@RequestHeader("X-Usuario-Id") Integer usuarioId) {
		Rol rol = usuarioUseCase.verificarRol(usuarioId, Rol.CLIENTE, Rol.TECNICO).getRol();
		return mapper.toResponseList(rol == Rol.CLIENTE ? citaUseCase.listarPorCliente(usuarioId) : citaUseCase.listarPorTecnico(usuarioId));
	}

	@PutMapping("/{id}/kilometraje")
	public CitaResponseDTO actualizarKilometraje(@RequestHeader("X-Usuario-Id") Integer usuarioId, @PathVariable int id,
			@Valid @RequestBody KilometrajeRequestDTO request) {
		usuarioUseCase.verificarRol(usuarioId, Rol.CLIENTE);
		return mapper.toResponse(citaUseCase.actualizarKilometraje(id, usuarioId, request.getKilometraje(), request.getKmMensual()));
	}

	@PutMapping("/{id}/calificar")
	public CitaResponseDTO calificar(@RequestHeader("X-Usuario-Id") Integer usuarioId, @PathVariable int id,
			@Valid @RequestBody CalificacionRequestDTO request) {
		usuarioUseCase.verificarRol(usuarioId, Rol.CLIENTE);
		return mapper.toResponse(citaUseCase.calificar(id, usuarioId, request.getNps(), request.getComentario()));
	}

	@GetMapping("/notificaciones")
	public List<NotificacionResponseDTO> notificaciones(@RequestHeader("X-Usuario-Id") Integer usuarioId) {
		usuarioUseCase.verificarRol(usuarioId, Rol.CLIENTE);
		return mapper.toNotificacionList(citaUseCase.listarNotificaciones(usuarioId));
	}

	// ---------- TODOS: estado del servicio (a tiempo / demorado) y avances
	@GetMapping("/{id}")
	public CitaResponseDTO obtener(@RequestHeader("X-Usuario-Id") Integer usuarioId, @PathVariable int id) {
		usuarioUseCase.verificarRol(usuarioId, Rol.values());
		return mapper.toResponse(citaUseCase.obtenerPorId(id));
	}

	@GetMapping("/{id}/avances")
	public List<AvanceResponseDTO> avances(@RequestHeader("X-Usuario-Id") Integer usuarioId, @PathVariable int id) {
		usuarioUseCase.verificarRol(usuarioId, Rol.values());
		return mapper.toAvanceList(citaUseCase.listarAvances(id));
	}

	// ---------- ADMINISTRADOR
	@GetMapping
	public List<CitaResponseDTO> listarPorEstado(@RequestHeader("X-Usuario-Id") Integer usuarioId, @RequestParam EstadoCita estado) {
		usuarioUseCase.verificarRol(usuarioId, Rol.ADMINISTRADOR);
		return mapper.toResponseList(citaUseCase.listarPorEstado(estado));
	}

	@PutMapping("/{id}/asignar/{tecnicoId}")
	public CitaResponseDTO asignarTecnico(@RequestHeader("X-Usuario-Id") Integer usuarioId, @PathVariable int id, @PathVariable int tecnicoId) {
		usuarioUseCase.verificarRol(usuarioId, Rol.ADMINISTRADOR);
		return mapper.toResponse(citaUseCase.asignarTecnico(id, tecnicoId));
	}

	@PostMapping("/{id}/solicitar-informacion")
	public Map<String, String> solicitarInformacion(@RequestHeader("X-Usuario-Id") Integer usuarioId, @PathVariable int id) {
		usuarioUseCase.verificarRol(usuarioId, Rol.ADMINISTRADOR);
		citaUseCase.solicitarInformacion(id);
		return Map.of("mensaje", "Solicitud enviada al cliente");
	}

	@GetMapping("/nps")
	public Map<String, Double> nps(@RequestHeader("X-Usuario-Id") Integer usuarioId) {
		usuarioUseCase.verificarRol(usuarioId, Rol.ADMINISTRADOR);
		return Map.of("nps", citaUseCase.calcularNps());
	}

	// ---------- TÉCNICO
	@PutMapping("/{id}/iniciar")
	public CitaResponseDTO iniciar(@RequestHeader("X-Usuario-Id") Integer usuarioId, @PathVariable int id) {
		usuarioUseCase.verificarRol(usuarioId, Rol.TECNICO);
		return mapper.toResponse(citaUseCase.iniciar(id, usuarioId));
	}

	// form-data: descripcion, repuesto, cantidad, costo, foto (archivo)
	@PostMapping("/{id}/avances")
	@ResponseStatus(HttpStatus.CREATED)
	public AvanceResponseDTO reportarAvance(@RequestHeader("X-Usuario-Id") Integer usuarioId, @PathVariable int id,
			@RequestParam String descripcion, @RequestParam(required = false) String repuesto,
			@RequestParam(required = false) Integer cantidad, @RequestParam(required = false) BigDecimal costo,
			@RequestParam(required = false) MultipartFile foto) throws IOException {
		usuarioUseCase.verificarRol(usuarioId, Rol.TECNICO);
		Avance avance = Avance.crear(id, descripcion, repuesto, cantidad, costo, null);
		byte[] bytes = foto == null ? null : foto.getBytes();
		String nombre = foto == null ? null : foto.getOriginalFilename();
		return mapper.toResponse(citaUseCase.reportarAvance(id, usuarioId, avance, nombre, bytes));
	}

	@PutMapping("/{id}/finalizar")
	public CitaResponseDTO finalizar(@RequestHeader("X-Usuario-Id") Integer usuarioId, @PathVariable int id) {
		usuarioUseCase.verificarRol(usuarioId, Rol.TECNICO);
		return mapper.toResponse(citaUseCase.finalizar(id, usuarioId));
	}
}
