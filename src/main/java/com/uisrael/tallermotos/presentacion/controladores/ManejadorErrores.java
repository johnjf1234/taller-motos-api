package com.uisrael.tallermotos.presentacion.controladores;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.uisrael.tallermotos.aplicacion.excepciones.NoEncontradoException;

@RestControllerAdvice
public class ManejadorErrores {

	@ExceptionHandler(NoEncontradoException.class)
	public ResponseEntity<Map<String, String>> noEncontrado(Exception e) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", e.getMessage()));
	}

	@ExceptionHandler(SecurityException.class)
	public ResponseEntity<Map<String, String>> sinPermiso(Exception e) {
		return ResponseEntity.status(HttpStatus.FORBIDDEN).body(Map.of("error", e.getMessage()));
	}

	@ExceptionHandler({ IllegalArgumentException.class, IllegalStateException.class, MethodArgumentNotValidException.class })
	public ResponseEntity<Map<String, String>> datosInvalidos(Exception e) {
		return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
	}
}
