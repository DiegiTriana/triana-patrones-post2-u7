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

## Evidencias de Verificacion

![command](captura1.png)

![command](captura2.png)

| Checkpoint | Estado | Evidencia |
|---|---|---|
| Compila sin errores (mvn compile) | PASS | mvn -q -DskipTests compile |
| Dominio sin imports de Spring/JPA | PASS | domain/* sin frameworks |
| GET /api/productos inicial retorna 200 | PASS | status=200 |
| POST /api/productos retorna 201 | PASS | status=201, id=1 |
| PATCH stock mayor al disponible retorna 400 | PASS | status=400 |


