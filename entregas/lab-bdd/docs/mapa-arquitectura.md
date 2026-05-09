# Mapa de arquitectura a BDD
## Feature elegida

- **HU-01**: Consultar turnos disponibles.
- Fuente: `entregas/features/HU-01.feature`.
## Arquitectura de partida

- Capas del scaffold: `controller`, `service`, `domain` y `repository`.
- Documentación base: `entregas/arquitectura/arquitectura-backend.md`, `entregas/arquitectura/adr-001-recorte-backend.md`, `entregas/arquitectura/c4-componentes.md`, `entregas/modelo-dominio/modelo-dominio-conceptual.md`.
- Insumo narrativo base: `actividades/insumos/requisitos-biblioteca.md` y `actividades/insumos/caso-turnos-biblioteca.md`.
## Mapeo a codigo

| Rol | Clase o paquete sugerido | Responsabilidad |
| --- | --- | --- |
| Controller | `ar.edu.fiuba.is1.labbdd.controller.TurnosController` | Expone endpoint `/turnos/{dia}`. |
| Service | `ar.edu.fiuba.is1.labbdd.service.TurnosService` | Obtiene agenda del repositorio. |
| Domain | `ar.edu.fiuba.is1.labbdd.domain.AgendaDia`, `ar.edu.fiuba.is1.labbdd.domain.FranjaHorario` | Modelo de agenda y franja horaria. |
| Repository | `ar.edu.fiuba.is1.labbdd.repository.TurnosRepository` | Datos en memoria de agendas por día. |
## Archivos creados

- `entregas/lab-bdd/src/main/java/ar/edu/fiuba/is1/labbdd/controller/TurnosController.java`
- `entregas/lab-bdd/src/main/java/ar/edu/fiuba/is1/labbdd/service/TurnosService.java`
- `entregas/lab-bdd/src/main/java/ar/edu/fiuba/is1/labbdd/domain/AgendaDia.java`
- `entregas/lab-bdd/src/main/java/ar/edu/fiuba/is1/labbdd/domain/FranjaHorario.java`
- `entregas/lab-bdd/src/main/java/ar/edu/fiuba/is1/labbdd/repository/TurnosRepository.java`
- `entregas/lab-bdd/src/test/resources/features/HU-01.feature`
- `entregas/lab-bdd/src/test/java/ar/edu/fiuba/is1/labbdd/bdd/TurnosSteps.java`
- `entregas/lab-bdd/src/test/java/ar/edu/fiuba/is1/labbdd/service/TurnosServiceTest.java`
## Secuencia de implementacion

1. Copiar feature HU-01 a `entregas/lab-bdd/src/test/resources/features`.
2. Implementar dominio (`AgendaDia`, `FranjaHorario`).
3. Implementar `TurnosRepository` con datos de ejemplo.
4. Implementar `TurnosService` y `TurnosController`.
5. Crear step definitions en español.
6. Añadir test unitario de servicio.
7. Ejecutar `./gradlew check` desde `entregas/lab-bdd/` y corregir fallos.
## Steps y tests

- Cucumber valida flujo completo del endpoint REST en memoria, sin levantar servidor externo.
- JUnit test unitario verifica lógica del servicio y repositorio.
## Riesgos y dudas

- No usar RestTemplate ni llamadas a servidor externo en los steps; inyectar el Service directamente.
- Si la arquitectura de la Actividad 5 usa nombres distintos, documentar equivalencias antes de codificar.