package com.duoc.backendS6.dto;

import jakarta.validation.constraints.NotBlank;

public record VeterinarioRequest(@NotBlank String nombre, String especialidad, Boolean activo) {
}
