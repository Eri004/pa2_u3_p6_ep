package ec.com.uce.infrastructure.repository;

import ec.com.uce.domain.model.Mascota;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class MascotaRepositoryImpl implements PanacheRepository<Mascota> {

    public Mascota buscarPorNombre(String nombre) {
        return find("nombre", nombre).firstResult();
    }
}
