package ec.com.uce.infrastructure.repository;

import ec.com.uce.domain.model.Vacuna;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class VacunaRepositoryImpl implements PanacheRepository<Vacuna> {

}
