package eventosweb.dao;

import eventosweb.entidades.Tipo;
import eventosweb.repository.TipoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository

public class TipoDaoImpl implements TipoDao {

    @Autowired
    private TipoRepository tirepo;

    @Override
    public Tipo buscarUno(Integer id) {
        return tirepo.findById(id).orElse(null);
    }

    @Override
    public List<Tipo> buscarTodos() {
        return tirepo.findAll();
    }

    @Override
    public Tipo insertUno(Tipo entidad) {
        return tirepo.save(entidad);
    }

    @Override
    public int updateUno(Tipo entidad) {
        try {
            tirepo.save(entidad);
            return 1;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    @Override
    public int deleteUno(Integer id) {
        try {
            tirepo.deleteById(id);
            return 1;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
}