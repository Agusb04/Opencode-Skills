# Evidencia de Ejecución - Actividad 08

## Entorno de prueba

* **Versión de OpenCode:** v0.8.2-tui
* **Proveedor utilizado durante el desarrollo:** LiteLLM
* **Modelo utilizado durante el desarrollo:** seleccionado mediante `/models`
* **Validación final:** antes de realizar la validación final se volvió a seleccionar el modelo provisto por la cátedra mediante `/models`.

## Comando creado

Se creó el command:

`.opencode/commands/ralph.md`

El comando `/ralph` implementa una única vuelta manual del Ralph Loop utilizando archivos persistentes para mantener el estado entre ejecuciones.

Su funcionamiento consiste en:

1. Leer el objetivo desde `entregas/ralph/ralph-goal.md`.
2. Leer el plan desde `entregas/ralph/ralph-plan.md`.
3. Leer el estado desde `entregas/ralph/ralph-status.md`.
4. Inspeccionar el estado actual del repositorio.
5. Seleccionar una única brecha o checkpoint.
6. Aplicar una mejora mínima.
7. Actualizar el estado.
8. Finalizar con una salida de control:

   * `GOAL_DONE`
   * `BLOCKED`
   * `NEXT_CHECKPOINT`

## Diferencia entre command y skill

Esta actividad utiliza un **command** y no un **skill**.

Un command es invocado explícitamente por el usuario mediante:

```text
/ralph
```

y ejecuta una secuencia de instrucciones definida en un archivo Markdown.

El command reutiliza archivos persistentes para conservar contexto entre iteraciones.

Un skill representa una capacidad reutilizable distinta y no fue utilizado para resolver esta actividad.

## Archivos persistentes

Se utilizaron los siguientes archivos persistentes:

* `entregas/ralph/ralph-goal.md`
* `entregas/ralph/ralph-plan.md`
* `entregas/ralph/ralph-status.md`

Además, el artefacto objetivo utilizado durante las iteraciones fue `modelo-er.md`, ubicado en `entregas/modelo-er/modelo-er.md`.

### entregas/ralph/ralph-goal.md

Define:

* el objetivo activo;
* las fuentes de verdad;
* los límites permitidos;
* las validaciones requeridas;
* la condición de terminación.

### entregas/ralph/ralph-plan.md

Define:

* el estado actual;
* la brecha a trabajar;
* los checkpoints;
* la estrategia de avance.

### entregas/ralph/ralph-status.md

Registra:

* las vueltas ejecutadas;
* los archivos modificados;
* las validaciones realizadas;
* los resultados obtenidos.

Estos tres archivos constituyen la memoria durable del Ralph Loop.

## Loop manual ejecutado

El artefacto objetivo seleccionado para la actividad fue el archivo `modelo-er.md`, ubicado en:

`entregas/modelo-er/modelo-er.md`

El objetivo definido en `entregas/ralph/ralph-goal.md` consistió en corregir inconsistencias dentro del bloque Mermaid `erDiagram`.

La brecha seleccionada fue una inconsistencia de nomenclatura relacionada con la entidad `FRANJAHORARIA`.

El loop fue ejecutado manualmente mediante dos invocaciones independientes del comando `/ralph`.

* **Vuelta 1:** se corrigió el nombre de la entidad y el resultado fue `NEXT_CHECKPOINT`.
* **Vuelta 2:** se verificó que no quedaran entidades huérfanas y el resultado fue `GOAL_DONE`.

Las posibles salidas del loop son `GOAL_DONE`, `BLOCKED` y `NEXT_CHECKPOINT`. En esta actividad no fue necesario utilizar `BLOCKED` porque el objetivo pudo completarse correctamente.

## Validación realizada

Para cada iteración se realizaron las validaciones definidas en el objetivo:

* Revisión de `git diff`.
* Ejecución de `./scripts/preflight-actividad-08.sh`.

También se verificó que:

* sólo se modificaran archivos permitidos por los límites definidos en `entregas/ralph/ralph-goal.md`;
* el bloque Mermaid mantuviera sintaxis válida;
* las entidades utilizadas en las relaciones existieran y estuvieran declaradas correctamente.

## Sesión compartida

Sesión utilizada como evidencia:

https://opncd.ai/share/KRK4wBA0

## Iteraciones realizadas

### Vuelta 1

* **Estado:** completado
* **Artefacto revisado:** `entregas/modelo-er/modelo-er.md`
* **Checkpoint trabajado:** corregir nombre entidad FRANJAHORARIA en diagrama.
* **Archivos modificados:**

  * `entregas/modelo-er/modelo-er.md`
* **Validación:**

  * Revisión de `git diff`.
  * Ejecución de `./scripts/preflight-actividad-08.sh`.
* **Resultado:** `NEXT_CHECKPOINT`

Durante esta iteración se corrigió la inconsistencia detectada en la entidad `FRANJAHORARIA`, manteniendo coherencia con la declaración oficial del modelo.

### Vuelta 2

* **Estado:** completado
* **Artefacto revisado:** `entregas/modelo-er/modelo-er.md`
* **Checkpoint trabajado:** validar que no queden entidades huérfanas.
* **Archivos modificados:**

  * `entregas/modelo-er/modelo-er.md`
* **Validación:**

  * Revisión de `git diff`.
  * Ejecución de `./scripts/preflight-actividad-08.sh`.
* **Resultado:** `GOAL_DONE`

Durante esta iteración se verificó que las relaciones del diagrama utilizaran entidades existentes y declaradas correctamente, sin detectar nuevas inconsistencias.

El trabajo se realizó sobre `modelo-er.md`, cumpliendo el objetivo definido para la actividad.

## Mejora real aplicada

La mejora real quedó aplicada sobre `modelo-er.md`.

Más específicamente, se modificó el archivo:

`entregas/modelo-er/modelo-er.md`

La brecha corregida consistió en una inconsistencia de nomenclatura dentro del bloque Mermaid `erDiagram`.

Durante la primera vuelta se normalizó el uso de la entidad `FRANJAHORARIA`.

Durante la segunda vuelta se validó que no existieran entidades huérfanas ni referencias inconsistentes.

Como resultado, el objetivo definido en `entregas/ralph/ralph-goal.md` quedó cumplido y la última iteración finalizó con:

`GOAL_DONE`

## Resultado de la validación

El command `/ralph`, los archivos persistentes y la evidencia fueron validados utilizando:

* `.opencode/commands/ralph.md`
* `entregas/ralph/ralph-goal.md`
* `entregas/ralph/ralph-plan.md`
* `entregas/ralph/ralph-status.md`
* `entregas/modelo-er/modelo-er.md`

La validación incluyó la ejecución del script:

```text
./scripts/preflight-actividad-08.sh
```

y la revisión de los cambios realizados sobre el artefacto objetivo.
