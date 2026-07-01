package ec.com.uce;

import java.time.LocalDate;

import ec.com.uce.application.service.ConsultaService;
import ec.com.uce.application.service.MascotaService;
import ec.com.uce.application.service.TratamientoService;
import ec.com.uce.application.service.VacunaService;
import ec.com.uce.domain.model.Consulta;
import ec.com.uce.domain.model.Mascota;
import ec.com.uce.domain.model.Tratamiento;
import ec.com.uce.domain.model.Vacuna;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main {

    public static void main(String... args) {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        MascotaService mascotaService;

        @Inject
        ConsultaService consultaService;

        @Inject
        VacunaService vacunaService;

        @Inject
        TratamientoService tratamientoService;

        @Override
        public int run(String... args) throws Exception {

            String nombreHilo = Thread.currentThread().getName();
            System.out.println("Nombre del hilo principal: " + nombreHilo);
            System.out.println("ID: " + Thread.currentThread().threadId());

            long inicio = System.currentTimeMillis();

            Mascota mascota = new Mascota();
            mascota.setNombre("Firulais");
            mascota.setEspecie("Canino");
            mascota.setRaza("Labrador");
            mascota.setFechaNacimiento(LocalDate.of(2023, 3, 15));
            mascota.setPropietario("Juan Perez");
            mascotaService.guardarMascota(mascota);

            Consulta consulta = new Consulta();
            consulta.setFecha(LocalDate.of(2026, 6, 25));
            consulta.setMotivo("Control general");
            consulta.setDiagnostico("Saludable");
            consulta.setEstado("Atendida");
            consultaService.guardarConsulta(consulta);

            Vacuna vacuna = new Vacuna();
            vacuna.setNombre("Rabia");
            vacuna.setFechaAplicacion(LocalDate.of(2026, 6, 25));
            vacuna.setLote("L-2026-001");
            vacuna.setEstado("Aplicada");
            vacunaService.guardarVacuna(vacuna);

            Tratamiento tratamiento = new Tratamiento();
            tratamiento.setDescripcion("Desparasitante trimestral");
            tratamiento.setDuracionDias(1);
            tratamiento.setNombreMedicamento("Ivermectina");
            tratamiento.setEstado("Activo");
            tratamientoService.guardarTratamiento(tratamiento);

            long fin = System.currentTimeMillis();
            System.out.println("Tiempo de ejecucion total del metodo principal run(): "
                    + (fin - inicio) + " ms");

            return 0;
        }
    }
}
