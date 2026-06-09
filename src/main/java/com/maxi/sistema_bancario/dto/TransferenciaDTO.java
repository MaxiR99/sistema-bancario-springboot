package com.maxi.sistema_bancario.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TransferenciaDTO {

    private Long cuentaOrigen;

    private Long cuentaDestino;

    private Double monto;
}
