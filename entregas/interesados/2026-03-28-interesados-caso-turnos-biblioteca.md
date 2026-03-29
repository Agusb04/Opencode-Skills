## Sistema analizado

Biblioteca de la facultad (gestión de préstamos y reservas de salas).

## Criterio de capas

- **Our System**: actores que operan dentro del sistema.
- **Containing System**: actores que interactúan regularmente desde afuera.
- **Wider Environment**: actores con influencia indirecta o normativa.

## Resumen del modelo

Se identifican cinco interesados distribuidos en tres capas según su relación con el sistema de turnos y reservas.

## Registro de interesados

| ID | Nombre | Capa | Relación | Justificación | Estado |
|----|--------|------|----------|---------------|--------|
| 1 | Bibliotecario/a (3 personas en mostrador) | Our System | Operan día a día en la gestión de turnos y préstamos | Evidente en el insumo | explícito |
| 2 | Coordinación de biblioteca | Containing System | Supervisa y desea reducir tiempo administrativo | Mencionado como quien quiere menos tiempo administrativo | explícito |
| 3 | Estudiantes | Containing System | Usuarios finales que solicitan turnos, reservas y recordatorios | Referidos en varias observaciones del insumo | explícito |
| 4 | Sistema de planilla compartida | Wider Environment | Herramienta actual usada para registrar datos | Indicado como medio actual de trabajo | explícito |
| 5 | Sistema de correo electrónico | Wider Environment | Canal usado para notificaciones y recordatorios | Mencionado que se usan correos y se piden recordatorios automáticos | explícito |

![Diagrama Onion Model](2026-03-28-interesados-caso-turnos-biblioteca.png)

## Cobertura faltante

- No se identificaron proveedores externos ni autoridades regulatorias en el insumo.

## Próximas acciones

- Validar con la coordinación la inclusión de otros sistemas (ej. gestión de usuarios).
- Confirmar si existen normas institucionales que afecten al proceso.