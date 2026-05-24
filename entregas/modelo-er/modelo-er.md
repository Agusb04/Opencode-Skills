# Modelo Entidad‑Relación

## Alcance del modelo
Cubre la gestión de turnos de biblioteca según las historias HU-01, HU-02 y HU-03. No incluye funcionalidades fuera del flujo de reserva y cancelación.

## Inputs usados
| Input | Ruta |
|---|---|
| Backlog | entregas/backlog/historias-usuario.md |
| Features | entregas/features/ |
| Modelo de dominio (MD) | entregas/modelo-dominio/modelo-dominio-conceptual.md |
| Modelo de dominio (PUML) | entregas/modelo-dominio/modelo-dominio-conceptual.puml |
| Requisitos | actividades/insumos/requisitos-biblioteca.md |
| Evidencia primaria | actividades/insumos/caso-turnos-biblioteca.md |

## Historias priorizadas tomadas como base
| ID | Título | Prioridad |
|---|---|---|
| HU-01 | Consultar turnos disponibles | Alta |
| HU-02 | Solicitar turno | Alta |
| HU-03 | Cancelar turno | Alta |

## Entidades persistentes
| Entidad | Tipo de entidad | Evidencia visible | Justificacion breve |
|---|---|---|---|
| Usuario | Entidad fuerte | caso-turnos-biblioteca.md / HU-01, HU-02, HU-03 | Tiene identidad propia (nombre, documento) y el sistema necesita recordar quién hizo cada reserva |
| Dia | Entidad fuerte | modelo-dominio-conceptual.puml / HU-01 | Tiene atributos propios (numero, nombre) y agrupa franjas horarias |
| FranjaHoraria | Entidad fuerte | modelo-dominio-conceptual.puml / HU-01 | Define el intervalo de tiempo de un turno; tiene horaInicio y horaFin persistentes |
| Turno | Entidad fuerte | modelo-dominio-conceptual.puml / HU-01, HU-02, HU-03 | Representa la unidad reservable del sistema; tiene estado propio |
| Reserva | Entidad asociativa | modelo-dominio-conceptual.puml / HU-02, HU-03 | Clase de asociación entre Usuario y Turno con atributo propio (fechaCreación) |

## Relaciones y cardinalidades
| Origen | Relacion | Cardinalidad | Destino | Evidencia visible |
|---|---|---|---|---|
| Usuario | realiza | 1..* | Reserva | HU-02, HU-03 / caso-turnos-biblioteca.md |
| Reserva | corresponde a | 1..1 | Turno | HU-02, HU-03 / modelo-dominio-conceptual.puml |
| Turno | ocurre en | 0..* a 1 | FranjaHoraria | HU-01 / modelo-dominio-conceptual.puml |
| FranjaHoraria | pertenece a | 0..* a 1 | Dia | HU-01 / modelo-dominio-conceptual.puml |

## Atributos y tipos
| Entidad | Atributo | Tipo de dato | Clave | Evidencia visible |
|---|---|---|---|---|
| Usuario | idUsuario | int | PK | modelo-dominio-conceptual.puml |
| Usuario | nombre | string | - | caso-turnos-biblioteca.md / HU-01 |
| Usuario | documento | string | - | caso-turnos-biblioteca.md / HU-01 |
| Dia | idDia | int | PK | modelo-dominio-conceptual.puml |
| Dia | numero | int | - | modelo-dominio-conceptual.puml / HU-01 |
| Dia | nombre | string | - | modelo-dominio-conceptual.puml / HU-01 |
| FranjaHoraria | idFranja | int | PK | modelo-dominio-conceptual.puml |
| FranjaHoraria | idDia | int | FK | modelo-dominio-conceptual.puml |
| FranjaHoraria | horaInicio | datetime | - | modelo-dominio-conceptual.puml / HU-01 |
| FranjaHoraria | horaFin | datetime | - | modelo-dominio-conceptual.puml / HU-01 |
| Turno | idTurno | int | PK | modelo-dominio-conceptual.puml |
| Turno | idFranja | int | FK | modelo-dominio-conceptual.puml |
| Turno | estado | string | - | requisitos-biblioteca.md / HU-01, HU-02, HU-03 |
| Reserva | idReserva | int | PK | modelo-dominio-conceptual.puml |
| Reserva | idUsuario | int | FK | modelo-dominio-conceptual.puml / HU-02 |
| Reserva | idTurno | int | FK | modelo-dominio-conceptual.puml / HU-02 |
| Reserva | fechaCreacion | datetime | - | modelo-dominio-conceptual.puml / HU-02 |

## Diagrama ER
```mermaid
erDiagram
    USUARIO {
        int idUsuario PK
        string nombre
        string documento
    }
    DIA {
        int idDia PK
        int numero
        string nombre
    }
    FRANJAHORARIA {
        int idFranja PK
        int idDia FK
        datetime horaInicio
        datetime horaFin
    }
    TURNO {
        int idTurno PK
        int idFranja FK
        string estado
    }
    RESERVA {
        int idReserva PK
        int idUsuario FK
        int idTurno FK
        datetime fechaCreacion
    }
    USUARIO ||--o{ RESERVA : "realiza"
    RESERVA ||--|| TURNO : "corresponde a"
    TURNO }o--|| FRANJAHORARIA : "ocurre en"
    FRANJAHORORIA }o--|| DIA : "pertenece a"
```

## Trazabilidad
| Elemento | Historia | Evidencia / Regla |
|---|---|---|
| USUARIO | HU-01, HU-02, HU-03 | caso‑turnos‑biblioteca.md |
| USUARIO.nombre | HU-01 | caso‑turnos‑biblioteca.md |
| USUARIO.documento | HU-01 | caso‑turnos‑biblioteca.md |
| DIA | HU-01 | RF‑01 |
| FRANJAHORARIA.horaInicio | HU-01 | RF‑01 |
| FRANJAHORARIA.horaFin | HU-01 | RF‑01 |
| TURNO.estado | HU-01‑03 | RF‑01, RF‑02, RF‑04 |
| RESERVA.fechaCreación | HU-02, HU-03 | RF‑02, RF‑04 |
| RESERVA → USUARIO | HU-02, HU-03 | HU-02, HU-03 |
| RESERVA → TURNO | HU-02, HU-03 | HU-02, HU-03 |

## Dudas abiertas
| # | Elemento | Duda | Opciones posibles |
|---|---|---|---|
| 1 | TURNO.estado | ¿La confirmación del turno es siempre manual? | manual / automático |
| 2 | USUARIO → RESERVA | ¿Hay límite de turnos por usuario? | sin límite / máximo N |
| 3 | FRANJAHORARIA.horaInicio‑horaFin | Formato exacto de hora? | HH:MM / HH:MM:SS |
| 4 | Reserva.idReserva | Tipo de identificador? | id (opaco) / string |
| 5 | TURNO → FRANJAHORARIA → DIA | La fecha del turno no es un atributo directo de Turno sino que se deriva por la cadena Turno → FranjaHoraria → Día. Si el caso menciona turnos con fecha explícita, podría necesitarse un atributo date en Turno. Decisión pendiente de confirmar con evidencia. | atributo date en Turno / mantener cadena derivada |
