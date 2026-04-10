# Actividad 03 - Evidencia

## Entorno de prueba
- **Sistema operativo:** Linux mint 22.1
- **Entorno de trabajo:** Terminal: Kitty, Shell: zsh, editor de texto: Nano 
- **Versión de OpenCode:** 1.2.27

---
## Proveedores usados
- Litellm
- Claude sonnet 4.6
---
## Skill creado
- derivar-historias-y-features 
El skill ayuda a tomar evidencia de descubrimiento y requisitos, las convierte en historias de usuario con trazabilidad visible y produce archivos `.feature` 1:1 para las historias priorizadas.
## Sesión compartida
- https://opncd.ai/share/w4rUuusA
- https://opncd.ai/share/39QIYmwb
## Iteraciones realizadas
- Realize varias pruebas usando las sesiones de arriba, y por mi cuenta usando modelos gratuitos que incluia github copilot como Claude Sonnet 4.5

### Pruebas realizadas
- Probe el skill mapear-interesados-onion con los insumos brindados por la catedra usando los modelos de github copilot con distintos formatos para los archivos, primero fue .puml y exportar a .svg. Luego probe .drawio a .svg pero tuve que volver al formato .puml y exportar a .png para evitar problemas.

### Insumos utilizados
- requisitos-biblioteca.md
- caso-turnos-biblioteca.md
### Mejoras realizadas
Tuve que ser mucho mas especifico en lo que queria para evitar que no me generara los archivos .feature, tuve que crear templates a seguir para evitar que genere cualquier cosa y ademas de especificarle el formato a seguir en cada archivo, tuve que crear dos pasos nuevos para que vaya checkeando que lo que este haciendo tenga trazabilidad con los insumos brindados. 