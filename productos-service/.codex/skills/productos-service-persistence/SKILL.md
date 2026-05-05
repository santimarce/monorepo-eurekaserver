---
name: productos-service-persistence
description: Use esta skill cuando trabajes con persistencia JPA, repositorios, H2, application.properties o configuracion Eureka del microservicio productos-service. Aplica a ProductoRepository, Producto como entidad, configuracion de datasource, ddl-auto y registro de servicio.
metadata:
  short-description: JPA, H2 y Eureka
---

# Productos Service Persistence

## Stack actual

- Spring Data JPA.
- H2 en memoria: `jdbc:h2:mem:productosdb`.
- Hibernate `ddl-auto=create-drop`.
- Consola H2 habilitada.
- Eureka client activo contra `http://localhost:8761/eureka/`.
- Puerto del servicio: `8081`.
- Nombre de aplicacion: `productos-service`.

## Archivos clave

- `src/main/resources/application.properties`
- `src/main/java/com/microservicios/productos_service/model/Producto.java`
- `src/main/java/com/microservicios/productos_service/repository/ProductoRepository.java`
- `pom.xml`

## Reglas de cambio

1. Mantén la entidad `Producto` bajo `@Table(name = "productos")` salvo que se requiera migracion.
2. Agrega queries derivadas en `ProductoRepository` cuando sean simples.
3. Usa `@Query` solo si el nombre derivado se vuelve confuso.
4. Si se cambia H2 por otra base, actualiza dependencia, propiedades y pruebas.
5. Si se cambia `ddl-auto`, considera impacto en datos y entorno.

## Repositorio actual

`ProductoRepository` extiende `JpaRepository<Producto, Long>` e incluye:

- `List<Producto> findByCategoria(String categoria)`
- `Page<Producto> findAll(Pageable pageable)`

Nota: `findAll(Pageable)` ya viene de `JpaRepository`; no dupliques metodos heredados nuevos salvo que sea necesario para claridad del ejercicio.

## Evita

- Poner configuracion sensible real en `application.properties`.
- Introducir migraciones Flyway/Liquibase sin que el usuario lo pida.
- Acoplar el repositorio a DTOs.

## Prompts utiles

- "Use $productos-service-persistence para agregar una consulta findByCategoria y exponerla en el servicio."
- "Use $productos-service-persistence para preparar la configuracion para PostgreSQL manteniendo H2 en tests."
- "Use $productos-service-persistence para revisar si hay metodos redundantes heredados de JpaRepository."
