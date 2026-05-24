# Actividad 07 - Evidencia

## Entorno de prueba

- OpenCode versión: 1.14.42
- Sistema operativo: local
- Rama de trabajo: `actividad-07`

## Proveedores usados

| Etapa | Proveedor | Modelo |
|---|---|---|
| Desarrollo, iteración y validación final | `litellm/free-pool` | free-pool (provisto por los docentes) |

No se usó proveedor gratuito alternativo. Se trabajó con `litellm/free-pool` durante toda la actividad, tanto para el desarrollo del skill como para la generación y corrección del modelo ER.

## Skill creado

- Ruta: `.opencode/skills/derivar-modelo-er/SKILL.md`
- Nombre: `derivar-modelo-er`
- Descripción: transforma un modelo de dominio conceptual en un modelo ER en Mermaid con tipo de dato visible en cada columna y trazabilidad hacia historias de usuario y evidencia primaria.

El skill cubre:
- lectura y contrastación de backlog, features, modelo de dominio y evidencia primaria;
- identificación de entidades persistentes sin descartar interesados con identidad en el dominio;
- tipado de atributos con tipos canónicos de dominio (no SQL);
- relaciones con cardinalidad visible en el diagrama Mermaid;
- trazabilidad compacta por elemento hacia historia y evidencia;
- registro de conflictos y dudas en `## Dudas abiertas` sin resolverlos en silencio.

## Sesión compartida

https://opncd.ai/share/2HmHE9YX

## Iteraciones realizadas

### Iteración 1 — Generación inicial del modelo ER

Se invocó el skill `derivar-modelo-er` con `litellm/free-pool` activo, declarando los siguientes inputs:

- `entregas/backlog/historias-usuario.md`
- `entregas/features/` (todos los `HU-*.feature`)
- `entregas/modelo-dominio/modelo-dominio-conceptual.md`
- `entregas/modelo-dominio/modelo-dominio-conceptual.puml`
- `actividades/insumos/requisitos-biblioteca.md`
- `actividades/insumos/caso-turnos-biblioteca.md` como evidencia primaria narrativa

El modelo generó `entregas/modelo-er/modelo-er.md` con todas las secciones requeridas: alcance, inputs, historias priorizadas, entidades persistentes, relaciones y cardinalidades, atributos y tipos, diagrama `erDiagram` en Mermaid, trazabilidad y dudas abiertas. Historias base: HU-01, HU-02 y HU-03, todas con prioridad Alta.

### Iteración 2 — Corrección de trazabilidad y dudas abiertas

Se detectaron dos problemas en la revisión del output de la iteración 1:

1. **Trazabilidad incorrecta**: las referencias decían "entrevista P03, P05, P11" cuando el input primario declarado era `caso-turnos-biblioteca.md`. Las referencias a la entrevista no correspondían al insumo usado.
2. **Duda no registrada**: la cadena `Turno → FranjaHoraria → Día` implica que la fecha del turno es derivada, no un atributo directo de `Turno`. Esa decisión merecía estar explícita en dudas abiertas.

Se envió un prompt de corrección puntual que reemplazó las referencias a "entrevista" por referencias a `caso-turnos-biblioteca.md` y agregó la fila 5 en `## Dudas abiertas`. No se regeneró el diagrama Mermaid ni se modificaron otras secciones.

### Iteración 3 — Ajuste de columnas en tablas para cumplir contrato del script

El script `check_activity_07_outputs.py` requiere nombres de columna exactos que diferían del output generado. Se corrigieron las tres tablas principales:

- `## Entidades persistentes`: columnas renombradas a `Entidad`, `Tipo de entidad`, `Evidencia visible`, `Justificacion breve`.
- `## Relaciones y cardinalidades`: columnas renombradas a `Origen`, `Relacion`, `Cardinalidad`, `Destino`, `Evidencia visible`.
- `## Atributos y tipos`: columnas renombradas a `Entidad`, `Atributo`, `Tipo de dato`, `Clave`, `Evidencia visible`; se agregaron filas de claves FK explícitas y se marcaron PK en cada entidad.
- El bloque Mermaid fue actualizado para incluir `PK` y `FK` visibles en cada entidad y tipos de dato explícitos (`int`, `string`, `datetime`).

## Entidades persistentes

| Entidad | Tipo de entidad | Evidencia visible | Justificacion breve |
|---|---|---|---|
| Usuario | Entidad fuerte | caso-turnos-biblioteca.md / HU-01, HU-02, HU-03 | Tiene identidad propia (nombre, documento) y el sistema necesita recordar quién hizo cada reserva |
| Dia | Entidad fuerte | modelo-dominio-conceptual.puml / HU-01 | Tiene atributos propios (numero, nombre) y agrupa franjas horarias |
| FranjaHoraria | Entidad fuerte | modelo-dominio-conceptual.puml / HU-01 | Define el intervalo de tiempo de un turno; tiene horaInicio y horaFin persistentes |
| Turno | Entidad fuerte | modelo-dominio-conceptual.puml / HU-01, HU-02, HU-03 | Representa la unidad reservable del sistema; tiene estado propio |
| Reserva | Entidad asociativa | modelo-dominio-conceptual.puml / HU-02, HU-03 | Clase de asociacion entre Usuario y Turno con atributo propio (fechaCreacion) |

## Interesados como entidades fuertes

`USUARIO` no fue descartado por ser un actor del sistema. El modelo de dominio conceptual le asigna identidad propia (`nombre`, `documento`) y las historias HU-01, HU-02 y HU-03 requieren persistencia de sus datos. Se incluyó como entidad fuerte con trazabilidad explícita.

## Tipos de dato en columnas

Cada atributo en la tabla `## Atributos y tipos` tiene tipo de dato explícito usando tipos canónicos de dominio: `string`, `int`, `datetime`. Se marcaron `PK` y `FK` en cada fila correspondiente. No se usaron tipos SQL ni tipos técnicos como `varchar`, `bigint` o `object`. Las dudas sobre formato exacto quedaron registradas en `## Dudas abiertas` de `modelo-er.md`.

## Insumos propios

No se agregaron insumos propios en `entregas/insumos/actividad-07/`. Todos los inputs usados provienen de los insumos provistos por los docentes.