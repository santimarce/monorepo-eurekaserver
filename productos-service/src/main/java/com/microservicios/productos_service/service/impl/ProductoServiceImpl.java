package com.microservicios.productos_service.service.impl;

import com.microservicios.productos_service.dto.ProductoDTO;
import com.microservicios.productos_service.model.Producto;
import com.microservicios.productos_service.repository.ProductoRepository;
import com.microservicios.productos_service.service.ProductoService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository repository;

    private ProductoDTO toDTO(Producto p) {
        return new ProductoDTO(
                p.getId(),
                p.getNombre(),
                p.getDescripcion(),
                p.getPrecio(),
                p.getStock(),
                p.getCategoria()
        );
    }

    private Producto toEntity(ProductoDTO dto) {
        return new Producto(
                null,
                dto.getNombre(),
                dto.getDescripcion(),
                dto.getPrecio(),
                dto.getStock(),
                dto.getCategoria()
        );
    }

    @Override
    public List<ProductoDTO> listarTodos() {
        return repository.findAll().stream().map(this::toDTO).toList();
    }

    @Override
    public Page<ProductoDTO> listarPaginado(Pageable pageable) {
        return repository.findAll(pageable).map(this::toDTO);
    }

    @Override
    public Optional<ProductoDTO> buscarPorId(Long id) {
        return repository.findById(id).map(this::toDTO);
    }

    @Override
    public ProductoDTO crear(ProductoDTO dto) {
        Producto p = toEntity(dto);
        return toDTO(repository.save(p));
    }

    @Override
    public Optional<ProductoDTO> actualizar(Long id, ProductoDTO dto) {
        return repository.findById(id).map(p -> {
            p.setNombre(dto.getNombre());
            p.setDescripcion(dto.getDescripcion());
            p.setPrecio(dto.getPrecio());
            p.setStock(dto.getStock());
            p.setCategoria(dto.getCategoria());
            return toDTO(repository.save(p));
        });
    }

    @Override
    public Optional<ProductoDTO> actualizarParcial(Long id, ProductoDTO dto) {
        return repository.findById(id).map(p -> {
            if (dto.getNombre() != null) p.setNombre(dto.getNombre());
            if (dto.getDescripcion() != null) p.setDescripcion(dto.getDescripcion());
            if (dto.getPrecio() != null) p.setPrecio(dto.getPrecio());
            if (dto.getStock() != null) p.setStock(dto.getStock());
            if (dto.getCategoria() != null) p.setCategoria(dto.getCategoria());
            return toDTO(repository.save(p));
        });
    }

    @Override
    public boolean eliminar(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}
