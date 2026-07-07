package ec.com.uce;

import java.time.LocalDate;

import ec.com.uce.application.service.FacturaService;
import ec.com.uce.application.service.FacturaServiceCompletaFuture;
import ec.com.uce.application.service.FacturaServiceParalelo;
import ec.com.uce.application.service.MailService;
import ec.com.uce.application.service.ReporteService;
import ec.com.uce.domain.model.Factura;
import ec.com.uce.domain.model.Mail;
import ec.com.uce.domain.model.Reporte;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main {

    public static void main(String... args) {
        Quarkus.run(App.class,args);
    }

     public static class App implements QuarkusApplication {
      
        @Inject
        FacturaServiceCompletaFuture facturaServiceCompletaFuture;

        @Override
        public int run(String... args) throws Exception {
            
            /* String nombreHilo = Thread.currentThread().getName();
            System.out.println("Nombre del hilo principal: " + nombreHilo);

            System.out.println("ID: " + Thread.currentThread().threadId()); */
            
            Factura factura = new Factura();
            factura.setNumero("2200002");
            factura.setRuc("0401732106001");
            factura.setFecha(LocalDate.of(2026, 6, 1));

            facturaServiceCompletaFuture.guardarFactura(factura);

            return 0;
        }

    }   


}
