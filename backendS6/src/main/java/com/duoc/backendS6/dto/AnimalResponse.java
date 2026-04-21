package com.duoc.backendS6.dto;

import com.duoc.backendS6.entity.EstadoAdopcion;
import com.duoc.backendS6.entity.GeneroAnimal;

public record AnimalResponse(
		Long id,
		String nombre,
		String especie,
		String raza,
		Integer edad,
		String ubicacion,
		GeneroAnimal genero,
		EstadoAdopcion estadoAdopcion,
		String fotoUrl,
		Long duenoId,
		String duenoNombre) {
}
