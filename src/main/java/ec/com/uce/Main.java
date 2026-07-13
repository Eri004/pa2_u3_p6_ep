package ec.com.uce;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import ec.com.uce.application.service.FacturaServiceCompletaFuture;
import ec.com.uce.application.service.ReporteService;
import ec.com.uce.domain.model.Factura;
import ec.com.uce.domain.model.Reporte;
import ec.com.uce.parrallelStreamTarea.application.service.CarroService;
import ec.com.uce.parrallelStreamTarea.domain.model.Carro;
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
        private CarroService carroService;

        @Override
        @Transactional
        public int run(String... args) throws Exception {

             List<Carro> carros = new ArrayList<>();
             for (int i = 1; i <= 500000; i++) {
                Carro carro = new Carro();
                carro.setMarca("Marca " + i);
                carro.setModelo("Modelo " + i);
                carro.setAnio(2000 + (i % 20));
                carro.setColor("Color " + i);
                carros.add(carro);
             }

             // 
             //this.carroService.guardarListaCarros(carros);

             this.carroService.guardarListaCarrosParalelo(carros);

           

            return 0;
        }
    }
}
