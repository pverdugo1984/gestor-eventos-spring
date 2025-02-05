package eventosweb.repository;

import eventosweb.entidades.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface UsuarioRepository extends JpaRepository<Usuario, String> {
    List<Usuario> findByNombre(String nombre);

}
