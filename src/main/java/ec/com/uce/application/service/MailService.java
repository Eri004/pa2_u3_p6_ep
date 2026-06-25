package ec.com.uce.application.service;
import ec.com.uce.domain.model.Mail;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class MailService {

    public void guardarMail(Mail mail) {
           mail.persist();
    }
    public Mail buscarMailPorId(Integer id) {
        return Mail.findById(id);
    }
    
}
