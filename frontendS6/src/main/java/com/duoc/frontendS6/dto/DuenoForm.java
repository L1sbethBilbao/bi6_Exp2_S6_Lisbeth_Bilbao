package com.duoc.frontendS6.dto;

import jakarta.validation.constraints.NotBlank;

public record DuenoForm(
		@NotBlank String nombreCompleto,
		String email,
		String telefono,
		String direccion) {
}
