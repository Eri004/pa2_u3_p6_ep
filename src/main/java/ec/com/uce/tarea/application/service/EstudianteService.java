package ec.com.uce.tarea.application.service;

import java.util.List;

import ec.com.uce.tarea.domain.model.Estudiante;
import ec.com.uce.tarea.infrastructure.repository.EstudianteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class EstudianteService {

    @Inject
    EstudianteRepository estudianteRepository;

    @MedirTiempo(metodo = "crear")
    public void crear(Estudiante estudiante) {
        estudianteRepository.persist(estudiante);
    }

    @MedirTiempo(metodo = "leer")
    public Estudiante leer(Integer id) {
        return estudianteRepository.findById(id);
    }

    @MedirTiempo(metodo = "actualizar")
    public Estudiante actualizar(Integer id, Estudiante datos) {
        Estudiante estudiante = estudianteRepository.findById(id);
        if (estudiante != null) {
            estudiante.setNombre(datos.getNombre());
            estudiante.setApellido(datos.getApellido());
            estudiante.setCedula(datos.getCedula());
            estudiante.setFechaNacimiento(datos.getFechaNacimiento());
            estudianteRepository.persist(estudiante);
        }
        return estudiante;
    }

    @MedirTiempo(metodo = "eliminar")
    public boolean eliminar(Integer id) {
        return estudianteRepository.deleteById(id);
    }

    @MedirTiempo(metodo = "listar")
    public List<Estudiante> listar() {
        return estudianteRepository.listAll();
    }
}
