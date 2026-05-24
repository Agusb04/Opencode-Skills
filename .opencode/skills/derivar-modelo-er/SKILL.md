---
name: derivar-modelo-er
description: >
  Transforma un modelo de dominio conceptual en un modelo Entidad-Relación (ER) en Mermaid,
  con tipo de dato visible en cada columna y trazabilidad hacia historias de usuario y evidencia
  primaria. Usá este skill cuando necesites derivar un DER a partir de un backlog, features
  Gherkin y un modelo de dominio existente, especialmente en proyectos con insumos narrativos
  como entrevistas, casos de uso o notas de observación. Activá este skill ante frases como
  "crear modelo ER", "derivar DER", "entidad-relación desde el dominio", "modelar la base",
  "identificar entidades persistentes" o cualquier variante que implique pasar del modelo
  conceptual a un esquema relacional con atributos tipados. La salida principal se guarda en
  entregas/modelo-er/modelo-er.md. No exportes PNG ni SVG; el bloque Mermaid vive dentro
  del mismo Markdown.
---

# Skill: derivar-modelo-er

Convierte el modelo de dominio conceptual en un modelo ER en Mermaid, dejando visible
el tipo de dato de cada columna y sin descartar interesados por defecto.

---

## Inputs mínimos requeridos

Antes de empezar, confirmá que existen estos archivos:

| Archivo | Rol |
|---|---|
| `entregas/backlog/historias-usuario.md` | Recorte funcional activo |
| `entregas/features/HU-*.feature` | Criterios de aceptación en Gherkin |
| `entregas/modelo-dominio/modelo-dominio-conceptual.md` | Modelo de dominio en Markdown |
| `entregas/modelo-dominio/modelo-dominio-conceptual.puml` | Modelo de dominio en PlantUML |
| `actividades/insumos/requisitos-biblioteca.md` | Reglas del negocio explícitas |
| `actividades/insumos/caso-turnos-biblioteca.md` | Evidencia primaria: caso |


Si falta alguno de los inputs obligatorios, informalo antes de continuar.

---

## Proceso de derivación

### 1. Leer y entender el recorte funcional

- Leé `historias-usuario.md` y los archivos `.feature`.
- Identificá qué historias están priorizadas o en el sprint activo.
- Ese subconjunto define el alcance del modelo ER: no modelés todo el dominio de una vez.

### 2. Contrastar con el modelo de dominio conceptual

- Leé `modelo-dominio-conceptual.md` y `modelo-dominio-conceptual.puml`.
- Identificá clases, atributos y relaciones que corresponden a las historias priorizadas.
- Anotá las relaciones con atributos propios (clases de asociación): son candidatos a entidades intermedias en el ER.

### 3. Contrastar con evidencia primaria

- Leé al menos uno de los insumos primarios narrativos.
- Buscá: nombres de datos que no aparecen en el dominio conceptual, reglas de negocio que implican persistencia, actores con identidad propia.
- Marcá cualquier conflicto entre backlog, modelo conceptual e insumos primarios → irá a `## Dudas abiertas`, no se resuelve en silencio.

### 4. Identificar entidades persistentes

Criterios para incluir algo como entidad:

- Tiene identidad propia (no es un simple valor o descripción).
- Tiene atributos que el sistema necesita recordar.
- El modelo de dominio o la evidencia primaria le da nombre y propiedades.
- **Un interesado (actor) NO se descarta por defecto**: si el dominio le da identidad, atributos o persistencia, es entidad fuerte.

Criterios para **no** incluir algo como entidad:

- Suena a `Controller`, `Service`, `Repository`, `DTO`, `API`, `Endpoint`, `Screen`, `UI`, `Manager` → es vocabulario técnico, no de dominio.
- Es un valor simple sin identidad (e.g., un string de estado).

### 5. Definir atributos con tipos de dato

Para cada entidad, listá sus atributos con tipo de dato. Usá estos tipos canónicos del dominio (no SQL):

| Tipo canónico | Cuándo usarlo |
|---|---|
| `string` | Texto libre, nombres, descripciones |
| `int` | Números enteros, contadores |
| `decimal` | Importes, porcentajes, cantidades con decimales |
| `boolean` | Flags, estados binarios |
| `date` | Fechas sin hora |
| `datetime` | Fechas con hora |
| `time` | Hora del día |
| `enum(...)` | Valores acotados conocidos en el dominio |
| `id` | Clave primaria o foránea (tipo opaco, no SQL) |

Si no podés determinar el tipo de un atributo con evidencia suficiente, escribí `?` y registralo en `## Dudas abiertas`.

### 6. Definir relaciones y cardinalidades

Para cada relación:

- Nombrala con vocabulario del dominio (verbo o sustantivo de dominio, no técnico).
- Indicá cardinalidad: `||--o{`, `}o--||`, `||--||`, `}|--|{`, etc. (sintaxis Mermaid ER).
- Si la cardinalidad no queda clara con la evidencia disponible, no la supongas: registrala en `## Dudas abiertas`.
- Si una relación tiene atributos propios (clase de asociación en el MDD), creá una entidad intermedia.

### 7. Verificar trazabilidad

Cada entidad, atributo relevante y relación debe poder rastrearse a:

- Al menos una historia de usuario (HU-XXX).
- Al menos una referencia a evidencia o regla (insumo primario, requisito o feature).

### 8. Generar el output

Guardá el resultado en `entregas/modelo-er/modelo-er.md` con la estructura definida más abajo.

---

## Estructura de salida: `entregas/modelo-er/modelo-er.md`

