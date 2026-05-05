# Modelo de dominio

## Producto

Representa un producto administrado por el microservicio.

Campos:

- `id: Long`: identificador generado con `GenerationType.IDENTITY`.
- `nombre: String`: obligatorio.
- `descripcion: String`: obligatoria.
- `precio: Double`: obligatorio, debe ser positivo.
- `stock: Integer`: obligatorio, no puede ser negativo.
- `categoria: String`: opcional.

## Conversiones

`ProductoServiceImpl` contiene conversiones privadas:

- `toDTO(Producto p)`: copia todos los campos de entidad a DTO.
- `toEntity(ProductoDTO dto)`: copia campos editables del DTO a entidad nueva; no copia `id`.

Cuando agregues o renombres campos, actualiza ambas conversiones y valida que `crear`, `actualizar` y `actualizarParcial` conserven la semantica esperada.

## Comportamiento CRUD esperado

- Crear: guarda un producto nuevo y devuelve el DTO creado con `id`.
- Listar: devuelve todos los productos como `List<ProductoDTO>`.
- Listar paginado: devuelve `Page<ProductoDTO>`.
- Buscar por id: devuelve `Optional.empty()` si no existe.
- Actualizar completo: devuelve `Optional.empty()` si no existe.
- Actualizar parcial: ignora campos nulos; permite cambiar `categoria` solo cuando llega no nula.
- Eliminar: devuelve `true` si existia y fue eliminado; `false` si no existia.
