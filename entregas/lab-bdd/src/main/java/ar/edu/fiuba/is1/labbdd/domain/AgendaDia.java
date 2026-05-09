package ar.edu.fiuba.is1.labbdd.domain;

import java.util.ArrayList;
import java.util.List;

public class AgendaDia {
    private final String dia;
    private final List<FranjaHorario> franjas = new ArrayList<>();
    public AgendaDia(String dia) {
        this.dia = dia;
    }
    public void agregarFranja(FranjaHorario franja) {
        franjas.add(franja);
    }
    public List<String> franjasHabilitadas() {
        List<String> res = new ArrayList<>();
        for (FranjaHorario f : franjas) {
            res.add(f.getDescripcion());
        }
        return res;
    }
    public String getDia() { return dia; }
}
