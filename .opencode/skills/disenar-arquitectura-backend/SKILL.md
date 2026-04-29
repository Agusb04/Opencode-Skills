---
name: disenar-arquitectura-backend
description: |
  Transforma backlog, features y modelo de dominio conceptual en un primer recorte
  de arquitectura backend documental y trazable, sin codigo.
  Usalo cuando tengas historias priorizadas, al menos un .feature y un modelo de
  dominio, y necesites producir ADR, diagramas C4 y un documento de arquitectura.
  No sirve para generar codigo, SQL, pantallas ni referencias a otros repos.
---

# Skill: disenar-arquitectura-backend

## Inputs obligatorios

Leer antes de escribir cualquier output:

- `entregas/backlog/historias-usuario.md`
- al menos un `entregas/features/HU-*.feature`
- `entregas/modelo-dominio/modelo-dominio-conceptual.md`
- `entregas/modelo-dominio/modelo-dominio-conceptual.puml`
- `actividades/insumos/requisitos-biblioteca.md`
- al menos uno: `caso-turnos-biblioteca.md` | `entrevista-biblioteca-desgrabada.md` | `notas-observacion-biblioteca.md`

## Outputs obligatorios

Escribir los cinco archivos en orden, sin pausar, usando `write_file` para cada uno.
No volcar contenido en el chat.

1. `entregas/arquitectura/arquitectura-backend.md`
2. `entregas/arquitectura/adr-001-recorte-backend.md`
3. `entregas/arquitectura/c4-contexto.md`
4. `entregas/arquitectura/c4-contenedores.md`
5. `entregas/arquitectura/c4-componentes.md`

Al terminar el archivo 5, confirmar las cinco rutas escritas.

## Reglas generales

- Ningun titulo de seccion lleva tildes en ningun archivo. Escribir siempre sin tildes:
  `## Alcance tecnico`, `## Proposito`, `## Decision`, `## Consecuencias`, etc.
- No incluir codigo, pseudocodigo, SQL ni modelos ER.
- No mencionar TPI, TPG, Storybook ni otros repos.
- Si algo no cierra entre inputs, registrarlo en `## Riesgos y dudas`, no resolverlo en silencio.

## Contrato: arquitectura-backend.md

Secciones en este orden (sin tildes):

```
## Alcance tecnico
## Inputs usados
## Historias priorizadas tomadas como base
## Decisiones de arquitectura
## Responsabilidades por capa
## Mapa de trazabilidad
## Riesgos y dudas
```

- `## Inputs usados`: listar todos los inputs obligatorios usados.
- `## Historias priorizadas tomadas como base`: entre 2 y 4 historias `HU-*` con una linea de justificacion cada una.
- `## Decisiones de arquitectura`: debe incluir esta referencia explicita a los archivos companion:
  `Ver detalle en [adr-001-recorte-backend.md](adr-001-recorte-backend.md), [c4-contexto.md](c4-contexto.md), [c4-contenedores.md](c4-contenedores.md) y [c4-componentes.md](c4-componentes.md).`
- `## Responsabilidades por capa`: tabla con columnas Capa | Responsabilidad principal | Inputs del dominio. Incluir Controller, Service, Domain y Repository.
- `## Mapa de trazabilidad`: tabla con columnas `Historia / evidencia | Decision | Artefacto`. Cada fila debe tener una historia `HU-*`, una regla o evidencia `RF-*`/`RN-*`, y un artefacto `c4-*.md` o `adr-001-*.md`. Ejemplo:
  ```
  | Historia / evidencia | Decision | Artefacto |
  |---|---|---|
  | HU-01, RF-01 | consulta de disponibilidad | c4-componentes.md |
  | HU-02, RN-01 | solicitud de turno en Service | c4-contenedores.md |
  ```
  No uses otro formato de tabla para esta seccion.

## Contrato: adr-001-recorte-backend.md

Secciones (sin tildes):

```
## Contexto
## Decision
## Consecuencias
```

Foco: dejar explicito el recorte backend elegido y por que conviene para esta iteracion.

## Contrato: archivos C4

Cada archivo C4 debe tener (sin tildes):

```
## Proposito
```

Y al menos un bloque Mermaid inline. Ejemplo:

```mermaid
flowchart LR
  Cliente --> Backend
  Backend --> BaseDeDatos
```

- `c4-contexto.md`: mostrar sistema y actores externos.
- `c4-contenedores.md`: mostrar cliente, backend y persistencia. El diagrama debe mencionar explicitamente "base de datos" o "persistencia" como nodo.
- `c4-componentes.md`: mostrar Controller, Service, Domain y Repository.

## Checklist antes de terminar

- [ ] 5 archivos escritos con `write_file`.
- [ ] Ningun titulo tiene tildes.
- [ ] `arquitectura-backend.md` referencia los 4 archivos companion.
- [ ] Mapa de trazabilidad conecta historias, reglas y artefactos.
- [ ] C4 tienen `## Proposito` y bloque Mermaid.
- [ ] No hay codigo, SQL ni referencias prohibidas.
- [ ] Conflictos en `## Riesgos y dudas`.