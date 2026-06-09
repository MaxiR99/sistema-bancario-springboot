package com.maxi.sistema_bancario.repository;

import com.maxi.sistema_bancario.model.Cuenta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CuentaRepository extends JpaRepository<Cuenta, Long> {
}
