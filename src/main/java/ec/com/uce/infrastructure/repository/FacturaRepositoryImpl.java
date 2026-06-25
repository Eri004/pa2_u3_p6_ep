package ec.com.uce.infrastructure.repository;

import ec.com.uce.domain.model.Factura;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class FacturaRepositoryImpl implements PanacheRepository<Factura> {

    public Factura buscarPorNumero(String numero) {
        return null;
    }
}
