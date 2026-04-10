---
name: derivar-historias-y-features
description: Convierte evidencia de descubrimiento (requisitos, entrevistas, casos de uso,notas de observación) en historias de usuario priorizadas y archivos `.feature` listos para desarrollo. Usá este skill siempre que tengas uno o más insumos deanálisis (requisitos funcionales, transcripciones, notas de campo, casos de uso)y necesites producir un backlog con trazabilidad visible más escenarios Gherkinpor historia priorizada. También usalo cuando el usuario pida "derivar historias","escribir features", "armar el backlog" o "pasar los requisitos a historias".
---
 
## Objetivo
 
Leer uno o más insumos de descubrimiento y producir:
 
1. **`entregas/backlog/historias-usuario.md`** — backlog principal con evidencia,
   historias candidatas, historias priorizadas, trazabilidad y dudas abiertas.
2. **`entregas/features/HU-NN.feature`** — un archivo `.feature` por cada historia
   priorizada (1:1), sin archivos `.feature` adicionales.
 
No producir ningún otro Markdown obligatorio por historia.
 
## Alcance del skill
- derivar historias a partir de evidencia explícita, sin inventar necesidades que no aparezcan en el material;
- priorizar entre 2 y 4 historias;
- aplicar INVEST como heurística de control sobre las historias priorizadas;
- producir un backlog principal en Markdown;
- producir un archivo `.feature` por cada historia priorizada;
- dejar trazabilidad visible entre historia, evidencia y feature;
- evitar bajar a decisiones de UI, arquitectura o modelo de dominio detallado, porque eso queda para actividades posteriores.
 
## Paso 1 — Leer los insumos
 
Leé todos los archivos proporcionados. Identificá y anotá mentalmente:
 
| Tipo de evidencia | Dónde buscar |
|---|---|
| Requisitos funcionales (RF-XX) | archivo de requisitos |
| Reglas de negocio (RN-XX) | archivo de requisitos o notas |
| Necesidades de usuarios | entrevistas, notas de observación |
| Flujos o casos de uso | caso de uso, diagramas narrativos |
 
> **Regla anti-invención**: si una necesidad no aparece en ningún insumo, no la incluyas.
> No inferir funcionalidad nueva. No agregar pantallas, modelos o arquitectura.
 
---
 
## Paso 2 — Derivar historias candidatas
 
Escribí al menos 4 historias candidatas con el formato:
 
```
Como <rol>, quiero <acción> para <beneficio>.
```
 
Cada historia debe:
- tener un ID correlativo `HU-NN` (HU-01, HU-02, …).
- citar al menos una evidencia concreta (RF-XX, RN-XX, nombre de entrevistado, etc.).
- cubrir una sola capacidad (no mezclar login + reserva en una historia).
 
---
 
## Paso 3 — Priorizar entre 2 y 4 historias
 
Elegí las historias que:
- corresponden al flujo principal del dominio (happy path primero),
- tienen evidencia sólida (aparecen en más de un insumo o son explícitas),
- desbloquean otras historias dependientes.
 
Descartá o postergá historias que:
- son solo variantes de error de otra historia ya priorizada,
- tienen evidencia débil (mencionadas una vez, de pasada),
- requieren decisiones de UI o arquitectura para definirse.
 
---
 
## Paso 4 — Chequear INVEST antes de escribir cada `.feature`
 
Por cada historia priorizada, verificá mentalmente:
 
| Criterio | Pregunta de control |
|---|---|
| **I**ndependiente | ¿Puede desarrollarse sin depender de otra historia? |
| **N**egociable | ¿La solución técnica queda abierta? |
| **V**aliosa | ¿Aporta valor al usuario final? |
| **E**stimable | ¿Podría un equipo dimensionarla? |
| **S**mall | ¿Cabe en una iteración corta (1–2 semanas)? |
| **T**esteable | ¿Puede verificarse con escenarios concretos? |
 
Si una historia no pasa S o T, partila o reformulala antes de continuar.
 
---
 
## Paso 5 — Escribir `entregas/backlog/historias-usuario.md`
 
Usar `assets/historias-usuario-template.md` como referencia para armar el archivo.
 
> **Acción requerida**: usar la herramienta `create_file` para crear el archivo físico
> en `entregas/backlog/historias-usuario.md`. No mostrar el contenido como bloque
> de código en la respuesta — el archivo debe existir en el sistema de archivos.
 
---
 
## Paso 6 — Escribir los archivos `.feature`
 
Creá **un** archivo `.feature` por cada historia priorizada, en
`entregas/features/HU-NN.feature`.
 
Usar `assets/HU-NN.feature` como plantilla de referencia para armar los archivos,
donde dice NN hay que reemplazar con el número de la historia (ej: `HU-02.feature`).
 
> **Acción requerida**: usar la herramienta `create_file` para crear **cada** archivo
> `.feature` físicamente en `entregas/features/`. No mostrar el contenido como bloque
> de código en la respuesta — cada archivo debe existir en el sistema de archivos.
>
> **CRÍTICO**: este paso es obligatorio. Por cada historia en `## Historias priorizadas`
> del backlog DEBE existir un archivo `.feature` correspondiente. No finalizar la
> ejecución hasta haber creado todos los archivos.
 
### Reglas obligatorias
- Primera línea: `# language: es`
- Una sola `Característica:` alineada con la historia fuente.
- Entre 1 y 3 `Escenario:`.
- Empezá con el happy path; sumá una variante solo si hay evidencia explícita.
- Reflejá las reglas de negocio visibles en el backlog (RN-XX).
- No uses `@template`, `<PLACEHOLDER>` ni texto entre corchetes sin valor concreto.
- No bajes a decisiones de UI (botones, colores, campos de formulario).
 
---
 
## Paso 7 — Verificar entrega completa
 
Antes de finalizar, verificá que existan los siguientes archivos en el sistema de archivos:
 
- [ ] `entregas/backlog/historias-usuario.md`
- [ ] Un archivo `entregas/features/HU-NN.feature` por **cada** historia priorizada
 
Si falta algún `.feature`, crearlo con `create_file` antes de responder al usuario.
Reportar al usuario la lista de archivos creados con sus rutas exactas.
 
---
 
## Criterios de control — qué evitar
 
| Problema | Señal de alerta | Acción correctiva |
|---|---|---|
| Historia sin evidencia | No hay RF-XX ni cita de entrevista | Eliminar o marcar como "sin respaldo" |
| Historia demasiado grande | Necesitaría >1 iteración o mezcla roles | Partirla en dos historias |
| Historia mezclada | Describe dos capacidades distintas | Separar en HU-NN y HU-NN+1 |
| Feature sin historia priorizada | El `.feature` no aparece en `## Historias priorizadas` | Borrar o mover a backlog |
| Copiar texto crudo | El escenario reproduce literalmente el requisito | Reescribir en lenguaje de comportamiento observable |
| Detalle de UI/arquitectura | Menciona campos, endpoints, tablas, colores | Quitar; eso es trabajo de actividades posteriores |
| Feature como bloque de código | El `.feature` aparece en la respuesta pero no como archivo | Usar `create_file`; no mostrar como bloque Markdown |
 
---
 
## Estructura de entrega esperada
 
```
entregas/
├── backlog/
│   └── historias-usuario.md        ← backlog principal (único Markdown obligatorio)
└── features/
    ├── HU-01.feature               ← uno por historia priorizada
    ├── HU-02.feature
    └── ...                         ← tantos como historias priorizadas haya (2–4)
```
 
No se requiere ningún otro archivo Markdown por historia individual.