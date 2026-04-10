## Evidencia usada
- RF-01: consultar turnos disponibles.
- RF-02: solicitar turno.
- RF-04: cancelar turno.
- RN-01, RN-02.

## Historias de usuario
ID | Historia | Evidencia principal | Épica (opcional)
|---|---|---|---|
| HU-01 | Como usuario, quiero consultar turnos disponibles por día y franja para elegir una franja válida. | RF-01, Entrevista P03 | Reserva de turnos |
| HU-02 | Como usuario, quiero solicitar un turno en una franja disponible para obtener un turno confirmado. | RF-02, Entrevista P05 | Reserva de turnos |
| HU-03 | Como usuario, quiero cancelar un turno previamente reservado para liberar la franja. | RF-04, Entrevista P11 | Gestión de turnos |

## Historias priorizadas
| ID | Motivo de prioridad | Feature esperado |
|---|---|---|
| HU-01 | Es el paso inicial del flujo; sin disponibilidad no se avanza. | `entregas/features/HU-01.feature` |
| HU-02 | Permite reservar después de ver disponibilidad. | `entregas/features/HU-02.feature` |
| HU-03 | Completa el ciclo permitiendo liberar recursos. | `entregas/features/HU-03.feature` |

## Trazabilidad
| HU | Evidencia | Reglas de negocio | Feature |
|---|---|---|---|
| HU-01 | RF-01, Entrevista P03 | RN-02 | `entregas/features/HU-01.feature` |
| HU-02 | RF-02, Entrevista P05 | RN-01 | `entregas/features/HU-02.feature` |
| HU-03 | RF-04, Entrevista P11 | RN-03 | `entregas/features/HU-03.feature` |

## Dudas abiertas
- ¿La confirmación del turno es siempre manual?
- ¿Hay límite de turnos por usuario?