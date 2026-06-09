package com.maxi.sistema_bancario.service;

import com.maxi.sistema_bancario.model.Cuenta;

import java.util.List;

public interface CuentaService {

    Cuenta crearCuenta(Cuenta cuenta);

    List<Cuenta> listarCuentas();

    Cuenta buscarCuenta(Long id);

    Cuenta depositar(Long id, Double monto);

    Cuenta retirar(Long id, Double monto);

    Cuenta transferir(Long origenId, Long destinoId, Double monto);
}
