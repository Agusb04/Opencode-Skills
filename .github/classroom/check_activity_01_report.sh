#!/usr/bin/env bash

set -euo pipefail

test -f entregas/actividad-01.md
grep -Fq '## Entorno' entregas/actividad-01.md
grep -Fq '## Skills creados' entregas/actividad-01.md
grep -Fq '## Sesion compartida' entregas/actividad-01.md
grep -Fq '## Iteraciones realizadas' entregas/actividad-01.md
