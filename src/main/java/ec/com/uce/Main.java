package ec.com.uce;

import java.time.LocalDate;

import ec.com.uce.application.service.FacturaServiceCompletaFuture;
import ec.com.uce.domain.model.Factura;
import ec.com.uce.tarea.application.service.EstudianteService;
import ec.com.uce.tarea.domain.model.Auditoria;
import ec.com.uce.tarea.domain.model.Estudiante;
import ec.com.uce.tarea.infrastructure.repository.AuditoriaRepository;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@QuarkusMain
public class Main {

    public static void main(String... args) {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {


        @Inject
        EstudianteService estudianteService;

        @Inject
        AuditoriaRepository auditoriaRepository;

        @Override
        @Transactional
        public int run(String... args) throws Exception {



            System.out.println("=== Inicio de pruebas CRUD Estudiante ===");

            Estudiante estudiante = new Estudiante();
            estudiante.setNombre("Juan");
            estudiante.setApellido("Perez");
            estudiante.setCedula("0401732106");
            estudiante.setFechaNacimiento(LocalDate.of(2000, 1, 15));
            estudianteService.crear(estudiante);
            System.out.println("Estudiante creado: " + estudiante);

            Estudiante encontrado = estudianteService.leer(estudiante.getId());
            System.out.println("Estudiante leido: " + encontrado);

            Estudiante datosActualizar = new Estudiante();
            datosActualizar.setNombre("Juan Carlos");
            datosActualizar.setApellido("Perez");
            datosActualizar.setCedula("0401732106");
            datosActualizar.setFechaNacimiento(LocalDate.of(2000, 1, 15));
            Estudiante actualizado = estudianteService.actualizar(estudiante.getId(), datosActualizar);
            System.out.println("Estudiante actualizado: " + actualizado);

            Estudiante estudiante2 = new Estudiante();
            estudiante2.setNombre("Maria");
            estudiante2.setApellido("Lopez");
            estudiante2.setCedula("0401732107");
            estudiante2.setFechaNacimiento(LocalDate.of(2001, 5, 20));
            estudianteService.crear(estudiante2);

            System.out.println("Listado de estudiantes:");
            estudianteService.listar().forEach(System.out::println);

            boolean eliminado = estudianteService.eliminar(estudiante2.getId());
            System.out.println("Estudiante eliminado: " + eliminado);

            System.out.println("=== Registros de auditoria ===");
            for (Auditoria auditoria : auditoriaRepository.listAll()) {
                System.out.println("Metodo: " + auditoria.getNombreMetodo()
                        + " | Args: " + auditoria.getArgumentos()
                        + " | Tiempo: " + auditoria.getTiempoEjecucionMs() + " ms"
                        + " | Fecha: " + auditoria.getFechaHoraEjecucion());
            }


            System.out.println("=== Fin de pruebas CRUD Estudiante ===");

            return 0;
        }
    }
}
