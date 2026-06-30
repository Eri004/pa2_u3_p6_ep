package ec.com.uce.application.service;
import ec.com.uce.domain.model.Mail;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class MailService {

    @MedirTiempo
    public void guardarMail(Mail mail) {

        String nombreHilo = Thread.currentThread().getName();
            System.out.println("Hilo de mail Service: " + nombreHilo);
            System.out.println("ID: " + Thread.currentThread().threadId());  

           mail.persist();
    }

    public Mail buscarMailPorId(Integer id) {
        return Mail.findById(id);
    }
    



    
}
