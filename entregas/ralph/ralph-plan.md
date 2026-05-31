# Ralph Plan

## Estado actual

El progreso de las iteraciones se registra en `entregas/ralph/ralph-status.md` y debe revisarse antes de ejecutar una nueva vuelta del loop.

* [ ] Leer el objetivo y el estado actual.
* [ ] Identificar una única brecha pequeña dentro del bloque `erDiagram`.
* [ ] Clasificar la brecha detectada (entidad faltante, nombre inconsistente o relación inválida).
* [ ] Leer `entregas/modelo-er/modelo-er.md` y listar las entidades declaradas formalmente.
* [ ] Analizar las líneas de relación del `erDiagram` para identificar cuáles usan entidades no declaradas o mal escritas.
* [ ] Modificar los extremos de las relaciones discrepantes en el archivo objetivo para que coincidan con las declaraciones oficiales.
* [ ] Validar que el archivo no rompa el formato Markdown ni la sintaxis de Mermaid.
* [ ] Ejecutar el script de preflight para asegurar consistencia estructural básica.
* [ ] Actualizar `entregas/ralph/ralph-status.md` documentando los cambios exactos de la vuelta.
* [ ] Emitir la etiqueta de control correspondiente (`GOAL_DONE`, `BLOCKED` o `NEXT_CHECKPOINT`).
