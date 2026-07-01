package ec.com.uce.domain.model;

import java.time.LocalDate;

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
@Table(name = "consulta")
@Entity
public class Consulta extends PanacheEntityBase {

    @Id
    @Column(name = "cons_id")
    @SequenceGenerator(name = "consulta_seq", sequenceName = "consulta_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "consulta_seq")
    private Integer id;

    @Column(name = "cons_fecha")
    private LocalDate fecha;

    @Column(name = "cons_motivo")
    private String motivo;

    @Column(name = "cons_diagnostico")
    private String diagnostico;

    @Column(name = "cons_estado")
    private String estado;
}
