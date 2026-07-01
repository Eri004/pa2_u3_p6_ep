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
@Table(name = "tratamiento")
@Entity
public class Tratamiento extends PanacheEntityBase {

    @Id
    @Column(name = "trat_id")
    @SequenceGenerator(name = "tratamiento_seq", sequenceName = "tratamiento_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "tratamiento_seq")
    private Integer id;

    @Column(name = "trat_descripcion")
    private String descripcion;

    @Column(name = "trat_duracion_dias")
    private Integer duracionDias;

    @Column(name = "trat_nombre_medicamento")
    private String nombreMedicamento;

    @Column(name = "trat_estado")
    private String estado;
}
