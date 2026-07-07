package ec.com.uce.application.service;

import ec.com.uce.domain.model.Reporte;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;



@ApplicationScoped
public class ReporteServiceTarea implements Runnable {
    
    @Inject
    private ReporteService reporteService;
    
    private Reporte reporte;

        

    @Override
    public void run() {
        this.reporteService.guardarReporte(this.reporte);
    }



    public void setReporteService(ReporteService reporteService) {
        this.reporteService = reporteService;
    }



    public void setReporte(Reporte reporte) {
        this.reporte = reporte;
    }


}
