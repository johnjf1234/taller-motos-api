package com.uisrael.tallermotos.infraestructura.persistencia.jpa;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;

@Data
@Entity
@Table(name = "avance")
public class AvanceJpa {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer idAvance;

	private String descripcion;

	private String repuesto;

	private Integer cantidad;

	@Column(precision = 10, scale = 2)
	private BigDecimal costo;

	private String foto;

	private LocalDateTime fecha;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "id_cita")
	private CitaJpa cita;
}
