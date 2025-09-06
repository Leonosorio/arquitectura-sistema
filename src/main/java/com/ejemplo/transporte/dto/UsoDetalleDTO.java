package com.ejemplo.transporte.dto;

import java.math.BigDecimal;
import java.time.Instant;

public record UsoDetalleDTO(
    Long id,
    Long carId,
    String rutaNombre,
    String equipoNombre,
    String perfilDescripcion,
    Instant fecha,
    BigDecimal valor
) {}
