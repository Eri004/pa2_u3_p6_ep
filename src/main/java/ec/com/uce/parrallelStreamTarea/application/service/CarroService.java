package ec.com.uce.parrallelStreamTarea.application.service;

import java.util.List;


import ec.com.uce.parrallelStreamTarea.domain.model.Carro;
import ec.com.uce.parrallelStreamTarea.infrastructure.repository.CarroRepository;
import ec.com.uce.tarea.application.service.Auditar;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class CarroService {

    @Inject
    CarroRepository carroRepository;

    @Auditar
   
    public void crear(Carro carro) {
        carroRepository.persist(carro);
    }

    @Auditar
    public Carro leer(Integer id) {
        return carroRepository.findById(id);
    }

    @Auditar
    public Carro actualizar(Integer id, Carro datos) {
        Carro carro = carroRepository.findById(id);
        if (carro != null) {
            carro.setMarca(datos.getMarca());
            carro.setModelo(datos.getModelo());
            carro.setAnio(datos.getAnio());
            carro.setColor(datos.getColor());
            carroRepository.persist(carro);
        }
        return carro;
    }

    @Auditar
    public boolean eliminar(Integer id) {
        return carroRepository.deleteById(id);
    }

    @Auditar
    public List<Carro> listar() {
        return carroRepository.listAll();
    }

     @Auditar
    public void guardarListaCarros (List<Carro> carros) {
        for (Carro carro : carros) {
            crear(carro);
        }
    }
    
    @Auditar
    public void guardarListaCarrosParalelo(List<Carro> carros) {
        carros.parallelStream().forEach( carro -> {
            //Aquí se programa toda la logica aplicable a cada item de la lista
            this.crear(carro);
            });
    }

}
