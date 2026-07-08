package ec.com.uce.tarea.domain.model;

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

@Getter
@Setter
@ToString
@Table(name = "estudiante")
@Entity
public class Estudiante extends PanacheEntityBase {

    @Id
    @Column(name = "est_id")
    @SequenceGenerator(name = "estudiante_seq", sequenceName = "estudiante_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "estudiante_seq")
    private Integer id;

    @Column(name = "est_nombre")
    private String nombre;

    @Column(name = "est_apellido")
    private String apellido;

    @Column(name = "est_cedula")
    private String cedula;

    @Column(name = "est_fecha_nacimiento")
    private LocalDate fechaNacimiento;
}
