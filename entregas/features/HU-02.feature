# language: es
Característica: Solicitar turno
  Como usuario
  Quiero solicitar un turno en una franja disponible
  Para obtener un turno confirmado

  Escenario: Solicitar un turno disponible
    Dado que existe una franja disponible el miércoles a las 10:00
    Cuando solicito un turno para esa franja
    Entonces el turno queda confirmado y se registra al usuario