# Ralph Goal

## Objetivo
Corregir las inconsistencias en el bloque Mermaid `erDiagram` dentro de `entregas/modelo-er/modelo-er.md`, asegurando que todos los nombres de entidades utilizados en las relaciones existan y estén declarados explícitamente como entidades dentro del mismo bloque.

## Fuente de verdad
- `entregas/modelo-er/modelo-er.md` (específicamente las definiciones de entidades del bloque `erDiagram`).

## Terminado significa
- Cada entidad que aparece en los extremos de una relación (`--`, `||`, `}`, etc.) dentro del bloque Mermaid cuenta con su correspondiente bloque de definición/declaración en el mismo gráfico.
- Los nombres de las entidades tienen consistencia exacta (mismo uso de mayúsculas/minúsculas y caracteres).
- El gráfico de Mermaid es válido y se renderiza correctamente sin errores de sintaxis.
- No se introducen nuevas entidades o relaciones fuera del alcance del modelo actual.

## Límites
Sólo modificar:
- `entregas/modelo-er/modelo-er.md`
- `entregas/ralph/ralph-status.md`

*Restricción absoluta:* No trabajar directamente sobre la rama `main` (mantenerse en la rama de trabajo `actividad-08`).

## Validación
- Revisar el código fuente con `git diff` para asegurar modificaciones quirúrgicas.
- Verificar visualmente o mediante herramienta sintáctica que el bloque `erDiagram` compile.
- Ejecutar el script local: `./scripts/preflight-actividad-08.sh`.

## Condición de detención
- Usar `GOAL_DONE` si todas las relaciones apuntan a entidades existentes y declaradas en el bloque.
- Usar `BLOCKED` si hay ambigüedad crítica en los nombres y no se puede deducir cuál es el correcto sin intervención humana.
- Usar `NEXT_CHECKPOINT` si se corrigió una parte de las relaciones pero aún quedan discrepancias por resolver en la siguiente vuelta.