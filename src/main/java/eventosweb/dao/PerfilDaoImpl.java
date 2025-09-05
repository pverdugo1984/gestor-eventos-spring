package eventosweb.dao;

import eventosweb.entidades.Perfil;
import eventosweb.repository.PerfilRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class PerfilDaoImpl implements PerfilDao {

    @Autowired
    private PerfilRepository perepo;

    @Override
    public Perfil buscarUno(Integer id) {
        return perepo.findById(id).orElse(null);
    }

    @Override
    public List<Perfil> buscarTodos() {
        return perepo.findAll();
    }

    @Override
    public Perfil insertUno(Perfil entidad) {
        return perepo.save(entidad);
    }

    @Override
    public int updateUno(Perfil entidad) {
        try {
            perepo.save(entidad);
            return 1;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    @Override
    public int deleteUno(Integer id) {
        try {
            perepo.deleteById(id);
            return 1;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
}