```markdown
# Modelo Entidad-Relación

## Alcance del modelo

_Describí qué historias cubre este modelo y qué quedó fuera conscientemente._

## Inputs usados

| Input | Ruta |
|---|---|
| Backlog | entregas/backlog/historias-usuario.md |
| Features | entregas/features/ |
| Modelo de dominio (MD) | entregas/modelo-dominio/modelo-dominio-conceptual.md |
| Modelo de dominio (PUML) | entregas/modelo-dominio/modelo-dominio-conceptual.puml |
| Requisitos | actividades/insumos/requisitos-biblioteca.md |
| Evidencia primaria | actividades/insumos/<archivo-usado>.md |

## Historias priorizadas tomadas como base

| ID | Título | Prioridad |
|---|---|---|
| HU-001 | ... | Alta |

## Entidades persistentes

| Entidad | Descripción breve | Fuente principal |
|---|---|---|
| NombreEntidad | Qué representa | MDD / HU-XXX / Evidencia |

## Relaciones y cardinalidades

| Entidad A | Cardinalidad A | Relación | Cardinalidad B | Entidad B | Notas |
|---|---|---|---|---|---|
| NombreA | uno o más | realiza | cero o más | NombreB | Fuente: HU-XXX |

## Atributos y tipos

| Entidad | Atributo | Tipo | Obligatorio | Fuente |
|---|---|---|---|---|
| NombreEntidad | nombreAtributo | string | sí | HU-XXX / MDD |

## Diagrama ER

​```mermaid
erDiagram

    ENTIDAD_A {
        id idEntidadA
        string nombre
        date fechaCreacion
    }

    ENTIDAD_B {
        id idEntidadB
        string descripcion
        boolean activo
    }

    ENTIDAD_A ||--o{ ENTIDAD_B : "relacion"
​```

## Trazabilidad

| Elemento | Historia | Evidencia / Regla |
|---|---|---|
| ENTIDAD_A | HU-001 | requisitos-biblioteca.md §3 |
| ENTIDAD_A.nombre | HU-001 | entrevista §párrafo X |
| ENTIDAD_A → ENTIDAD_B | HU-002 | caso-turnos §sección Y |

## Dudas abiertas

| # | Elemento | Duda | Opciones posibles |
|---|---|---|---|
| 1 | ENTIDAD_X.atributo | No queda claro si es string o enum | string libre / enum(valorA, valorB) |
| 2 | Relación A-B | Cardinalidad no confirmada por evidencia | uno a uno / uno a muchos |
```

---

## Checklist de calidad antes de entregar

Antes de guardar el output, verificá cada ítem:

- [ ] Todas las entidades tienen al menos una referencia a historia de usuario y una a evidencia.
- [ ] Todos los atributos tienen tipo de dato explícito (o `?` con registro en Dudas abiertas).
- [ ] Todas las relaciones tienen cardinalidad visible en el diagrama Mermaid.
- [ ] Ninguna entidad tiene nombre técnico (`Controller`, `Service`, `DTO`, `API`, etc.).
- [ ] Los interesados con identidad en el dominio están incluidos como entidades (no descartados por ser "solo actores").
- [ ] Los conflictos entre fuentes están en `## Dudas abiertas`, no resueltos en silencio.
- [ ] El bloque `erDiagram` usa vocabulario del dominio, no nombres de tablas SQL.
- [ ] No hay referencias a arquitectura, patrones técnicos, UI, endpoints ni capas de persistencia.
- [ ] El alcance cubre las historias priorizadas, no la totalidad del dominio.
- [ ] No hay PNG ni SVG exportados; el diagrama vive en el Markdown.

---

## Cómo resolver conflictos entre fuentes

| Situación | Acción |
|---|---|
| El backlog menciona un dato que el MDD no tiene | Incluirlo como atributo tentativo, registrar en Trazabilidad con fuente = HU-XXX |
| El MDD tiene una clase que el backlog no cubre | No incluirla en este modelo (está fuera del alcance activo); mencionarla en Alcance como exclusión consciente |
| La evidencia primaria contradice el MDD | No resolver en silencio; registrar ambas versiones en Dudas abiertas |
| Un actor del dominio tiene atributos persistentes | Incluirlo como entidad fuerte; no descartarlo por ser "solo un usuario" |
| Una cardinalidad no está respaldada por evidencia | Escribir la mejor hipótesis y registrarla en Dudas abiertas con las opciones posibles |

---

## Criterios de control rápido

Si alguno de estos síntomas aparece, revisá antes de continuar:

| Síntoma | Problema probable |
|---|---|
| Entidad llamada `UsuarioController` o `TurnoService` | Se coló vocabulario técnico |
| Atributo sin tipo o con tipo `object` / `any` | Falta tipado de dominio |
| Relación sin cardinalidad en el diagrama | Incompleta |
| Actor del dominio ausente sin justificación | Posible omisión injustificada |
| Todo el dominio modelado de una vez | Recorte demasiado amplio; acotá a las historias priorizadas |
| Dudas abiertas vacías en un dominio complejo | Sospechoso; es normal tener dudas |

---

## Notas sobre reuso

Este skill está diseñado para usarse más de una vez a lo largo del proyecto:

- En cada iteración, ajustá el **alcance** según las historias activas.
- Las `## Dudas abiertas` de una iteración son insumo para la siguiente.
- El diagrama Mermaid puede crecer incrementalmente; no hace falta rehacer todo.
- Si el dominio cambia (nuevo MDD), releer la sección de contrastación y actualizar solo las entidades afectadas.