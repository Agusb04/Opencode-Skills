## Alcance tecnico
Este documento define el recorte de arquitectura backend para la aplicación de gestión de biblioteca.

## Inputs usados
- entregas/backlog/historias-usuario.md
- entregas/features/HU-01.feature
- entregas/modelo-dominio/modelo-dominio-conceptual.md
- entregas/modelo-dominio/modelo-dominio-conceptual.puml
- actividades/insumos/requisitos-biblioteca.md
- actividades/insumos/entrevista-biblioteca-desgrabada.md

## Historias priorizadas tomadas como base
- HU-01: Consulta disponibilidad de libros – permite al usuario buscar libros disponibles.
- HU-02: Reserva de libro – permite al usuario reservar un libro por turno.

## Decisiones de arquitectura
Se opta por una arquitectura hexagonal con capas claras. Ver detalle en [adr-001-recorte-backend.md](adr-001-recorte-backend.md), [c4-contexto.md](c4-contexto.md), [c4-contenedores.md](c4-contenedores.md) y [c4-componentes.md](c4-componentes.md).

## Responsabilidades por capa
| Capa | Responsabilidad principal | Inputs del dominio |
|---|---|---|
| Controller | Orquesta request/response HTTP | DTOs de solicitud |
| Service | Logica de negocio y orquestacion | Entidades del dominio |
| Domain | Modelo del dominio y reglas | modelo-dominio-conceptual |
| Repository | Persistencia y acceso a datos | esquema de base de datos |

## Mapa de trazabilidad
| Historia / evidencia | Decision | Artefacto |
|---|---|---|
| HU-01, RF-01 | Exponer endpoint de consulta | c4-componentes.md |
| HU-02, RN-01 | Gestionar reserva en Service | c4-contenedores.md |

## Riesgos y dudas
- Definicion de politicas de reserva aun no concreta.
- Escalabilidad de persistencia bajo alta carga.
