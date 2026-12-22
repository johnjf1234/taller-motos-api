package com.uisrael.tallermotos.infraestructura.configuracion;

import java.nio.file.Path;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import com.uisrael.tallermotos.aplicacion.casosuso.entrada.ICitaUseCase;
import com.uisrael.tallermotos.aplicacion.casosuso.entrada.IUsuarioUseCase;
import com.uisrael.tallermotos.aplicacion.casosuso.impl.CitaUseCaseImpl;
import com.uisrael.tallermotos.aplicacion.casosuso.impl.UsuarioUseCaseImpl;
import com.uisrael.tallermotos.dominio.entidades.*;
import com.uisrael.tallermotos.infraestructura.persistencia.adaptadores.*;
import com.uisrael.tallermotos.infraestructura.persistencia.mapeadores.*;
import com.uisrael.tallermotos.infraestructura.repositorio.*;

// Dominio y aplicación no dependen de Spring: los beans se declaran aquí
@Configuration
public class BeansConfig implements WebMvcConfigurer {

	@Bean
	IUsuarioRepositorio usuarioRepositorio(IUsuarioJpaRepository jpa, IUsuarioJpaMapper mapper) {
		return new UsuarioRepositorioImpl(jpa, mapper);
	}

	@Bean
	ICitaRepositorio citaRepositorio(ICitaJpaRepository jpa, ICitaJpaMapper mapper) {
		return new CitaRepositorioImpl(jpa, mapper);
	}

	@Bean
	IAvanceRepositorio avanceRepositorio(IAvanceJpaRepository jpa, IAvanceJpaMapper mapper) {
		return new AvanceRepositorioImpl(jpa, mapper);
	}

	@Bean
	INotificacionRepositorio notificacionRepositorio(INotificacionJpaRepository jpa, INotificacionJpaMapper mapper) {
		return new NotificacionRepositorioImpl(jpa, mapper);
	}

	@Bean
	IUsuarioUseCase usuarioUseCase(IUsuarioRepositorio usuarios, ICitaRepositorio citas) {
		return new UsuarioUseCaseImpl(usuarios, citas);
	}

	@Bean
	ICitaUseCase citaUseCase(ICitaRepositorio citas, IUsuarioRepositorio usuarios, IAvanceRepositorio avances,
			INotificacionRepositorio notificaciones) {
		return new CitaUseCaseImpl(citas, usuarios, avances, notificaciones);
	}

	// Primer arranque: crea el administrador (id 1)
	@Bean
	CommandLineRunner crearAdministrador(IUsuarioRepositorio usuarios) {
		return args -> {
			if (usuarios.listarPorRol(Rol.ADMINISTRADOR).isEmpty())
				usuarios.guardar(Usuario.crear("Administrador del taller", "admin@taller.com", null, Rol.ADMINISTRADOR));
		};
	}

	// Publica las fotos del avance en http://localhost:8080/uploads/...
	@Override
	public void addResourceHandlers(ResourceHandlerRegistry registry) {
		registry.addResourceHandler("/uploads/**").addResourceLocations(Path.of("uploads").toAbsolutePath().toUri().toString());
	}
}
