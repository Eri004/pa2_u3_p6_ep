package ec.com.uce.domain.model;
import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter @Setter @ToString
@Entity
@Table(name = "mail")
public class Mail extends PanacheEntityBase {

    @Id
    @Column(name = "mail_id")
    @SequenceGenerator(name = "mail_seq", sequenceName = "mail_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "mail_seq")
    private Integer id;
    @Column(name = "mail_destinatario")
    private String destinatario;
    @Column(name = "mail_asunto")
    private String asunto;
    @Column(name = "mail_mensaje")
    private String mensaje;
    @Column(name = "mail_estado")
    private String estado;


}
