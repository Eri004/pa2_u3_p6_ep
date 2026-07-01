package ec.com.uce.application.service;

import ec.com.uce.domain.model.Consulta;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class ConsultaService {

    @MedirTiempo
    public void guardarConsulta(Consulta consulta) {
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("Hilo de Consulta Service: " + nombreHilo);
        System.out.println("ID: " + Thread.currentThread().threadId());

        consulta.persist();
    }

    public Consulta buscarConsultaPorId(Integer id) {
        return Consulta.findById(id);
    }
}
