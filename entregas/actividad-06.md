# Actividad 06 - Evidencia de implementacion BDD

## Entorno de prueba

- Sistema operativo: Linux
- Version de OpenCode: 1.14.42
- Proveedor y modelo usados para iterar: OpenCode con litellm/free-pool

## Skill creado

- Ubicacion: `.opencode/skills/implementar-feature-bdd/SKILL.md`
- El skill guia al modelo para transformar una feature priorizada en codigo ejecutable sobre el scaffold de `entregas/lab-bdd/`, siguiendo la arquitectura de la Actividad 5 y dejando `./gradlew check` en verde.

## Scaffold base recibido

- El scaffold ya traia configurado Gradle, Spring Boot, Cucumber y JUnit.
- Incluia una demo minima con una feature de health check y sus step definitions.
- Esto permitio concentrarse en implementar la feature real sin tocar el setup tecnico ni recrear dependencias desde cero.

## Feature elegida

- **HU-01**: Consultar turnos disponibles.
- Se eligio por ser la historia mas representativa del dominio y la mas adecuada para una implementacion minima de punta a punta.
- La feature fue implementada en `entregas/lab-bdd/src/test/resources/features/HU-01.feature` con dos escenarios en espanol:
  - **Ver turnos habilitados para un dia**: dado que existen turnos para el martes, al consultar la agenda se ven las franjas habilitadas.
  - **No hay turnos disponibles**: dado que no quedan turnos para el jueves, al consultar la agenda se muestra el mensaje correspondiente.
- Ambos escenarios fueron ejercitados via Cucumber con steps que inyectan el controller directamente en memoria, y la logica interna fue ejercitada por `TurnosServiceTest` con JUnit sin contexto Spring.

## Arquitectura de partida

- Capas: `controller`, `service`, `domain`, `repository`.
- El scaffold materializa la arquitectura de la Actividad 5 sin cambios de nombres.
- Detalle completo en `entregas/lab-bdd/docs/mapa-arquitectura.md`.

## Ejecucion de pruebas

- Comando: `./gradlew check` desde `entregas/lab-bdd/`.
- Resultado final: BUILD SUCCESSFUL, 6 tests completados, 0 fallos.
- Test unitario (`TurnosServiceTest`): valida que el service devuelve franjas habilitadas para un dia con turnos y lista vacia para un dia sin turnos, sin contexto Spring ni Cucumber.
- Tests BDD (`TurnosSteps`): validan el flujo completo a traves del controller inyectado directamente, sin levantar servidor HTTP externo.

## Iteraciones realizadas

### Sesion 1 — [Ver sesion compartida](https://opncd.ai/share/7Zh3yQqZ)

El modelo entendia el plan pero no escribia los archivos en disco. Generaba el codigo en el chat en lugar de usar la herramienta `write`. Se ajusto el skill y los prompts para indicar explicitamente que debia usar `write` para crear o modificar cada archivo y no mostrar codigo en el chat.

### Sesion 2 — [Ver sesion compartida](https://opncd.ai/share/imogTldG)

Con el skill corregido el modelo empezo a escribir los archivos. Se requirieron varias correcciones:

- `TurnosSteps.java` tenia metodos sueltos fuera de la clase, faltaba la declaracion `public class TurnosSteps { }`.
- Los steps usaban `RestTemplate` para llamar a un servidor externo que no estaba levantado. Se reemplazo por inyeccion directa del controller con `@Autowired`.
- El escenario "No hay turnos disponibles" fallaba porque el service no devolvía el mensaje esperado para dias sin agenda. Se corrigio la logica del repository y el service.
- Los paths en `mapa-arquitectura.md` eran relativos. Se corrigieron para arrancar con `entregas/lab-bdd/`.
- Faltaba mencionar un insumo narrativo primario de `actividades/insumos/` en el mapa. Se agrego `caso-turnos-biblioteca.md`.

## Sesion compartida

- Sesion 1 (sin escritura de archivos): https://opncd.ai/share/7Zh3yQqZ
- Sesion 2 (implementacion completa con correcciones): https://opncd.ai/share/imogTldG