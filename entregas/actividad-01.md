# Actividad 01 - Evidencia

## Entorno
- **Sistema operativo:** Linux mint 22.1
- **Entorno de trabajo:** Terminal: Kitty, Shell: zsh, editor de texto: Nano 
- **Versión de OpenCode:** 1.2.27

---

## Skills creados
Se crearon los siguientes skills:

- **armar-minuta:** Permite transformar notas desordenadas o transcripciones de reuniones en una minuta estructurada, clara y reusable.
- **preparar-entrevista:** Permite diseñar entrevistas estructuradas para usuarios o stakeholders, enfocadas en descubrir necesidades reales y validar hipótesis.

---

## Sesion compartida
- **Link:**
- https://opncd.ai/share/mddcr2kq 
- https://opncd.ai/share/ifv3itVB

---

## Iteraciones realizadas
- Realize varias pruebas usando las sesiones de arriba, y por mi cuenta usando modelos gratuitos que incluian opencode

### Pruebas realizadas
- Se probó el skill `armar-minuta` utilizando notas desordenadas simulando una reunión, incluyendo decisiones, tareas y comentarios informales a partir del insumo brindado por la catedra, testeando distintos modelos gratis para verificar el output. Probe distintas formas de pedirle que use el skill a ver si mi trigger cubria la mayoria de casos.
- Se probó el skill `preparar-entrevista` a partir del insumo brindado por la catedra, tambien use distintos modelos gratis para verificar el output.
Probe distintas formas de pedirle que use el skill para detectar si el trigger cubria muchos casos.

### Insumos utilizados
- 2026-03-12-meeting-arranque-is1.md
- caso-turnos-biblioteca.md

### Mejoras realizadas
Luego de las pruebas, se realizaron las siguientes mejoras:

- **En `armar-minuta`:**
  - Mejora del trigger para detectar más casos implícitos.
  - Ajustes en reglas de procesamiento para evitar información irrelevante.
  - Ajustes en las secciones del template para mayor claridad.
  - Modificaciones en como debe leer el template para evitar perder secciones obligatorias, y trate que no sea tan restrictivo
  - Eliminacion de tildes en los titulos
  
- **En `preparar-entrevista`:**
  - Mejora del trigger para detectar más casos implícitos.
  - Se agregó la necesidad de incluir al menos 2 hipótesis.
  - Se agrego la necesidad de incluir un minimo de preguntas
  - Ajustes en las secciones del template para mayor claridad.
  - Eliminacion de tildes en los titulos
  

---

## Conclusión
Los skills nos permiten estructurar información de manera eficiente y replicable, facilitandonos tareas comunes como documentar reuniones y preparar entrevistas que suele ser un proceso tedioso y hasta incluso a veces complicado. Las iteraciones me permitieron mejorar la precisión y usabilidad en distintos escenarios.