package ar.edu.fiuba.is1.labbdd.controller;

import ar.edu.fiuba.is1.labbdd.domain.AgendaDia;
import ar.edu.fiuba.is1.labbdd.service.TurnosService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class TurnosController {
    private final TurnosService turnosService;
    public TurnosController(TurnosService turnosService) {
        this.turnosService = turnosService;
    }
    @GetMapping("/turnos/{dia}")
    public List<String> obtenerFranjas(@PathVariable String dia) {
        AgendaDia agenda = turnosService.obtenerAgenda(dia);
        if (agenda == null) return List.of("No hay turnos disponibles para ese día");
        List<String> franjas = agenda.franjasHabilitadas();
        return franjas.isEmpty() ? List.of("No hay turnos disponibles para ese día") : franjas;
    }
}
