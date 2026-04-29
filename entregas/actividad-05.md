# Actividad 05 — Arquitectura backend documental

## Entorno de prueba

- Herramienta: OpenCode v1.14.29
- Rama de trabajo: `actividad-05`

## Proveedores usados

- **Iteracion durante el desarrollo:** `litellm/free-pool` con el modelo disponible en el pool.
- **Validacion final:** `litellm/free-pool` con `claude-sonnet-4-6`, seleccionado con `/models` antes de generar la sesion compartida final.

## Skill creado

- Ruta: `.opencode/skills/disenar-arquitectura-backend/SKILL.md`
- El skill transforma backlog, features y modelo de dominio conceptual en un primer recorte de arquitectura backend documental y trazable, sin bajar a codigo.
- Genera cinco archivos en `entregas/arquitectura/`: documento principal, ADR y tres diagramas C4 con Mermaid inline.
- Incluye contratos de seccion, criterios de control, checklist de calidad minima y regla de flujo continuo para que el modelo escriba todos los archivos al disco sin pausar entre uno y el siguiente.

## Sesion compartida

| # | Link | Descripcion |
| --- | --- | --- |
| 1 | https://opncd.ai/share/z3Au2rVE | Primera sesion: el modelo generaba solo `arquitectura-backend.md` y se detenia. |
| 2 | https://opncd.ai/share/mMeTDcSC | Segunda sesion: el modelo generaba los 5 archivos pero los pegaba en el chat en lugar de escribirlos al disco. |
| 3 | https://opncd.ai/share/fFlmNPUL | Tercera sesion: el modelo escribio los cinco archivos al disco pero el preflight fallo por titulos con tildes y referencias companion faltantes. |
| 4 | https://opncd.ai/share/87aWBF8s | Cuarta sesion: el modelo genero archivos con mapa de trazabilidad con formato incorrecto y links rotos en decisiones de arquitectura. |
| 5 | https://opncd.ai/share/qY6wxuoT | Sesion final: el modelo genero los cinco archivos correctamente con todas las secciones, mapa de trazabilidad bien formateado y referencias companion validas. |

## Iteraciones realizadas

- Iteracion 1 — Generacion parcial

El modelo solo producia `arquitectura-backend.md` y paraba. El skill no indicaba que debia generar todos los archivos en una sola respuesta continua. Se corrigio agregando una regla de flujo con orden fijo en el Paso 3 del skill.

- Iteracion 2 — Archivos volcados en el chat

Con la correccion anterior el modelo generaba los 5 archivos, pero los volcaba como texto en el chat. El skill usaba la instruccion ambigua "usa la herramienta de escritura de archivos (`write` o equivalente)". Se corrigio reemplazandola por el nombre exacto de la tool de OpenCode: `write_file`, aclarando que no debia pegar contenido en el chat.

- Iteracion 3 — Archivos escritos pero con errores de contrato

El modelo escribio los cinco archivos al disco. El preflight detecto que `arquitectura-backend.md` tenia titulos con tildes (`## Alcance técnico`) y no referenciaba los archivos companion obligatorios. Se corrigio el skill agregando la regla explicita de titulos sin tildes y la linea exacta de referencias a `adr-001-recorte-backend.md`, `c4-contexto.md`, `c4-contenedores.md` y `c4-componentes.md`.

- Iteracion 4 — Mapa de trazabilidad y links rotos

El modelo genero los archivos pero el mapa de trazabilidad usaba un formato de tabla incorrecto (filas por tipo en lugar de filas por decision) y los links en `## Decisiones de arquitectura` tenian markdown invalido con doble corchete. Se corrigio el skill reduciendo su tamano para que el modelo pudiera leerlo completo dentro del contexto disponible, y se agrego la regla de nodo `"base de datos"` o `"persistencia"` en `c4-contenedores.md`.

- Iteracion 5 — Resultado correcto

El modelo genero los cinco archivos correctamente usando `write_file` en orden, sin pausar. Todos los titulos sin tildes, mapa de trazabilidad con formato `Historia / evidencia | Decision | Artefacto`, links companion validos en `## Decisiones de arquitectura`, y `c4-contenedores.md` con nodo `Base de Datos` en el diagrama Mermaid.

## Historias priorizadas tomadas como base

Se tomaron como base **HU-01**, **HU-02** y **HU-03**:

- `HU-01` — consulta de turnos: es el punto de entrada del flujo principal y contaba con un `.feature` disponible como referencia concreta.
- `HU-02` — solicitud de turno: es la accion central del sistema, con reglas de negocio identificables en los insumos.
- `HU-03` — cancelacion de turno: cierra el ciclo de vida del turno y aparece mencionada en la entrevista desgrabada.

## Decisiones y tensiones registradas

### En la ADR (`adr-001-recorte-backend.md`)

Se delimito el recorte backend a los casos de uso de consulta, solicitud y cancelacion de turnos, con arquitectura hexagonal en capas y comunicacion via API REST JSON. La decision facilita iteraciones rapidas y pruebas aisladas, pero deja fuera usuarios, notificaciones y reportes para iteraciones futuras.

### En los C4

- `c4-contexto.md`: muestra el sistema de gestion de turnos y sus actores externos (usuario y administrador).
- `c4-contenedores.md`: cliente web, API REST y persistencia (base de datos).
- `c4-componentes.md`: las cuatro capas logicas del backend (Controller, Service, Domain, Repository) con trazabilidad a historias y reglas.

### Tensiones registradas en `## Riesgos y dudas`

- No quedo claro en los insumos si la confirmacion del turno es automatica o requiere aprobacion manual.
- El limite de turnos simultaneos por usuario no esta especificado en ningun input obligatorio.

## Insumos propios

No se agregaron insumos propios en `entregas/insumos/actividad-05/`.