package ec.com.uce.application.service;

import ec.com.uce.domain.model.Reporte;
import jakarta.inject.Inject;

public class ReporteServiceTarea implements Runnable {
    
    
    private ReporteService reporteService;
    
    private Reporte reporte;

    public ReporteServiceTarea(Reporte reporte, ReporteService reporteService) {
        this.reporte = reporte;
        this.reporteService = reporteService;
    }

    @Override
    public void run() {
        this.reporteService.guardarReporte(this.reporte);
    }


}
