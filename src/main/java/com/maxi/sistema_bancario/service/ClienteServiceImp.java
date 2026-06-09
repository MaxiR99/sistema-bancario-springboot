package com.maxi.sistema_bancario.service;

import com.maxi.sistema_bancario.model.Cliente;
import com.maxi.sistema_bancario.model.Cuenta;
import com.maxi.sistema_bancario.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteServiceImp implements ClienteService {

    private final ClienteRepository clienteRepository;


    public ClienteServiceImp(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    @Override
    public Cliente crearCliente(Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    @Override
    public List<Cliente> listarClientes() {
        return clienteRepository.findAll();
    }

    @Override
    public Cliente buscarCliente(Long id) {
        return clienteRepository.findById(id).orElse(null);
    }

    @Override
    public Cliente actualizarCliente(Long id, Cliente cliente) {

        Cliente existente = clienteRepository.findById(id).orElse(null);

        if (existente != null) {

            existente.setNombre(cliente.getNombre());
            existente.setApellido(cliente.getApellido());
            existente.setDni(cliente.getDni());

            return clienteRepository.save(existente);
        }

        return null;
    }

    @Override
    public void eliminarCliente(Long id) {
        clienteRepository.deleteById(id);
    }




}
