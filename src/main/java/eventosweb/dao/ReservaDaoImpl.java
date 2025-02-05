package eventosweb.dao;

import eventosweb.entidades.Reserva;
import eventosweb.repository.ReservaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ReservaDaoImpl implements ReservaDao {

    @Autowired
    private ReservaRepository rerepo;

    @Override
    public Reserva buscarUno(Integer id) {
        return rerepo.findById(id).orElse(null);
    }

    @Override
    public List<Reserva> buscarTodos() {
        return rerepo.findAll();
    }

    @Override
    public Reserva insertUno(Reserva entidad) {
        return rerepo.save(entidad);
    }

    @Override
    public int updateUno(Reserva entidad) {
        try {
            rerepo.save(entidad);
            return 1;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    @Override
    public int deleteUno(Integer id) {
        try {
            rerepo.deleteById(id);
            return 1;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
}