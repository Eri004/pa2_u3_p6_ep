package ec.com.uce.tarea.domain.model;

import java.time.LocalDateTime;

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
@Table(name = "auditoria")
@Entity
public class Auditoria extends PanacheEntityBase {

    @Id
    @Column(name = "aud_id")
    @SequenceGenerator(name = "auditoria_seq", sequenceName = "auditoria_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "auditoria_seq")
    private Integer id;

    @Column(name = "aud_nombre_metodo")
    private String nombreMetodo;

    @Column(name = "aud_argumentos", length = 2000)
    private String argumentos;

    @Column(name = "aud_fecha_hora_ejecucion")
    private LocalDateTime fechaHoraEjecucion;

    @Column(name = "aud_tiempo_ejecucion_ms")
    private Long tiempoEjecucionMs;
}
