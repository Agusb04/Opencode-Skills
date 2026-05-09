---
name: implementar-feature-bdd
description: Transforma una feature priorizada y la arquitectura definida en la Actividad 5 en una implementacion minima ejecutable sobre el scaffold Gradle + Spring Boot + Cucumber + JUnit ya provisto en entregas/lab-bdd/. Usar cuando se necesite reemplazar la demo base del scaffold por una HU real, escribiendo codigo en entregas/lab-bdd/src/main/java/, entregas/lab-bdd/src/test/java/ y entregas/lab-bdd/src/test/resources/features/. No usar para analisis, documentacion ni planificacion: la salida es siempre codigo ejecutable que pasa ./gradlew check.
---

# implementar-feature-bdd

## Inputs

Leer antes de escribir cualquier archivo:

- `entregas/backlog/historias-usuario.md`
- `entregas/features/HU-<N>.feature` (la feature elegida, una sola)
- `entregas/modelo-dominio/modelo-dominio-conceptual.md`
- `entregas/modelo-dominio/modelo-dominio-conceptual.puml`
- `entregas/arquitectura/arquitectura-backend.md`
- `entregas/arquitectura/adr-001-recorte-backend.md`
- `entregas/arquitectura/c4-componentes.md`
- `actividades/insumos/requisitos-biblioteca.md`
- Al menos un insumo narrativo primario de `actividades/insumos/` (por ejemplo `caso-turnos-biblioteca.md`, `entrevista-biblioteca-desgrabada.md` o `notas-observacion-biblioteca.md`)

## Salida esperada

Archivos escritos o modificados dentro de `entregas/lab-bdd/` (todos los paths arrancan desde la raiz del repo):

- `entregas/lab-bdd/src/test/resources/features/HU-<N>.feature` — feature con `# language: es`, un escenario happy path minimo
- `entregas/lab-bdd/src/test/java/` — step definitions en espanol, un test unitario aislado (no Cucumber) que ejercite una regla de `service` o `domain`
- `entregas/lab-bdd/src/main/java/` — clases de produccion con responsabilidades separables, sin base de datos real ni autenticacion
- `entregas/lab-bdd/docs/mapa-arquitectura.md` — trazabilidad completa

`./gradlew check` ejecutado desde `entregas/lab-bdd/` debe terminar en verde.

## Instrucciones

Seguir estos pasos en orden. No avanzar al siguiente sin terminar el anterior.

**Paso 1 — Leer el template**
Leer `entregas/lab-bdd/docs/mapa-arquitectura.md`. Ese archivo tiene un ejemplo dummy con estructura de capas, tabla de mapeo, lista de archivos y secuencia de implementacion. Usarlo como guia de formato. No copiarlo: reemplazar cada seccion con los datos reales de la feature elegida.

**Paso 2 — Planificar**
Elegir una sola feature y una sola slice. No mezclar historias. Identificar que clases, paquetes y archivos se van a crear siguiendo el mapeo del template (Controller, Service, Domain, Repository). Si la arquitectura de la Actividad 5 usa nombres distintos, escribir la equivalencia antes de codificar.

**Paso 3 — Escribir el codigo**
Usar `write` para crear o modificar cada archivo. Si ya existe, sobreescribirlo con `write` igualmente. No mostrar el codigo en el chat: escribirlo directamente en disco. Todos los paths arrancan desde la raiz del repo. Orden sugerido:
- `entregas/lab-bdd/src/test/resources/features/HU-<N>.feature`
- clases de produccion en `entregas/lab-bdd/src/main/java/`
- step definitions en `entregas/lab-bdd/src/test/java/`
- test unitario en `entregas/lab-bdd/src/test/java/`

Restricciones de los steps: no usar RestTemplate ni llamadas a servidor externo. Inyectar el Service directamente con @Autowired. Los tests corren en memoria sin levantar ningun servidor HTTP.

**Paso 4 — Actualizar el mapa**
Sobreescribir `entregas/lab-bdd/docs/mapa-arquitectura.md` con los datos reales. Los paths en la seccion de archivos creados deben arrancar desde la raiz del repo con el prefijo `entregas/lab-bdd/`. Mencionar al menos un insumo narrativo primario de `actividades/insumos/`.

**Paso 5 — Verificar**
Correr `./gradlew check` desde `entregas/lab-bdd/`. Si falla, corregir solo el archivo que falla con `write` y volver a correr. No tocar `build.gradle`, `settings.gradle` ni el wrapper.

El scaffold usa Spring Boot con Gradle, Cucumber y JUnit. Persistencia en memoria. Sin SQL, sin auth, sin frontend.

## Contrato minimo

- Feature: `# language: es`, minimo un escenario happy path, steps en espanol.
- Codigo de produccion: al menos una clase en `service` o `domain` con logica verificable.
- Test unitario: JUnit, sin contexto Spring, sin Cucumber. Cubre una regla de negocio.
- Steps: inyectan el Service directamente, sin RestTemplate ni servidor externo.
- `mapa-arquitectura.md`: paths completos desde la raiz del repo, menciona al menos un insumo narrativo primario.
- `./gradlew check`: verde.

## Criterios de control

- Se implemento solo la feature elegida? Si hay codigo de otra HU, eliminar.
- La arquitectura coincide con la Actividad 5 o esta documentada la diferencia?
- El test unitario falla si se rompe la regla de negocio que cubre?
- Los paths en `mapa-arquitectura.md` arrancan con `entregas/lab-bdd/`?
- Se menciona al menos un insumo narrativo de `actividades/insumos/`?
- `./gradlew check` pasa sin warnings de compilacion?

## Ejemplo minimo de salida

`entregas/lab-bdd/docs/mapa-arquitectura.md` ya existe con un template dummy basado en HU-01 (health check). Es de referencia: muestra el formato de cada seccion, nombres de paquete de ejemplo y tabla de mapeo. Debe reemplazarse con los datos reales de la feature elegida antes de escribir codigo.

El archivo debe incluir exactamente estas secciones sin tildes en los titulos:

- Feature elegida
- Arquitectura de partida
- Mapeo a codigo
- Archivos creados
- Secuencia de implementacion
- Steps y tests
- Riesgos y dudas

Cada seccion: 3-8 lineas. Sin pseudocodigo en este archivo; el codigo real va en `entregas/lab-bdd/src/`.