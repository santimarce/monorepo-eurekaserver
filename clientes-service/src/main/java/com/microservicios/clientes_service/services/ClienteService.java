package com.microservicios.clientes_service.services;

import java.util.List;

import com.microservicios.clientes_service.dto.ClienteDto;
import com.microservicios.clientes_service.model.Cliente;

public interface ClienteService {
    Cliente crearCliente(ClienteDto clienteDto);
    List<ClienteDto> listarClientes();
    ClienteDto buscarPorId(Long id);
}
