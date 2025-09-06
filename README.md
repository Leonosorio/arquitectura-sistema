# Implementación de la Arquitectura del Sistema (Spring Boot + H2)

Este repo contiene un ejemplo mínimo funcional para tu entrega:
- Entidades y relaciones (JPA)
- DTOs y mapper
- Repositorio, servicio, controlador REST
- Datos de ejemplo (H2 en memoria)
- Prueba de integración mínima
- Colección Postman

## Requisitos
- JDK 17
- Maven 3.9+

## Ejecutar
```bash
mvn spring-boot:run
```

Endpoints útiles:
- `GET http://localhost:8080/api/usos/detalle?ini=2025-02-01T00:00:00Z&fin=2025-02-28T23:59:59Z`
- `GET http://localhost:8080/api/usos?rotId=1&page=0&size=10`

## Test
```bash
mvn test
```

## Estructura
- `domain/` entidades JPA
- `dto/` objetos de transferencia
- `mapper/` conversiones Entidad -> DTO
- `repository/` consultas
- `service/` lógica de negocio
- `controller/` endpoints REST
