package eventosweb.entidades;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;

@Entity
@Table(name = "perfiles") // Asegúrate de que coincide con el nombre real de la tabla en la BD
public class Perfil implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_PERFIL")
    private int idPerfil;

    @Column(name = "NOMBRE", nullable = false, length = 50)
    private String nombre;


    public Perfil() {}


    public Perfil(String nombre) {
        this.nombre = nombre;
    }


    public int getIdPerfil() {
        return idPerfil;
    }

    public void setIdPerfil(int idPerfil) {
        this.idPerfil = idPerfil;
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
        if (o == null || getClass() != o.getClass()) return false;
        Perfil perfil = (Perfil) o;
        return idPerfil == perfil.idPerfil;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idPerfil);
    }


    @Override
    public String toString() {
        return "Perfil{idPerfil=" + idPerfil + ", nombre='" + nombre + "'}";
    }
}