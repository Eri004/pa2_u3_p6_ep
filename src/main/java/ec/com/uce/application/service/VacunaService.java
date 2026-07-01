package ec.com.uce.application.service;

import ec.com.uce.domain.model.Vacuna;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class VacunaService {

    @MedirTiempo
    public void guardarVacuna(Vacuna vacuna) {
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("Hilo de Vacuna Service: " + nombreHilo);
        System.out.println("ID: " + Thread.currentThread().threadId());

        vacuna.persist();
    }

    public Vacuna buscarVacunaPorId(Integer id) {
        return Vacuna.findById(id);
    }
}
