package ec.com.uce.infrastructure.repository;

import ec.com.uce.domain.model.Consulta;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ConsultaRepositoryImpl implements PanacheRepository<Consulta> {

}
