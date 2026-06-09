package com.maxi.sistema_bancario.repository;

import com.maxi.sistema_bancario.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long>{
}
