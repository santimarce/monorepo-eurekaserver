---
name: productos-service-ops
description: Use esta skill cuando necesites compilar, ejecutar, diagnosticar o probar manualmente productos-service en local. Aplica a comandos Maven, arranque Spring Boot, puerto 8081, H2 console, Eureka local y ejemplos curl del CRUD.
metadata:
  short-description: Operacion local del servicio
---

# Productos Service Ops

## Comandos

Compilar:

```bash
./mvnw clean package
```

Ejecutar tests:

```bash
./mvnw test
```

Levantar el servicio:

```bash
./mvnw spring-boot:run
```

El servicio corre en `http://localhost:8081`.

## Dependencias locales

- H2 se ejecuta en memoria y no requiere instalacion externa.
- Eureka esta configurado en `http://localhost:8761/eureka/`.
- Si Eureka no esta levantado, el servicio puede registrar errores de discovery; para tareas centradas en API/JPA, revisa si conviene desactivar Eureka en perfil de prueba o local.

## H2

- Consola: `http://localhost:8081/h2-console`
- JDBC URL: `jdbc:h2:mem:productosdb`
- Usuario: `sa`
- Password: vacio.

## Curl rapido

Crear:

```bash
curl -i -X POST http://localhost:8081/api/productos \
  -H 'Content-Type: application/json' \
  -d '{"nombre":"Mouse","descripcion":"Mouse inalambrico","precio":25.5,"stock":30,"categoria":"Accesorios"}'
```

Listar:

```bash
curl -i http://localhost:8081/api/productos
```

Paginado:

```bash
curl -i 'http://localhost:8081/api/productos/paginado?page=0&size=5'
```

Actualizar parcial:

```bash
curl -i -X PATCH http://localhost:8081/api/productos/1 \
  -H 'Content-Type: application/json' \
  -d '{"precio":22.0,"stock":25}'
```

Eliminar:

```bash
curl -i -X DELETE http://localhost:8081/api/productos/1
```

## Diagnostico

- Si falla compilacion, revisa primero imports y version Java 21.
- Si falla arranque por puerto ocupado, cambia `server.port` temporalmente o libera `8081`.
- Si hay errores de validacion, revisa anotaciones en `ProductoDTO`.
- Si endpoints devuelven `404`, confirma base path `/api/productos`.

## Prompts utiles

- "Use $productos-service-ops para levantar productos-service y probar el CRUD con curl."
- "Use $productos-service-ops para diagnosticar por que no arranca en el puerto 8081."
- "Use $productos-service-ops para compilar el proyecto y resumir los errores de Maven."
