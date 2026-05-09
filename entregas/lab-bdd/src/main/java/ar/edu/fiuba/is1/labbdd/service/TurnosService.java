package ar.edu.fiuba.is1.labbdd.service;

import ar.edu.fiuba.is1.labbdd.domain.AgendaDia;
import ar.edu.fiuba.is1.labbdd.repository.TurnosRepository;
import org.springframework.stereotype.Service;

@Service
public class TurnosService {
    private final TurnosRepository repository;
    public TurnosService(TurnosRepository repository) {
        this.repository = repository;
    }
    public AgendaDia obtenerAgenda(String dia) {
        return repository.buscarAgenda(dia);
    }
}
