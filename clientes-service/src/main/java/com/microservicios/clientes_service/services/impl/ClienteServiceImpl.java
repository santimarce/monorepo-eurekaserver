package com.microservicios.clientes_service.services.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.microservicios.clientes_service.dto.ClienteDto;
import com.microservicios.clientes_service.model.Cliente;
import com.microservicios.clientes_service.repository.ClienteRepository;
import com.microservicios.clientes_service.services.ClienteService;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository clientRepository;

    @Override
    public Cliente crearCliente(ClienteDto clienteDto) {
        Cliente cliente = Cliente.builder()
                .nombre(clienteDto.getNombre())
                .email(clienteDto.getEmail())
                .apellido(clienteDto.getApellido())
                .telefono(clienteDto.getTelefono())
                .build();

        Cliente savedCliente = clientRepository.save(cliente);
        
        return savedCliente;
    }

    @Override
    public List<ClienteDto> listarClientes() {
        List<Cliente> clientes = clientRepository.findAll();
        return clientes.stream()
                .map(cliente -> ClienteDto.builder()
                        .nombre(cliente.getNombre())
                        .email(cliente.getEmail())
                        .apellido(cliente.getApellido())
                        .telefono(cliente.getTelefono())
                        .build())
                .toList();
    }

    @Override
    public ClienteDto buscarPorId(Long id) {
        Optional<Cliente> clienteOpt = Optional.ofNullable(clientRepository.findById(id).orElseThrow());
        return ClienteDto.builder()
                .nombre(clienteOpt.get().getNombre())
                .email(clienteOpt.get().getEmail())
                .apellido(clienteOpt.get().getApellido())
                .telefono(clienteOpt.get().getTelefono())
                .build();
    }
    
}
