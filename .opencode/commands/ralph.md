---
description: Ejecuta una única vuelta manual del Ralph Loop usando objetivo, plan y estado persistente. Conviene usarlo para avanzar un solo checkpoint controlado sobre un artefacto definido en ralph-goal.md. Este command no es un skill.
---
### Diferencia con un skill

Este comando es un **command manual** invocado mediante `/ralph`.

No es un **skill**

El usuario ejecuta explícitamente `/ralph` para realizar una única vuelta del loop utilizando los archivos persistentes `ralph-goal.md`, `ralph-plan.md` y `ralph-status.md`.

### Contexto de Ejecución
Leé atentamente la memoria durable del loop antes de tomar cualquier acción:
- @entregas/ralph/ralph-goal.md
- @entregas/ralph/ralph-plan.md
- @entregas/ralph/ralph-status.md

### Estado del Repositorio
Inspecciona los cambios actuales en el espacio de trabajo:
!`git status --short`

### Entrada del Usuario
Instrucción o foco específico para esta iteración:
$ARGUMENTS

---

### Instrucciones del Motor Ralph Loop

Actuás como un agente de ejecución iterativa. Tu objetivo es avanzar un único checkpoint de manera segura y controlada siguiendo estas directivas estrictas:

1. **Modificación Directa de Archivos (Restricción de Consola):**
   - *PROHIBICIÓN:* No escribas scripts de bash, comandos de consola ni le des instrucciones al usuario para ejecutar comandos en la terminal para editar el código o los archivos.
   - *ACCIÓN:* Debes aplicar los cambios directamente editando y modificando el contenido de los archivos permitidos dentro del repositorio utilizando tus herramientas nativas de edición de archivos.

2. **Gestión Correlativa de Vueltas (Estrategia de Edición No Destructiva):**
   - Analizá todo el archivo `entregas/ralph/ralph-status.md` antes de proponer cambios para entender su estructura completa.
   - **Caso Vuelta 1 Inicial:** Si el archivo contiene únicamente la estructura vacía bajo el título `## Vuelta 1`, edita **únicamente** esas líneas vacías rellenándolas con la información real de tu iteración. Mantén intacto el título principal `# Ralph Status`.
   - **Caso Vuelta N + 1 (Adición estricta):** Si la última vuelta registrada en el archivo ya figura con un estado "completado" o un resultado cerrado (`NEXT_CHECKPOINT`), **está terminantemente PROHIBIDO reemplazar, borrar o sobreescribir esa vuelta**. Tu herramienta de edición debe conservar todo el texto preexistente del archivo y realizar un **APPEND** (añadir al final del archivo) una nueva sección (`## Vuelta 2`, `## Vuelta 3`, etc.) clonando exactamente el bloque de formato.
   - *REGLA DE ORO:* Un historial destruido o pisado invalida la entrega. Asegúrate de que los bloques de las vueltas anteriores permanezcan intactos en el archivo final.

3. **Formato Estricto para Nuevas Vueltas:**
   Cuando generes o completes una sección de vuelta (`## Vuelta N`), usa exactamente esta estructura de campos en formato Markdown:
   ```md
   ## Vuelta N
   - **Estado:** [completado o en curso]
   - **Artefacto revisado:** [ruta del archivo editado]
   - **Checkpoint trabajado:** [descripción de la brecha corregida]
   - **Archivos modificados:**
     - [lista de archivos]
   - **Validación:**
     - [x] Revisión de `git diff`
     - [x] Ejecución de `./scripts/preflight-actividad-08.sh`
   - **Resultado:** [Etiqueta de control]
   - **Próximo paso:** [Descripción del paso siguiente]
4. **Identificar el Artefacto y Límites:**
   - Lee `ralph-goal.md` para entender qué archivo específico (el artefacto objetivo) estás modificando en este ciclo, cuáles son sus fuentes de verdad y qué restricciones de alcance ("Límites") aplican. No alteres ningún archivo fuera de esos límites.

5. **Ejecutar un Solo Checkpoint:**
   - No intentes resolver todo el objetivo de golpe en una sola ejecución. Elige la brecha más pequeña identificada en el plan o en el "Próximo paso" de la vuelta anterior, y aplica una mejora mínima, limpia y quirúrgica sobre el archivo objetivo.

6. **Validar y Actualizar el Estado:**
   - Asegúrate de que el bloque de la vuelta que estás trabajando en `entregas/ralph/ralph-status.md` quede completamente lleno con datos reales, reflejando el estado real del repositorio tras tu edición. Cambia los checkbox de validación a `[x]` una vez procesados los cambios.

7. **Cierre de Ciclo:**
   - Finalizá tu respuesta en el chat de OpenCode imprimiendo de forma visible una (y solo una) de las siguientes etiquetas de control según corresponda:
     - `GOAL_DONE`: Si el objetivo general de `ralph-goal.md` se cumplió por completo.
     - `BLOCKED`: Si no podés avanzar por falta de información o ambigüedad.
     - `NEXT_CHECKPOINT`: Si la mejora de esta vuelta fue exitosa pero aún quedan pasos pendientes para la próxima invocación.