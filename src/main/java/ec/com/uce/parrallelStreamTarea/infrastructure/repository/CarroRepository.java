package ec.com.uce.parrallelStreamTarea.infrastructure.repository;

import ec.com.uce.parrallelStreamTarea.domain.model.Carro;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class CarroRepository implements PanacheRepositoryBase<Carro, Integer> {
}
