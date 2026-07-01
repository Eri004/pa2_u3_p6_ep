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
@Table(name = "mascota")
@Entity
public class Mascota extends PanacheEntityBase {

    @Id
    @Column(name = "masc_id")
    @SequenceGenerator(name = "mascota_seq", sequenceName = "mascota_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "mascota_seq")
    private Integer id;

    @Column(name = "masc_nombre")
    private String nombre;

    @Column(name = "masc_especie")
    private String especie;

    @Column(name = "masc_raza")
    private String raza;

    @Column(name = "masc_fecha_nacimiento")
    private LocalDate fechaNacimiento;

    @Column(name = "masc_propietario")
    private String propietario;
}
