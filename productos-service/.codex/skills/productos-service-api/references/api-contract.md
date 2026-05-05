# Contrato API

## ProductoDTO

```json
{
  "id": 1,
  "nombre": "Laptop",
  "descripcion": "Laptop de 14 pulgadas",
  "precio": 899.99,
  "stock": 10,
  "categoria": "Tecnologia"
}
```

Para crear productos, `id` puede omitirse.

## Endpoints

### Listar todos

`GET /api/productos`

Respuesta `200`:

```json
[
  {
    "id": 1,
    "nombre": "Laptop",
    "descripcion": "Laptop de 14 pulgadas",
    "precio": 899.99,
    "stock": 10,
    "categoria": "Tecnologia"
  }
]
```

### Listar paginado

`GET /api/productos/paginado?page=0&size=5`

Respuesta `200`: objeto `Page<ProductoDTO>` de Spring Data.

### Buscar por id

`GET /api/productos/{id}`

- `200`: producto encontrado.
- `404`: producto no encontrado.

### Crear

`POST /api/productos`

```json
{
  "nombre": "Mouse",
  "descripcion": "Mouse inalambrico",
  "precio": 25.5,
  "stock": 30,
  "categoria": "Accesorios"
}
```

- `201`: producto creado, con header `Location: /api/productos/{id}`.
- `400`: validacion fallida.

### Actualizar completo

`PUT /api/productos/{id}`

Requiere todos los campos obligatorios.

- `200`: producto actualizado.
- `400`: validacion fallida.
- `404`: producto no encontrado.

### Actualizar parcial

`PATCH /api/productos/{id}`

```json
{
  "precio": 22.0,
  "stock": 25
}
```

- `200`: producto actualizado.
- `404`: producto no encontrado.

### Eliminar

`DELETE /api/productos/{id}`

- `204`: eliminado.
- `404`: producto no encontrado.
