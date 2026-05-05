package com.microservicios.clientes_service.dto;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class ClienteDto {
    private String nombre;
    private String apellido;
    private String email;
    private String telefono;
}
