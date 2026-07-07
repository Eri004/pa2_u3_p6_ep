package ec.com.uce.application.service;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import ec.com.uce.domain.model.Factura;
import ec.com.uce.domain.model.Mail;
import ec.com.uce.domain.model.Reporte;
import ec.com.uce.infrastructure.repository.FacturaRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class FacturaServiceParalelo {

    @Inject
    FacturaRepositoryImpl facturaRepository;

    @Inject
    ReporteService reporteService;

    @Inject
    MailService mailService;

    @Inject
    ReporteServiceTarea reporteServiceTarea;

    @Inject
    MailServiceTarea mailServiceTarea;
    
    @MedirTiempo
    public void guardarFactura(Factura factura) {

        String nombreHilo = Thread.currentThread().getName();
        System.out.println("Hilo de factura Service: " + nombreHilo);
        System.out.println("ID: " + Thread.currentThread().threadId());
        factura.persist();

        ExecutorService executorService = Executors.newFixedThreadPool(2);

        Reporte reporte = new Reporte();
        reporte.setNombre("Reporte de Factura");
        reporte.setDescripcion("Reporte generado para la factura con número: " + factura.getNumero());
        reporte.setEstado("Generado");
        reporte.setNombreArchivo("Duds");

        this.reporteServiceTarea.setReporte(reporte);

       // ReporteServiceTarea reporteServiceTarea = new ReporteServiceTarea(reporte, reporteService);
        Future<?> reporteFuture = executorService.submit(reporteServiceTarea);

        

        Mail mail = new Mail();
        mail.setAsunto("Factura Generada");
        mail.setMensaje("Se ha generado una nueva factura con número: " + factura.getNumero());
        mail.setDestinatario("miguel@test.com");
        mail.setEstado("Enviado");

        
        //MailServiceTarea mailServiceTarea = new MailServiceTarea(mail, mailService);
        this.mailServiceTarea.setMail(mail);
        // Submit hace 
        Future<?> mailFuture = executorService.submit(mailServiceTarea);

        // Cerrar el proceso de ejecucion, ya no voy a enviar mas tareas
      
        try {
            reporteFuture.get(); // Esperar a que la tarea de reporte termine
            mailFuture.get(); // Esperar a que la tarea de mail termine

            
        } catch (Exception e) {
            e.printStackTrace();
        }

          executorService.shutdown();

    }
}
