package com.duoc.backendS6.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record FacturaResponse(
		Long id,
		String numeroFactura,
		LocalDate fechaEmision,
		BigDecimal total,
		Long registroMedicoId,
		Long citaId,
		String animalNombre,
		List<LineaFacturaResponse> lineas) {
}
