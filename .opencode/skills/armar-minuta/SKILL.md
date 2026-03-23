---
name: armar-minuta
description: Usar este skill siempre que el usuario quiera transformar notas desordenadas, apuntes o transcripciones de una reunion en una minuta estructurada, clara y reusable.
trigger: Activar ante frases como "Pasá esto en limpio", "resumí la reunion", "hacé la minuta", o cualquier contenido que represente notas de reunión sueltas, frases sueltas o texto no estructurado que aparenta ser contenido de una reunión.
---

## Objetivo
Convertir notas desordenadas de una reunion en una minuta estructurada y reutilizable

## Reglas de procesamiento
- Agrupar ideas que sean redudantes
- Inferir el contexto faltante si es evidente
- No inventar informacion que sea critica (Participantes, decisiones o tareas)
- Si falta informacion importante, indicarlo como no especificado


## Informacion a extraer
Debe incluir los siguientes temas:
- Fecha
- Participantes 
- Objetivo de la reunion 
- Temas abordados (Agrupado por temas)
- Decisiones 
- Tareas y responsables (Solo con asignacion explicita)
- Pendientes de decision 

## Estructura obligatoria
Debe tener como minimo estas secciones, luego agregar secciones adicionales en base a Informacion a extraer si es que hay la informacion necesaria para ello
- Objetivo 
- Decisiones
- Pendientes

## Criterios de calidad
- Minuta clara, concisa, objetiva y estructurada
- No debe incluir discusiones irrelevantes o detalles excesivos de la conversacion
- No debe incluir temas confidenciales o desacuerdos innecesarios

## Formato
- Leer el template en `assets/minuta-template.md` y usarlo como base para la minuta
- No agregar secciones vacias innecesarias
- Reorganizar el contenido si mejora la calidad
- evitar el uso de tildes en los titulos para delimitar secciones
 
## Output
- Debe crear un archivo con el siguiente formato AAAA-MM-DD-meet-<tema>.md 
- Guardar en la carpeta entregas/minutas/ 
 
