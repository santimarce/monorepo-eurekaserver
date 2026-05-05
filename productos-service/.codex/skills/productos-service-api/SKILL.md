---
name: productos-service-api
description: Use esta skill cuando modifiques, documentes o pruebes los endpoints REST del microservicio productos-service. Aplica a ProductoController, contrato HTTP, codigos de respuesta, validacion de requests, paginacion y ejemplos curl/Postman.
metadata:
  short-description: API REST de productos
---

# Productos Service API

## Contrato REST

Base path: `/api/productos`

Lee `references/api-contract.md` cuando necesites ejemplos de payloads, rutas y codigos HTTP.

## Flujo recomendado

1. Revisa `ProductoController` antes de tocar el contrato.
2. Mantén los endpoints simples y centrados en productos.
3. Usa `ResponseEntity` para expresar codigos HTTP.
4. Usa `@Valid` en requests que deban aplicar validaciones completas.
5. Si cambias rutas o respuestas, actualiza tests y ejemplos.

## Semantica actual

- `GET /api/productos`: lista todos los productos.
- `GET /api/productos/paginado?page=0&size=5`: lista paginada.
- `GET /api/productos/{id}`: `200` si existe, `404` si no.
- `POST /api/productos`: crea, valida cuerpo completo, responde `201` y debe incluir header `Location`.
- `PUT /api/productos/{id}`: actualiza completo, valida cuerpo completo, responde `200` o `404`.
- `PATCH /api/productos/{id}`: actualiza parcial, responde `200` o `404`.
- `DELETE /api/productos/{id}`: responde `204` o `404`.

## Validacion y errores

- Las validaciones viven en `ProductoDTO` y tambien en `Producto`.
- Para crear y actualizar completo, conserva `@Valid`.
- Para `PATCH`, no uses `@Valid` si se desea permitir requests parciales con campos ausentes.
- Si agregas un manejador global de errores, centralizalo en un paquete claro como `exception` y conserva mensajes utiles para clientes.

## Prompts utiles

- "Use $productos-service-api para agregar busqueda por categoria sin romper los endpoints existentes."
- "Use $productos-service-api para revisar codigos HTTP y headers del CRUD de productos."
- "Use $productos-service-api para generar ejemplos curl/Postman del contrato actual."

## Evita

- Cambiar el base path sin una razon explicita.
- Mezclar logica de negocio dentro del controller.
- Devolver entidades JPA desde la API.
