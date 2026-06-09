package com.maxi.sistema_bancario.service;


import com.maxi.sistema_bancario.exception.SaldoInsuficienteException;
import com.maxi.sistema_bancario.model.Cuenta;
import com.maxi.sistema_bancario.repository.CuentaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

    @Service
    public class CuentaServiceImp implements CuentaService {

    private final CuentaRepository cuentaRepository;

    public CuentaServiceImp(CuentaRepository cuentaRepository) {
        this.cuentaRepository = cuentaRepository;
    }

    @Override
    public Cuenta crearCuenta(Cuenta cuenta) {

        if (cuenta.getSaldo() == null) {
            cuenta.setSaldo(0.0);
        }

        return cuentaRepository.save(cuenta);
    }

    @Override
    public List<Cuenta> listarCuentas() {
        return cuentaRepository.findAll();
    }

    @Override
    public Cuenta buscarCuenta(Long id) {
        return cuentaRepository.findById(id).orElse(null);
    }



    @Override
    public Cuenta depositar(Long id, Double monto) {

        Cuenta cuenta = cuentaRepository.findById(id)
                    .orElse(null);

        if (cuenta == null) {
                return null;
        }

        cuenta.setSaldo(
                    cuenta.getSaldo() + monto
        );

        return cuentaRepository.save(cuenta);
        }

        @Override
        public Cuenta retirar(Long id, Double monto) {

            Cuenta cuenta = cuentaRepository.findById(id)
                    .orElse(null);

            if (cuenta == null) {
                return null;
            }

            if (cuenta.getSaldo() < monto) {
                throw new SaldoInsuficienteException(
                        "Saldo insuficiente");
            }

            cuenta.setSaldo(
                    cuenta.getSaldo() - monto
            );

            return cuentaRepository.save(cuenta);
        }

        @Override
        @Transactional
        public Cuenta transferir(
                Long origenId,
                Long destinoId,
                Double monto) {

            Cuenta origen = cuentaRepository.findById(origenId)
                    .orElse(null);

            Cuenta destino = cuentaRepository.findById(destinoId)
                    .orElse(null);

            if (origen == null || destino == null) {
                throw new RuntimeException(
                        "Cuenta inexistente");
            }

            if (origen.getSaldo() < monto) {
                throw new SaldoInsuficienteException(
                        "Saldo insuficiente");
            }

            origen.setSaldo(
                    origen.getSaldo() - monto
            );

            destino.setSaldo(
                    destino.getSaldo() + monto
            );

            cuentaRepository.save(origen);
            cuentaRepository.save(destino);

            return origen;
        }

    }

