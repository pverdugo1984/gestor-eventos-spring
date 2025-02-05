package eventosweb.entidades;

import jakarta.persistence.*;

import java.io.Serializable;
import java.util.Objects;

@Entity
@Table(name="tipos")
public class Tipo implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(name="ID_TIPO")
    private int idTipo;

    private String descripcion;

    private String nombre;

    public Tipo() {
    }

    public Tipo(int idTipo, String descripcion, String nombre) {
        this.idTipo = idTipo;
        this.descripcion = descripcion;
        this.nombre = nombre;
    }

    public int getIdTipo() {
        return idTipo;
    }

    public void setIdTipo(int idTipo) {
        this.idTipo = idTipo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Tipo tipo)) return false;
        return getIdTipo() == tipo.getIdTipo() && Objects.equals(getDescripcion(), tipo.getDescripcion()) && Objects.equals(getNombre(), tipo.getNombre());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getIdTipo(), getDescripcion(), getNombre());
    }

    @Override
    public String toString() {
        return "Tipo{" +
                "idTipo=" + idTipo +
                ", descripcion='" + descripcion + '\'' +
                ", nombre='" + nombre + '\'' +
                '}';
    }
}
