package com.duoc.backendS6.dto;

import java.time.LocalDateTime;

public record RegistroMedicoResponse(
		Long id,
		Long citaId,
		LocalDateTime fechaAtencion,
		String diagnostico,
		String tratamiento,
		String medicamentos,
		String notas,
		Long facturaId) {
}
