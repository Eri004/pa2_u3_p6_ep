package ec.com.uce.application.service;

import ec.com.uce.domain.model.Mascota;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class MascotaService {

    @MedirTiempo
    public void guardarMascota(Mascota mascota) {
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("Hilo de Mascota Service: " + nombreHilo);
        System.out.println("ID: " + Thread.currentThread().threadId());

        mascota.persist();
    }

    public Mascota buscarMascotaPorId(Integer id) {
        return Mascota.findById(id);
    }
}
