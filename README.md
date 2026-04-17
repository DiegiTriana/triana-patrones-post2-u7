# U7 Post-Contenido 2 - Arquitectura Hexagonal

## Objetivo
Implementar gestion de productos con puertos y adaptadores, manteniendo el dominio desacoplado de Spring/JPA.

## Estructura
- `domain`: modelo + puertos + servicio puro.
- `adapter/in/web`: controlador REST.
- `adapter/out/persistence`: adaptador JPA.
- `config`: wiring explicito de beans.

## Ejecutar
```bash
mvn clean spring-boot:run
```

## Endpoints
- `GET /api/productos`
- `GET /api/productos/{id}`
- `POST /api/productos`
- `PATCH /api/productos/{id}/stock?cantidad=2`
