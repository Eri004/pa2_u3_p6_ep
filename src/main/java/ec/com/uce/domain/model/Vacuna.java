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
@Table(name = "vacuna")
@Entity
public class Vacuna extends PanacheEntityBase {

    @Id
    @Column(name = "vac_id")
    @SequenceGenerator(name = "vacuna_seq", sequenceName = "vacuna_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "vacuna_seq")
    private Integer id;

    @Column(name = "vac_nombre")
    private String nombre;

    @Column(name = "vac_fecha_aplicacion")
    private LocalDate fechaAplicacion;

    @Column(name = "vac_lote")
    private String lote;

    @Column(name = "vac_estado")
    private String estado;
}
