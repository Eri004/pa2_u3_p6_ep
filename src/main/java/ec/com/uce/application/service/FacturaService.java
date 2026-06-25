package ec.com.uce.application.service;

import ec.com.uce.domain.model.Factura;
import ec.com.uce.infrastructure.repository.FacturaRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class FacturaService {

    @Inject 
    FacturaRepositoryImpl facturaRepository;

    public void guardarFactura(Factura factura) {
        //facturaRepository.persist(factura);
        //Se puede usar el método persist() directamente
        //  en la entidad Factura si se está utilizando PanacheRepository
        factura.persist();
    }

    public Factura buscarFacturaPorId(Integer id) {
        return Factura.findById(id);

    }

}
