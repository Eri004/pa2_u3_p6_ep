package ec.com.uce.application.service;
import ec.com.uce.domain.model.Reporte;
import ec.com.uce.tarea.application.service.Auditar;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import java.lang.Thread;
import java.util.List;

@Transactional
@ApplicationScoped
public class ReporteService {
    
    @MedirTiempo
    public void guardarReporte(Reporte reporte) {
        String nombreHilo = Thread.currentThread().getName();
            System.out.println("Hilo de reporte Service: " + nombreHilo);
            System.out.println("ID: " + Thread.currentThread().threadId());
            // try {
            //     Thread.sleep(5000); // Simula un retraso de 1 segundo
            // } catch (InterruptedException e) {
            //     Thread.currentThread().interrupt();
            // }

            reporte.persist();
    }   
    public Reporte buscarReportePorId(Integer id) {
        return Reporte.findById(id);
    }

    @Auditar
    public void guardarListaReportes (List<Reporte> reportes) {
        for (Reporte reporte : reportes) {
            guardarReporte(reporte);
        }
    }

      @Auditar
    public void guardarListaReportesParalelo(List<Reporte> reportes) {
        reportes.parallelStream().forEach( rep -> {
            //Aquí se programa toda la logica aplicable a cada item de la lista
            this.guardarReporte(rep);
            });
    }
    



}
