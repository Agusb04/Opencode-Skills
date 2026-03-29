# Actividad 01 - Evidencia

## Entorno de prueba
- **Sistema operativo:** Linux mint 22.1
- **Entorno de trabajo:** Terminal: Kitty, Shell: zsh, editor de texto: Nano 
- **Versión de OpenCode:** 1.2.27

---

## Skills creados
Se crearon los siguientes skills:
- ### mapear-interesados-onion
A partir de insumos desordenados, incompletos o ambiguos se organiza usando onion model para determinar los stakeholders involucrados
- ### modelar-historia-dominio
ayuda a reconstruir un escenario de trabajo a partir de notas desordenadas y produce una historia de dominio clara, acotada y reutilizable.
---

## Proveedores usados
- Github copilot con Claude sonnet 4.5, claude haiku 4.5, claude opus 4.5

## Sesion compartida
### Modelos de Github Copilot
- https://opncd.ai/share/dfRku2NP
- https://opncd.ai/share/iCh9ilnR
- https://opncd.ai/share/inlZxFZX 
- https://opncd.ai/share/x0cBUsgH  
### Modelo LiteLLM
- https://opncd.ai/share/6Myn8dnq
- https://opncd.ai/share/t2cnbRD1
- https://opncd.ai/share/SF74LriF
---

## Iteraciones realizadas
- Use varios modelos pertenecientes a Github copilot para ir haciendo pruebas y refinando cosas: Claude sonnet 4.5, Claude haiku 4.5

### Pruebas realizadas
- Probe el skill mapear-interesados-onion con los insumos brindados por la catedra usando los modelos de github copilot con distintos formatos para los archivos, primero fue .puml y exportar a .svg. Luego probe .drawio a .svg pero tuve que volver al formato .puml y exportar a .png para evitar problemas.

### Insumos utilizados
- caso-turnos-biblioteca.md
- entrevista-biblioteca-desgrabada.md
- notas-observacion-biblioteca.md
### Mejoras realizadas

- Skill mapear-interesados-onion: Exportar en formato .puml a .png, modificacion de varias secciones de control para evitar problemas en el modelo o en la imagen, evite el uso de tildes en los titulos
tuve que reducir mucha especificacion ya que el modelo skipeaba muchos detalles, tuve que especificarle que use la fecha actual

- Skill modelar-historia-dominio: Le especifique de agregar los iconos para que pueda seguir bien el domain story telling, le especifique que el output tiene que ser pictografico, agregue casos para verificar en el criterio de control
tuve que reducir mucha especificacion ya que el modelo skipeaba muchos detalles, tuve que especificarle que use la fecha actual

  


