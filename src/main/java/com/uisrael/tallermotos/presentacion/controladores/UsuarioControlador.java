package com.uisrael.tallermotos.presentacion.controladores;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.uisrael.tallermotos.aplicacion.casosuso.entrada.IUsuarioUseCase;
import com.uisrael.tallermotos.dominio.entidades.Rol;
import com.uisrael.tallermotos.presentacion.dto.UsuarioRequestDTO;
import com.uisrael.tallermotos.presentacion.dto.UsuarioResponseDTO;
import com.uisrael.tallermotos.presentacion.mapeadores.IUsuarioDtoMapper;

import jakarta.validation.Valid;

// El ADMINISTRADOR crea, modifica y elimina técnicos (y demás usuarios) y revisa sus requerimientos
@RestController
@RequestMapping("/api/usuarios")
public class UsuarioControlador {
	private final IUsuarioUseCase usuarioUseCase;
	private final IUsuarioDtoMapper mapper;

	public UsuarioControlador(IUsuarioUseCase usuarioUseCase, IUsuarioDtoMapper mapper) {
		this.usuarioUseCase = usuarioUseCase;
		this.mapper = mapper;
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public UsuarioResponseDTO crear(@RequestHeader("X-Usuario-Id") Integer usuarioId, @Valid @RequestBody UsuarioRequestDTO request) {
		usuarioUseCase.verificarRol(usuarioId, Rol.ADMINISTRADOR);
		return mapper.toResponse(usuarioUseCase.crear(mapper.toDomain(request)));
	}

	@GetMapping
	public List<UsuarioResponseDTO> listar(@RequestHeader("X-Usuario-Id") Integer usuarioId, @RequestParam Rol rol) {
		usuarioUseCase.verificarRol(usuarioId, Rol.ADMINISTRADOR);
		return mapper.toResponseList(usuarioUseCase.listarPorRol(rol));
	}

	@PutMapping("/{id}")
	public UsuarioResponseDTO modificar(@RequestHeader("X-Usuario-Id") Integer usuarioId, @PathVariable int id,
			@Valid @RequestBody UsuarioRequestDTO r) {
		usuarioUseCase.verificarRol(usuarioId, Rol.ADMINISTRADOR);
		return mapper.toResponse(usuarioUseCase.actualizar(id, r.getNombre(), r.getEmail(), r.getTelefono()));
	}

	@DeleteMapping("/{id}")
	public Map<String, String> eliminar(@RequestHeader("X-Usuario-Id") Integer usuarioId, @PathVariable int id) {
		usuarioUseCase.verificarRol(usuarioId, Rol.ADMINISTRADOR);
		return Map.of("mensaje", usuarioUseCase.eliminar(id));
	}

	@GetMapping("/{tecnicoId}/requerimientos")
	public Map<String, Object> requerimientos(@RequestHeader("X-Usuario-Id") Integer usuarioId, @PathVariable int tecnicoId) {
		usuarioUseCase.verificarRol(usuarioId, Rol.ADMINISTRADOR);
		return Map.of("tecnicoId", tecnicoId, "totalRequerimientos", usuarioUseCase.contarRequerimientos(tecnicoId));
	}
}
