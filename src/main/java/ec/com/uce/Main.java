package ec.com.uce;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import ec.com.uce.application.service.FacturaServiceCompletaFuture;
import ec.com.uce.application.service.ReporteService;
import ec.com.uce.domain.model.Factura;
import ec.com.uce.domain.model.Reporte;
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
        private ReporteService reporteService;

        @Override
        @Transactional
        public int run(String... args) throws Exception {

            List<Reporte> L = new ArrayList<>();
            for (int i = 0; i < 10; i++) {
                Reporte reporte = new Reporte();
                reporte.setNombre("Reporte " + (i + 1));
                reporte.setDescripcion("Descripción del reporte " + (i + 1));
                reporte.setEstado("Activo");
                reporte.setNombreArchivo("reporte_" + (i + 1) + ".pdf");
                L.add(reporte);
            }

            this.reporteService.guardarListaReportes(L);

            return 0;
        }
    }
}
