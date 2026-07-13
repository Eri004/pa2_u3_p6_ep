package ec.com.uce.parrallelStreamTarea.domain.model;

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
@Table(name = "carro")
@Entity
public class Carro extends PanacheEntityBase {

    @Id
    @Column(name = "car_id")
    @SequenceGenerator(name = "carro_seq", sequenceName = "carro_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "carro_seq")
    private Integer id;

    @Column(name = "car_marca")
    private String marca;

    @Column(name = "car_modelo")
    private String modelo;

    @Column(name = "car_anio")
    private Integer anio;

    @Column(name = "car_color")
    private String color;
}
