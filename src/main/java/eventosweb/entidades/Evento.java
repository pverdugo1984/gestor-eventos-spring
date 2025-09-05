package eventosweb.entidades;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Entity
@Table(name = "eventos")
public class Evento implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_EVENTO")
    private Integer idEvento;

    @Column(name = "AFORO_MAXIMO")
    private int aforoMaximo;

    @Column(name = "DESCRIPCION")
    private String descripcion;
    @Column(name = "DESTACADO")
    private String destacado;
    @Column(name = "DIRECCION")
    private String direccion;
    @Column(name = "DURACION")
    private Integer duracion;

    @Column(name = "ESTADO")
    private String estado;

    @Temporal(TemporalType.DATE)
    @Column(name = "FECHA_FIN")
    private Date fechaFin;

    @Temporal(TemporalType.DATE)
    @Column(name = "FECHA_INICIO")
    private Date fechaInicio;

    @Column(name = "MINIMO_ASISTENCIA")
    private Integer minimoAsistencia = 0;

    @Column(name = "NOMBRE")
    private String nombre;
    @Column(name = "PRECIO")
    private BigDecimal precio;

    @Column(name = "UNIDAD_DURACION")
    private String unidadDuracion;


    @ManyToOne
    @JoinColumn(name = "ID_TIPO")
    private Tipo tipo;

    public String getEstado() {
        return estado;
    }

    public int getIdEvento() {
        return idEvento;
    }

    public int getAforoMaximo() {
        return aforoMaximo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public Date getFechaInicio() {
        return fechaInicio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public BigDecimal getPrecio() {
        return precio;
    }
}