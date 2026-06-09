package com.maxi.sistema_bancario.controller;

import com.maxi.sistema_bancario.dto.MontoDTO;
import com.maxi.sistema_bancario.dto.TransferenciaDTO;
import com.maxi.sistema_bancario.model.Cuenta;
import com.maxi.sistema_bancario.service.CuentaService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cuentas")
public class CuentaController {

    private final CuentaService cuentaService;

    public CuentaController(CuentaService cuentaService) {
        this.cuentaService = cuentaService;
    }

    @PostMapping
    public Cuenta crearCuenta(
            @Valid @RequestBody Cuenta cuenta) {

        return cuentaService.crearCuenta(cuenta);
    }

    @GetMapping
    public List<Cuenta> listarCuentas() {
        return cuentaService.listarCuentas();
    }

    @GetMapping("/{id}")
    public Cuenta buscarCuenta(@PathVariable Long id) {
        return cuentaService.buscarCuenta(id);
    }

    @PostMapping("/{id}/depositar")
    public Cuenta depositar(
            @PathVariable Long id,
            @RequestBody MontoDTO dto) {

        return cuentaService.depositar(
                id,
                dto.getMonto()
        );
    }

    @PostMapping("/{id}/retirar")
    public Cuenta retirar(
            @PathVariable Long id,
            @RequestBody MontoDTO dto) {

        return cuentaService.retirar(
                id,
                dto.getMonto()
        );
    }

    @PostMapping("/transferir")
    public Cuenta transferir(
            @RequestBody TransferenciaDTO dto) {

        return cuentaService.transferir(
                dto.getCuentaOrigen(),
                dto.getCuentaDestino(),
                dto.getMonto()
        );
    }

}