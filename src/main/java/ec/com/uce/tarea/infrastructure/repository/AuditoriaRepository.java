package ec.com.uce.tarea.infrastructure.repository;

import ec.com.uce.tarea.domain.model.Auditoria;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class AuditoriaRepository implements PanacheRepository<Auditoria> {
}
