package ar.edu.fiuba.is1.labbdd.service;

import ar.edu.fiuba.is1.labbdd.domain.AgendaDia;
import ar.edu.fiuba.is1.labbdd.domain.FranjaHorario;
import ar.edu.fiuba.is1.labbdd.repository.TurnosRepository;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TurnosServiceTest {
    @Test
    void obtenerAgenda_conDiaConTurnos_devuelveFranjas() {
        TurnosRepository repo = new TurnosRepository();
        TurnosService service = new TurnosService(repo);
        AgendaDia agenda = service.obtenerAgenda("martes");
        assertNotNull(agenda);
        assertEquals(2, agenda.franjasHabilitadas().size());
    }
    @Test
    void obtenerAgenda_conDiaSinTurnos_devuelveAgendaVacia() {
        TurnosRepository repo = new TurnosRepository();
        TurnosService service = new TurnosService(repo);
        AgendaDia agenda = service.obtenerAgenda("jueves");
        assertNotNull(agenda);
        assertTrue(agenda.franjasHabilitadas().isEmpty());
    }
}
