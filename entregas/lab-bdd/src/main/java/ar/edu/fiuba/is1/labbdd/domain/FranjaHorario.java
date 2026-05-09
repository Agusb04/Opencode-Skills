package ar.edu.fiuba.is1.labbdd.domain;

public class FranjaHorario {
    private final String horaInicio;
    private final String horaFin;
    public FranjaHorario(String horaInicio, String horaFin) {
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
    }
    public String getDescripcion() {
        return horaInicio + " - " + horaFin;
    }
}
