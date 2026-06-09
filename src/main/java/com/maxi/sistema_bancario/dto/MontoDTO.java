package com.maxi.sistema_bancario.dto;

import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MontoDTO {
    @Positive(message = "El monto debe ser mayor a cero")
    private Double monto;
}
