package ec.com.uce.application.service;

import ec.com.uce.domain.model.Mail;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class MailServiceTarea implements Runnable {

   @Inject
    private MailService mailService;
    
    private Mail mail;


    
    @Override
    public void run() {
        this.mailService.guardarMail(mail);
        
    }



    public void setMailService(MailService mailService) {
        this.mailService = mailService;
    }



    public void setMail(Mail mail) {
        this.mail = mail;
    }

}
