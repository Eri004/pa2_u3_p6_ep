package ec.com.uce.application.service;

import java.util.concurrent.CompletableFuture;

import ec.com.uce.domain.model.Factura;
import ec.com.uce.domain.model.Mail;
import ec.com.uce.domain.model.Reporte;
import ec.com.uce.infrastructure.repository.FacturaRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class FacturaServiceCompletaFuture {

    @Inject
    FacturaRepositoryImpl facturaRepository;

    @Inject
    ReporteService reporteService;

    @Inject
    MailService mailService;

    @MedirTiempo
    public void guardarFactura(Factura factura) {


        String nombreHilo = Thread.currentThread().getName();
        System.out.println("Hilo de factura Service: " + nombreHilo);
        System.out.println("ID: " + Thread.currentThread().threadId());

        factura.persist();

        Reporte reporte = new Reporte();
        reporte.setNombre("Reporte de Factura");
        reporte.setDescripcion("Reporte generado para la factura con número: " + factura.getNumero());
        reporte.setEstado("Generado");
        reporte.setNombreArchivo("Duds");

        CompletableFuture<Void> completableReporte = CompletableFuture.runAsync(() -> {
            this.reporteService.guardarReporte(reporte);
        });
        

        Mail mail = new Mail();
        mail.setAsunto("Factura Generada");
        mail.setMensaje("Se ha generado una nueva factura con número: " + factura.getNumero());
        mail.setDestinatario("miguel@test.com");
        mail.setEstado("Enviado");

        CompletableFuture<Void> completableMail = CompletableFuture.runAsync(() -> {
            this.mailService.guardarMail(mail);
        });


        CompletableFuture.allOf(completableReporte, completableMail).join();
        

    }

    public Factura buscarFacturaPorId(Integer id) {
        return Factura.findById(id);

    }

}

