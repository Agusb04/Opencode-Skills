
# Actividad 04 - Evidencia

## Entorno de prueba
- **Sistema operativo:** Linux Mint 22.1
- **Entorno de trabajo:** Terminal Kitty, Shell zsh, editor de texto Nano.
- **Versión de OpenCode:** 1.2.27

## Proveedores usados
- **LiteLLM (free-pool):** Utilizado para la validación final y generación de la sesión compartida oficial.
- **GitHub Copilot / Gemini:** Utilizados como proveedores externos durante la fase de iteración y refinamiento del skill para ahorrar cuota del pool gratuito.

## Skill creado
- **Nombre:** `modelar-dominio-conceptual`
- **Ubicación:** `.opencode/skills/modelar-dominio-conceptual/SKILL.md`
- **Propósito:** Este skill automatiza la transición desde la evidencia primaria y el backlog hacia un modelo de análisis. Se encarga de identificar clases conceptuales, atributos simples y asociaciones, garantizando que el resultado sea puramente de negocio y no técnico.

## Sesión compartida
- [Sesión de prueba (Exportación SVG)](https://opncd.ai/share/fqV07JWf) - Pruebas iniciales de formato visual.
- [Sesión de prueba(Exportación PNG)](https://opncd.ai/share/HgFd6wrW) - Iteraciones finales con el skill actualizado.
- [Sesión oficial](https://opncd.ai/share/KZAeYRzw) - Iteracion final con el skill actualizado

## Iteraciones realizadas

### Descripción de las pruebas
Se realizaron múltiples corridas del skill utilizando el recorte del backlog de la Actividad 3. Se puso especial énfasis en que el modelo no "alucinara" y que pueda generar los archivos correctamente

### Historias priorizadas tomadas como base
Se seleccionaron las historias **HU-1**, **HU-2** y **HU-3** (Consultar turnos, Solicitar turno y Cancelar turno). 

### Mejoras realizadas en el skill
Para lograr un resultado de calidad, se implementaron las siguientes mejoras en el `SKILL.md`:

1.  **Refinamiento de Abstracción:** Se incluyeron instrucciones negativas explícitas para prohibir el uso de términos técnicos (IDs, PK/FK, tipos de datos como `String` o `Long`) y elementos de UI (botones, pantallas).
2.  **Checklist de Control:** Se incorporó una sección de validación que el LLM debe "repasar" antes de entregar los archivos, asegurando que no existan métodos o visibilidades de atributos.
3.  **Trazabilidad Obligatoria:** Se ajustó el formato de salida para que la tabla de trazabilidad exija una referencia directa a la evidencia (ej: `RF-05` o "minuto 2 de la entrevista"), evitando menciones genéricas.
4.  **Automatización de Salida:** Se refinaron los comandos para que el modelo utilice las herramientas del sistema y genere físicamente los archivos `.md`, `.puml`
5.  **Formateo PlantUML:** Se agregaron directivas estéticas como `hide circle` y `hide methods` para que el diagrama resultante sea puramente conceptual y cumpla con el estándar de Larman.
6. **Exportacion del plantUML**: Se decidio que la exportacion sea manual ya que el modelo tenia problemas para generar la imagen en cualquiera de los dos formatos.
7. **Agregue secciones faltantes**: Corregi los templates en el skill agregando secciones faltantes para corregir la entrega


