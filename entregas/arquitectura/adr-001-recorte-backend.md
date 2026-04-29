## Contexto
El sistema permite a usuarios y administradores gestionar la biblioteca: buscar libros, reservar turnos y administrar el inventario.

## Decision
Se adopta una arquitectura hexagonal con API REST y persistencia relacional para facilitar pruebas y evolución.

## Consecuencias
Facilita el desacople entre UI y lógica, permite cambiar la base de datos sin afectar la capa de dominio y simplifica testing.
