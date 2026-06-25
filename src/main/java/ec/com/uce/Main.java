package ec.com.uce;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

import java.time.LocalDate;

import ec.com.uce.application.service.FacturaService;
import ec.com.uce.domain.model.Factura;

@QuarkusMain
public class Main {

    public static void main(String... args) {
        Quarkus.run(App.class,args);
    }

     public static class App implements QuarkusApplication {
      
        @Inject
        FacturaService facturaService;

        @Override
        public int run(String... args) throws Exception {
            System.out.println("Hello from Quarkus!");
           
            Factura factura = new Factura();
            LocalDate fecha = LocalDate.now();

            factura.setFecha(fecha);
            factura.setNumero("001-001-0000002");
            factura.setRuc("0400123124");

            facturaService.guardarFactura(factura);

            Factura facturaEncontrada = facturaService.buscarFacturaPorId(factura.getId());
            System.out.println("Factura encontrada: " + facturaEncontrada);
            
            return 0;
        }

    }   


}
