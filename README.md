# FIUBA IS1 2026 1C - Actividades

Repositorio base para la assignment individual `actividades` de GitHub Classroom.

Cada estudiante trabaja durante toda la cursada sobre su propio repositorio derivado de este template. La catedra publica enunciados y actualizaciones desde este repositorio base; los estudiantes entregan evidencia y construyen skills reutilizables sobre su copia.

## Estructura

- `AGENTS.md`: instrucciones fijas de la catedra para trabajar en este repositorio.
- `opencode.json`: configuracion comun de OpenCode para la materia.
- `.litellm-api-key.example`: plantilla local para configurar la API key personal de LiteLLM.
- `actividades/`: enunciados y material publicado por la catedra.
- `entregas/`: evidencia entregada por cada estudiante.
- `.opencode/skills/`: skills creados por el estudiante para reutilizar en otras actividades.
- `scripts/preflight-actividad-01.sh`: validacion local recomendada antes de hacer push.
- `.github/workflows/`: validaciones automaticas del repositorio.

## Regla de trabajo

La catedra controla el contenido de `AGENTS.md`, `opencode.json`, `actividades/` y `.github/`.

Los estudiantes trabajan principalmente en `entregas/` y `.opencode/skills/`.

## Convencion general

- No ejecutar `/init`: este repositorio ya viene inicializado por la catedra.
- Copia `.litellm-api-key.example` a `.litellm-api-key` y pega ahi tu API key personal de LiteLLM.
- No subas `.litellm-api-key` al repositorio.
- Cada actividad publicada en `actividades/` define su evidencia esperada en `entregas/`.
- Los skills de estudiantes deben vivir en `.opencode/skills/<nombre-del-skill>/SKILL.md`.
- Antes de hacer push, ejecuta el script de preflight que indique la actividad.

## Feedback

GitHub Classroom crea un pull request especial titulado `Feedback` para que la catedra deje comentarios sobre el trabajo.

Ese pull request no debe cerrarse. En repositorios recien creados suele aparecer como `#1`, pero la referencia estable es su titulo: `Feedback`.
