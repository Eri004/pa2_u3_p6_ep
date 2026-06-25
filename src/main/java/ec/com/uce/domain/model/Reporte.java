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
@Table(name = "reporte")
public class Reporte extends PanacheEntityBase {

    @Id
    @Column(name = "reporte_id")
    @SequenceGenerator(name = "reporte_seq", sequenceName = "reporte_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "reporte_seq")
    private Integer id;
    @Column(name = "reporte_nombre")
    private String nombre;
    @Column(name = "reporte_descripcion")
    private String descripcion;
    @Column(name = "reporte_estado")
    private String estado;
    @Column(name = "reporte_nombre_archivo")
    private String nombreArchivo;
    
}
