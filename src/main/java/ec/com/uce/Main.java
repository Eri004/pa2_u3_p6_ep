package ec.com.uce;

import ec.com.uce.application.service.MailService;
import ec.com.uce.application.service.ReporteService;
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
        MailService mailService;
        
        @Inject
        ReporteService reporteService;

        @Override
        public int run(String... args) throws Exception {
            
            Mail mail = new Mail();
            mail.setAsunto("Asunto de prueba");
            mail.setMensaje("Mensaje de Prueba");
            mailService.guardarMail(mail);
            
           Reporte reporte = new Reporte();
           reporte.setNombre("Nombre de Prueba");
           reporte.setDescripcion("Reporte de Prueba");
           reporteService.guardarReporte(reporte);

           System.out.println("Se ha guardado el mail:" + mailService.buscarMailPorId(mail.getId()));
            System.out.println("Se ha guardado el reporte:" + reporteService.buscarReportePorId(reporte.getId()));
            
            
            return 0;
        }

    }   


}
