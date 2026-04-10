# language: es
Característica: Cancelar turno
  Como usuario
  Quiero cancelar un turno previamente reservado
  Para liberar la franja y que otro usuario pueda reservarla

  Escenario: Cancelar un turno existente
    Dado que tengo un turno confirmado el viernes a las 14:00
    Cuando cancelo el turno
    Entonces el turno queda liberado y disponible para nueva reserva