## Alcance del modelo
Modelo conceptual del sistema de gestión de turnos de biblioteca.

## Inputs usados
- entregas/backlog/historias-usuario.md
- entregas/features/HU-01.feature
- entregas/features/HU-02.feature
- entregas/features/HU-03.feature
- actividades/insumos/requisitos-biblioteca.md
- actividades/insumos/caso-turnos-biblioteca.md

## Historias priorizadas tomadas como base
- HU-01: Consultar turnos disponibles
- HU-02: Solicitar turno
- HU-03: Cancelar turno

## Clases conceptuales
| Clase | Evidencia | Justificación |
|-------|-----------|---------------|
| Usuario | HU-01, HU-02, HU-03 | Actor que interactúa con el sistema |
| Día | HU-01 | Día del calendario sobre el que se consultan turnos |
| FranjaHoraria | HU-01 | Intervalo de tiempo dentro de un día |
| Turno | HU-01, HU-02, HU-03 | Representa una franja disponible o reservada |
| Reserva | HU-02, HU-03 | Asociación entre Usuario y Turno que incluye la fecha de creación |

## Asociaciones
- Usuario "1" -- "0..*" Reserva : realiza
- Reserva "1" -- "1" Turno : corresponde a
- Turno "*" -- "1" FranjaHoraria : ocurre en
- FranjaHoraria "*" -- "1" Día : pertenece a

## Atributos
- Usuario: nombre, documento
- Día: número, nombre
- FranjaHoraria: horaInicio, horaFin
- Turno: estado (disponible, reservado, cancelado)
- Reserva: fechaCreación

## Trazabilidad
| Elemento | HU | Evidencia |
|----------|----|-----------|
| Usuario | HU-01, HU-02, HU-03 | Entrevista P03, P05, P11 |
| Turno | HU-01, HU-02, HU-03 | RF-01, RF-02, RF-04 |
| Reserva | HU-02, HU-03 | RF-02, RF-04 |
| FranjaHoraria | HU-01 | RF-01 |
| Día | HU-01 | RF-01 |

## Dudas abiertas
- ¿La confirmación del turno es siempre manual?
- ¿Hay límite de turnos por usuario?

![Modelo de Dominio](modelo-dominio-conceptual.png)
