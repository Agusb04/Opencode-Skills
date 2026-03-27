# Mapeo de Interesados - Sistema de Turnos y Prestamos en Biblioteca

## Sistema analizado

Sistema de gestión de turnos, reservas de salas y préstamos de libros para la biblioteca de una facultad. Actualmente operado mediante planillas compartidas y correo electrónico, con demanda variable según el calendario académico.

## Criterio de capas

- **Our System**: Personal que opera directamente el sistema y toma decisiones administrativas sobre su funcionamiento.
- **Containing System**: Usuarios finales que interactúan regularmente con el sistema para realizar reservas y préstamos.
- **Wider Environment**: Actores con influencia en políticas, calendarios y restricciones del sistema, pero sin operación directa.

## Resumen del modelo

Se identificaron 8 interesados distribuidos en tres capas concéntricas. La mayoría se concentra en las capas internas (Our System y Containing System), reflejando un problema operativo acotado. La capa externa incluye factores contextuales que influyen en la demanda.

## Registro de interesados

| ID | Nombre | Capa | Relacion con el sistema | Justificacion | Estado |
|---|---|---|---|---|---|
| E1 | Personal de mostrador | Our System | Operan turnos y reservas diariamente | "Hay tres personas en mostrador durante el dia" | Explícito |
| E2 | Coordinador/Coordinadora de biblioteca | Our System | Toma decisiones administrativas, reporta necesidades | "La coordinacion de biblioteca quiere menos tiempo administrativo" | Explícito |
| E3 | Estudiantes/Usuarios | Containing System | Solicitan reservas, préstamos y recordatorios | "Hay estudiantes que piden recordatorios automaticos" | Explícito |
| E4 | Sistema actual (planilla + correo) | Our System | Infraestructura técnica que sustenta operaciones | "gran parte del trabajo se hace con una planilla compartida y mensajes de correo" | Explícito |
| E5 | Dirección de facultad | Wider Environment | Define políticas y presupuesto del sistema | Implícita en contexto de "biblioteca de una facultad" | Inferido |
| E6 | Calendario académico/Semanas de parciales | Wider Environment | Determina picos de demanda y urgencia | "En semanas de parciales aumenta mucho la demanda" | Explícito |
| E7 | Personal de devoluciones | Our System | Registra devoluciones fuera de término | "Las devoluciones fuera de termino se registran a mano" | Inferido |
| E8 | Stakeholder solicitante (usuario final del dashboard) | Containing System | Requiere visibilidad sobre el estado del sistema | "El pedido de dashboard aparecio en la primera conversacion" | Explícito |

![Modelo Onion - Interesados Biblioteca](2026-03-27-interesados-turnos-biblioteca.png)

## Cobertura faltante

- **Personal de limpieza/mantenimiento de salas**: Se menciona que "A veces no queda claro si una sala ya fue liberada", lo que sugiere interacción con mantenimiento, pero no hay evidencia explícita de este rol.
- **Propósito del dashboard**: El usuario solicita dashboard pero "no esta claro para que lo necesitan". Esto requiere clarificación de quién necesita exactamente qué información.
- **Políticas de devolución**: No se especifica quién establece multas o políticas sobre devoluciones fuera de término.
- **Integraciones externas**: No hay mención de sistemas externos de facturación, biblioteca digital o bases de datos centralizadas.

## Proximas acciones

1. **Entrevistar al coordinador de biblioteca**: Validar qué tipo de información necesita para reducir tiempo administrativo y si el dashboard es prioridad real.
2. **Entrevistar estudiantes**: Entender qué recordatorios desean, con qué anticipación y en qué contexto.
3. **Clarificar el rol de limpieza/mantenimiento**: Confirmar si necesitan integración en el sistema o si es solo proceso manual.
4. **Documentar políticas de devolución**: Especificar quién define tiempos, multas y quién las cobra.
5. **Validar el MVP**: Priorizar entre turnos, reservas y préstamos según impacto operativo.

## Criterios de control

- [x] Ningún ID de interesado se repite en la tabla
- [x] Ningún actor aparece en más de una capa
- [x] Toda justificación es citada del insumo; dudosas registradas como "inferido"
- [x] Total de interesados: 8 (dentro del límite de 12)
- [x] Diagrama y Markdown coherentes
- [x] Imagen exportada referenciada
