
```gherkin
# language: es
Característica: Consultar turnos disponibles
  Como estudiante
  Quiero ver las franjas horarias disponibles
  Para elegir un turno válido
 
  Escenario: Ver turnos habilitados para un día
    Dado que existen turnos disponibles para el martes
    Cuando consulto la agenda de turnos del martes
    Entonces veo solo las franjas habilitadas
 
  Escenario: No hay turnos disponibles
    Dado que no quedan turnos disponibles para el jueves
    Cuando consulto la agenda del jueves
    Entonces veo el mensaje "No hay turnos disponibles para ese día"
```