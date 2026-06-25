package ec.com.uce.application.service;
import ec.com.uce.domain.model.Reporte;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class ReporteService {

    public void guardarReporte(Reporte reporte) {
        reporte.persist();
    }   
    public Reporte buscarReportePorId(Integer id) {
        return Reporte.findById(id);
    }
    



}
