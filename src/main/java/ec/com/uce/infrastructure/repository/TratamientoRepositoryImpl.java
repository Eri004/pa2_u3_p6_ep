package ec.com.uce.infrastructure.repository;

import ec.com.uce.domain.model.Tratamiento;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class TratamientoRepositoryImpl implements PanacheRepository<Tratamiento> {

}
