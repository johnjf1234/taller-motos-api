package com.uisrael.tallermotos.infraestructura.persistencia.jpa;

import java.util.ArrayList;
import java.util.List;
import com.uisrael.tallermotos.dominio.entidades.EstadoCita;
import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;

@Data
@Entity
@Table(name = "cita")
public class CitaJpa {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer idCita;

	private String placa;

	private String modeloMoto;

	private Integer kilometraje;

	private Integer kmMensual;

	private String servicio;

	private LocalDateTime fechaHora;

	private Integer tiempoEstimadoMin;

	@Enumerated(EnumType.STRING)
	private EstadoCita estado;

	private LocalDateTime fechaInicio;

	private LocalDateTime fechaFin;

	private Integer calificacionNps;

	private String comentario;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "id_cliente")
	private UsuarioJpa cliente;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "id_tecnico")
	private UsuarioJpa tecnico;

	@ToString.Exclude
	@OneToMany(mappedBy = "cita", cascade = CascadeType.ALL)
	private List<AvanceJpa> avances = new ArrayList<>();
}
