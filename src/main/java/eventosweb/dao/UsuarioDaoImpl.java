package eventosweb.dao;

import eventosweb.entidades.Usuario;
import eventosweb.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class UsuarioDaoImpl implements UsuarioDao {

    @Autowired
    private UsuarioRepository usrepo;

    @Override
    public Usuario buscarUno(String username) {  // ✅ Ahora usa String
        return usrepo.findById(username).orElse(null);
    }

    @Override
    public List<Usuario> buscarTodos() {
        return usrepo.findAll();
    }

    @Override
    public Usuario insertUno(Usuario entidad) {
        return usrepo.save(entidad);
    }

    @Override
    public int updateUno(Usuario entidad) {
        try {
            usrepo.save(entidad);
            return 1;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    @Override
    public int deleteUno(String username) {  // ✅ Ahora usa String
        try {
            usrepo.deleteById(username);
            return 1;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
}