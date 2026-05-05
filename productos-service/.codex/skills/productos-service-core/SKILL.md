---
name: productos-service-core
description: Use esta skill cuando trabajes en reglas de negocio, modelo, DTO, servicio o comportamiento CRUD del microservicio productos-service en Spring Boot. Aplica a cambios en Producto, ProductoDTO, ProductoService y reglas de validacion del dominio de productos.
metadata:
  short-description: Dominio y CRUD de productos
---

# Productos Service Core

## Contexto del proyecto

Este repositorio es un microservicio Spring Boot 3.5.x con Java 21 para manejar productos. El paquete base es `com.microservicios.productos_service`.

Componentes principales:

- Entidad JPA: `src/main/java/com/microservicios/productos_service/model/Producto.java`
- DTO: `src/main/java/com/microservicios/productos_service/dto/ProductoDTO.java`
- Servicio: `src/main/java/com/microservicios/productos_service/service/ProductoService.java`
- Implementacion del servicio: `src/main/java/com/microservicios/productos_service/service/impl/ProductoServiceImpl.java`
- Repositorio: `src/main/java/com/microservicios/productos_service/repository/ProductoRepository.java`
- Controlador REST: `src/main/java/com/microservicios/productos_service/controller/ProductoController.java`

Para reglas detalladas del dominio, lee `references/domain-model.md`.

## Flujo recomendado

1. Revisa primero `Producto`, `ProductoDTO` y `ProductoService`.
2. Mantén sincronizadas las propiedades entre entidad, DTO y conversiones `toDTO` / `toEntity`.
3. Si agregas campos requeridos, pon la validacion tanto en entidad como en DTO.
4. Si cambias reglas de creacion, actualizacion completa o parcial, actualiza pruebas.
5. Ejecuta `./mvnw test` antes de cerrar cambios.

## Reglas del dominio actual

- `nombre`: obligatorio, no blanco.
- `descripcion`: obligatoria, no blanca.
- `precio`: obligatorio y positivo.
- `stock`: obligatorio y mayor o igual a 0.
- `categoria`: opcional.
- `id`: generado por base de datos, no debe depender de valores enviados por cliente al crear.

## Patrones locales

- El servicio devuelve DTOs, no entidades.
- `ProductoService` es una interfaz; la logica vive en `ProductoServiceImpl`.
- Las busquedas por id devuelven `Optional<ProductoDTO>`.
- `PUT` reemplaza los campos editables completos.
- `PATCH` actualiza solo campos no nulos.
- Usa Lombok para getters, setters, constructores e inyeccion por constructor cuando reduzca boilerplate.
- Usa nombres y mensajes en espanol, consistentes con el proyecto.

## Prompts utiles

- "Use $productos-service-core para agregar el campo marca al producto y actualizar entidad, DTO, servicio y pruebas."
- "Use $productos-service-core para revisar si el PATCH mantiene correctamente los campos no enviados."
- "Use $productos-service-core para refactorizar el servicio sin cambiar el contrato REST."

## Evita

- Exponer entidades JPA directamente desde controladores.
- Cambiar el paquete base `com.microservicios.productos_service`.
- Agregar responsabilidades ajenas a productos en este microservicio.
