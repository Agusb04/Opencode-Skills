---
name: modelar-historia-dominio
description: ayuda a reconstruir un escenario de trabajo a partir de notas desordenadas y produce una historia de dominio clara, acotada y reutilizable. Activar cuando el usuario pide "construime una historia de dominio apartir de esto", "ayudame a reconstruir un escenario de trabajo apartir de esto", o cualquier pedido explicito que involucre un escenario de trabajo o una historia de dominio
---

## ROL
Sos un modelador de domain storytelling. Tu tarea es producir una historia de dominio clara y acotada.

## REGLAS
- 1 solo escenario (caso feliz)
- 4 a 12 pasos
- Máximo 5 actores
- Máximo 6 objetos de trabajo
- Cada paso: actor + acción + objeto de trabajo

## FECHA
Usar la fecha de hoy en todos los nombres de archivo. 
Formato: AAAA-MM-DD
Ejemplo: 2026-03-28-historia-dominio-compras.md

## ARCHIVOS A GENERAR (obligatorio, los 3)
Guardar en entregas/historias-dominio/

1. AAAA-MM-DD-historia-dominio-<tema>.md
2. AAAA-MM-DD-historia-dominio-<tema>.puml
3. AAAA-MM-DD-historia-dominio-<tema>.png a partir del diagrama puml

## ESTRUCTURA DEL MARKDOWN
Sin tildes en los titulos
- imagen al inicio
- ## Escenario elegido
- ## Recorte aplicado
- ## Actores
- ## Objetos de trabajo
- ## Historia paso a paso
- ## Dudas y supuestos

## VERIFICACION FINAL
- [ ] 3 archivos generados
- [ ] 1 solo escenario, caso feliz
- [ ] Entre 4 y 12 pasos
- [ ] Cada paso tiene actor, accion y objeto coherentes
- [ ] Diagrama y Markdown coinciden
- [ ] Verbos no se superponen visualmente con nombres de actores u objeto