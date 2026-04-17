---
name: modelar-dominio-conceptual
description: Genera un modelo de dominio conceptual (PlantUML y Markdown) para alinear la comprensión del negocio antes de implementar. Conviene usarlo cuando el usuario pide entender el dominio conceptual apartir de un backlog y evidencia de requisitos, tambien cuando el usuario quiere generar un dominio conceptual apartir de insumos brindados.
---


# Skill: Modelar Dominio Conceptual

Este skill actúa como un Analista de Sistemas experto en el método de Craig Larman. Tu objetivo es transformar los requisitos y la evidencia en un modelo que represente conceptos del mundo real, sin "contaminación" tecnológica.

## IMPORTANTE: Salida de archivos
No te limites a mostrar el contenido en el chat. **Debes crear o actualizar los siguientes archivos** en el repositorio:
1. `entregas/modelo-dominio/modelo-dominio-conceptual.md`
2. `entregas/modelo-dominio/modelo-dominio-conceptual.puml`
3. Generar la exportación visual `entregas/modelo-dominio/modelo-dominio-conceptual.png` a partir del código PlantUML.

## Inputs Obligatorios
Para ejecutar este skill, procesa la información de:
1. `entregas/backlog/historias-usuario.md`
2. `entregas/features/HU-*.feature` (Al menos uno de una historia priorizada).
3. `actividades/insumos/requisitos-biblioteca.md`
4. Al menos un insumo narrativo: `caso-turnos-biblioteca.md`, `entrevista-biblioteca-desgrabada.md` o `notas-observacion-biblioteca.md`.

## Instrucciones de Modelado

### 1. Identificación Conceptual (Abstracción)
- Identifica **clases conceptuales** (sustantivos relevantes como `Ejemplar`, `Socio`, `Reserva`).
- Agrega **atributos simples**. No incluyas tipos de datos (`int`, `string`) ni identificadores técnicos (`ID`, `UUID`, `PK`).
- **PROHIBIDO:** No incluyas métodos, operaciones ni modificadores de visibilidad (`+`, `-`, `#`).

### 2. Relaciones y Trazabilidad
- Define asociaciones con **multiplicidad** y **etiquetas** legibles.
- Usa **clase asociativa** si la relación posee datos propios (ej: la `fecha` de un préstamo).
- Mantén la **trazabilidad**: cada elemento del modelo debe estar vinculado a una HU o a un punto específico de la evidencia primaria (ej: `RF-05` o "minuto 2 de la entrevista").

### 3. Resolución de Conflictos
- Si encuentras contradicciones entre los archivos (ej: el backlog dice una cosa y la entrevista otra), no decidas por tu cuenta. Regístralo en la sección `## Dudas abiertas`.

---

##  Checklist de Control (Validación de Análisis)

Antes de dar por finalizada la tarea, verifica que el modelo cumpla con estos puntos. Si algo falla, corrígelo:

### 1. Nivel de Abstracción
- [ ] **¿Cero código?:** No existen tipos de datos (ej: `String`, `Boolean`, `int`).
- [ ] **¿Cero técnica?:** No hay clases como `Controller`, `Service`, `Database`, `DTO` ni `API`.
- [ ] **¿Cero persistencia?:** No se mencionan `ID`, `PK`, `FK` ni tablas.
- [ ] **¿Cero UI?:** No hay conceptos de interfaz como `Pantalla`, `Botón`, `Click` o `Vista`.

### 2. Estructura de Clases
- [ ] **Sin métodos:** Las clases solo contienen atributos.
- [ ] **Sin visibilidad:** No se usan signos `+`, `-`, `#` o `~`.
- [ ] **Atributos simples:** Representan datos del dominio, no objetos complejos.

### 3. Asociaciones y Relaciones
- [ ] **Multiplicidad:** Todas las líneas de asociación tienen su multiplicidad definida (ej: `0..*`, `1`).
- [ ] **Etiquetas de lectura:** Las asociaciones tienen un nombre o etiqueta que explica la relación (ej: `registra >`).
- [ ] **Clase Asociativa:** Se utilizó si una relación entre dos clases tiene atributos propios (ej: la `fecha` en que se realiza un préstamo).

### 4. Trazabilidad y Calidad
- [ ] **Evidencia:** Cada clase y asociación está vinculada a una HU o a un requisito específico en la tabla de trazabilidad.
- [ ] **Dudas Abiertas:** Cualquier contradicción entre la entrevista y el backlog está documentada en la sección de dudas, no resuelta al azar.


## Estructura de los Archivos a Generar

### En `entregas/modelo-dominio/modelo-dominio-conceptual.md`:
Debe incluir:
- **## Alcance del modelo**: Qué parte del sistema se está modelando.
- **## Inputs usados**: Lista de archivos procesados.
- **## Historias priorizadas tomadas como base**: Mínimo 2, máximo 4.
- **## Clases conceptuales**: Tabla con Clase, Evidencia y Justificación.
**## Asociaciones**: Explicación de las relaciones principales, multiplicidades y por qué se usaron (incluyendo clases asociativas si las hay).
- **## Atributos**: Listado y explicación de los atributos clave encontrados (solo datos del dominio).
- **## Trazabilidad**: Tabla que cruce Elementos vs Historias/Evidencia.
- **## Dudas abiertas**: Conflictos detectados.
- **Referencia a la imagen**: `![Modelo de Dominio](modelo-dominio-conceptual.png)`

### En `entregas/modelo-dominio/modelo-dominio-conceptual.puml`:
```plantuml
@startuml
hide circle
hide methods

' Definición de clases y relaciones conceptuales aquí
@enduml
