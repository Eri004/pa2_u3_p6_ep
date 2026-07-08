package ec.com.uce.tarea.infrastructure.repository;

import ec.com.uce.tarea.domain.model.Estudiante;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class EstudianteRepository implements PanacheRepositoryBase<Estudiante, Integer> {
}
