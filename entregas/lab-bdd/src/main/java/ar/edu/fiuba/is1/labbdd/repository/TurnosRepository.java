package ar.edu.fiuba.is1.labbdd.repository;

import ar.edu.fiuba.is1.labbdd.domain.AgendaDia;
import ar.edu.fiuba.is1.labbdd.domain.FranjaHorario;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;

@Repository
public class TurnosRepository {
    private final Map<String, AgendaDia> agendas = new HashMap<>();
    public TurnosRepository() {
        // datos de ejemplo
        AgendaDia martes = new AgendaDia("martes");
        martes.agregarFranja(new FranjaHorario("09:00","10:00"));
        martes.agregarFranja(new FranjaHorario("10:00","11:00"));
        agendas.put("martes", martes);
        AgendaDia jueves = new AgendaDia("jueves");
        // sin franjas para jueves
        agendas.put("jueves", jueves);
    }
    public AgendaDia buscarAgenda(String dia) {
        return agendas.get(dia);
    }
}
