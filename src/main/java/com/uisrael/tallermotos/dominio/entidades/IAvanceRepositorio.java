package com.uisrael.tallermotos.dominio.entidades;

import java.util.List;
import java.util.Optional;

// Puerto del dominio: lo implementa el adaptador de infraestructura
public interface IAvanceRepositorio {
	Avance guardar(Avance avance);
	List<Avance> listarPorCita(int citaId);
}
