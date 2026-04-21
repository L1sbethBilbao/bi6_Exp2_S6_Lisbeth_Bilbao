package com.duoc.backendS6.dto;

public record SessionUsuarioResponse(
		String username,
		String rol,
		Long veterinarioId,
		String veterinarioNombre) {
}
