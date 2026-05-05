package com.microservicios.productos_service.service;

import com.microservicios.productos_service.dto.ProductoDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;
import java.util.Optional;

public interface ProductoService {

    List<ProductoDTO> listarTodos();

    Page<ProductoDTO> listarPaginado(Pageable pageable);

    Optional<ProductoDTO> buscarPorId(Long id);

    ProductoDTO crear(ProductoDTO dto);

    Optional<ProductoDTO> actualizar(Long id, ProductoDTO dto);

    Optional<ProductoDTO> actualizarParcial(Long id, ProductoDTO dto);

    boolean eliminar(Long id);
}
