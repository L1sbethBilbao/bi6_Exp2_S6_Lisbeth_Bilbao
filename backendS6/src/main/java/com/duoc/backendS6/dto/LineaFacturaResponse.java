package com.duoc.backendS6.dto;

import java.math.BigDecimal;

import com.duoc.backendS6.entity.TipoLineaFactura;

public record LineaFacturaResponse(Long id, TipoLineaFactura tipo, String descripcion, BigDecimal monto) {
}
