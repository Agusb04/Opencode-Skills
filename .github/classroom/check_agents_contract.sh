#!/usr/bin/env bash

set -euo pipefail

grep -Fq 'No ejecutar `/init` de OpenCode ni otro inicializador que cree, reemplace o regenere `AGENTS.md`.' AGENTS.md
grep -Fq 'No reemplazar ni regenerar este archivo (`AGENTS.md`).' AGENTS.md
grep -Fq 'No modificar `opencode.json`.' AGENTS.md
grep -Fq 'No modificar archivos en `actividades/` ni `.github/`.' AGENTS.md
grep -Fq 'Crear skills nuevos dentro de `.opencode/skills/`.' AGENTS.md
grep -Fq 'Guardar entregas y evidencia en `entregas/`.' AGENTS.md
