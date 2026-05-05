---
name: productos-service-testing
description: Use esta skill cuando agregues o ejecutes pruebas para productos-service. Aplica a tests unitarios de ProductoService, tests MVC de ProductoController, pruebas de contexto Spring Boot, H2, validacion y verificacion con Maven.
metadata:
  short-description: Pruebas del micro de productos
---

# Productos Service Testing

## Comando base

Ejecuta:

```bash
./mvnw test
```

Si el wrapper no tiene permisos de ejecucion, usa:

```bash
bash mvnw test
```

## Estrategia recomendada

- Para reglas de `ProductoService`, usa tests unitarios con Mockito sobre `ProductoRepository`.
- Para endpoints de `ProductoController`, usa `@WebMvcTest(ProductoController.class)` y mock del servicio.
- Para integracion JPA simple, usa `@DataJpaTest`.
- Conserva el test de contexto `ProductosServiceApplicationTests` como smoke test.

## Casos minimos valiosos

Servicio:

- Crear producto copia campos y devuelve `id`.
- Buscar id existente y no existente.
- Actualizar completo existente y no existente.
- Actualizar parcial modifica solo campos no nulos.
- Eliminar devuelve `true` si existe y `false` si no existe.

Controller:

- `POST /api/productos` valido responde `201` e incluye header `Location`.
- Request invalido responde `400`.
- `GET /api/productos/{id}` responde `200` o `404`.
- `DELETE /api/productos/{id}` responde `204` o `404`.

Validacion:

- `nombre` y `descripcion` no blancos.
- `precio` positivo.
- `stock` no negativo.

## Reglas

- No dependas de un Eureka server real en pruebas.
- Usa datos de prueba pequenos y legibles en espanol.
- Si agregas campos obligatorios, actualiza builders/helpers de test.
- Antes de finalizar cambios de codigo, reporta si `./mvnw test` paso o por que no pudo ejecutarse.

## Prompts utiles

- "Use $productos-service-testing para crear pruebas MVC del POST y validar el header Location."
- "Use $productos-service-testing para cubrir actualizarParcial con campos nulos."
- "Use $productos-service-testing para revisar que los tests no dependan de Eureka."
