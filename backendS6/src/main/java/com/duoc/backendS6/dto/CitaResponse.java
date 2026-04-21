package com.duoc.backendS6.dto;

import java.time.LocalDateTime;

import com.duoc.backendS6.entity.EstadoCita;

public record CitaResponse(
		Long id,
		Long animalId,
		String animalNombre,
		Long veterinarioId,
		String veterinarioNombre,
		LocalDateTime fechaHora,
		String motivo,
		EstadoCita estado,
		boolean mascotaConHistorialClinico) {
}
