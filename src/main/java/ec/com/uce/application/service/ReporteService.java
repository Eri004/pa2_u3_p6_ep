package ec.com.uce.application.service;
import ec.com.uce.domain.model.Reporte;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class ReporteService {

    @MedirTiempo
    public void guardarReporte(Reporte reporte) {
        String nombreHilo = Thread.currentThread().getName();
            System.out.println("Hilo de reporte Service: " + nombreHilo);
            System.out.println("ID: " + Thread.currentThread().threadId());
        reporte.persist();
    }   
    public Reporte buscarReportePorId(Integer id) {
        return Reporte.findById(id);
    }
    



}
