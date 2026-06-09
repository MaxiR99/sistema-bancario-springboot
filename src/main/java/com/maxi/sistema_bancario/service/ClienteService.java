package com.maxi.sistema_bancario.service;

import com.maxi.sistema_bancario.model.Cliente;
import com.maxi.sistema_bancario.model.Cuenta;

import java.util.List;

public interface ClienteService {

    Cliente crearCliente(Cliente cliente);

    List<Cliente> listarClientes();

    Cliente buscarCliente(Long id);

    Cliente actualizarCliente(Long id, Cliente cliente);

    void eliminarCliente(Long id);

}
