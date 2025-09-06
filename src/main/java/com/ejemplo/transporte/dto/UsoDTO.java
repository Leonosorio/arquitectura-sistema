package com.ejemplo.transporte.dto;

import java.math.BigDecimal;
import java.time.Instant;

public record UsoDTO(
    Long id,
    Long carId,
    Long rotId,
    Long locId,
    Instant fecha,
    BigDecimal valor
) {}
