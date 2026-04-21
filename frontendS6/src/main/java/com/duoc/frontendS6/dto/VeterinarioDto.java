package com.duoc.frontendS6.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record VeterinarioDto(Long id, String nombre, String especialidad, boolean activo) {
}
