package ec.com.uce.application.service;

import ec.com.uce.domain.model.Tratamiento;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class TratamientoService {

    @MedirTiempo
    public void guardarTratamiento(Tratamiento tratamiento) {
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("Hilo de Tratamiento Service: " + nombreHilo);
        System.out.println("ID: " + Thread.currentThread().threadId());

        tratamiento.persist();
    }

    public Tratamiento buscarTratamientoPorId(Integer id) {
        return Tratamiento.findById(id);
    }
}
