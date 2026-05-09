package ar.edu.fiuba.is1.labbdd.bdd;

import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import static org.junit.jupiter.api.Assertions.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import java.util.List;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.MOCK)
public class TurnosSteps {
    @Autowired
    private ar.edu.fiuba.is1.labbdd.controller.TurnosController controller;
    private List<String> response;

    @Dado("que existen turnos disponibles para el martes")
    public void existenTurnosMartes() {}

    @Dado("que no quedan turnos disponibles para el jueves")
    public void noQuedanTurnosJueves() {}

    @Cuando("consulto la agenda de turnos del martes")
    public void consultoAgendaMartes() {
        response = controller.obtenerFranjas("martes");
    }

    @Cuando("consulto la agenda del jueves")
    public void consultoAgendaJueves() {
        response = controller.obtenerFranjas("jueves");
    }

    @Entonces("veo solo las franjas habilitadas")
    public void verificoFranjas() {
        assertTrue(response.contains("09:00 - 10:00"));
        assertTrue(response.contains("10:00 - 11:00"));
    }

    @Entonces("veo el mensaje \"No hay turnos disponibles para ese día\"")
    public void mensajeNoHayTurnos() {
        assertEquals(1, response.size());
        assertEquals("No hay turnos disponibles para ese día", response.get(0));
    }
}
