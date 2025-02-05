package eventosweb.dao;

import eventosweb.entidades.Evento;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import eventosweb.repository.EventoRepository;
import java.util.List;

@Repository
public class EventoDaoImpl implements EventoDao {

    @Autowired
    private EventoRepository evrepo;

    @Override
    public Evento buscarUno(Integer id) {
        return evrepo.findById(id).orElse(null);
    }

    @Override
    public List<Evento> buscarTodos() {
        return evrepo.findAll();
    }

    @Override
    public Evento insertUno(Evento entidad) {
        return evrepo.save(entidad);
    }

    @Override
    public int updateUno(Evento entidad) {
        try {
            evrepo.save(entidad);
            return 1;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    @Override
    public int deleteUno(Integer id) {
        try {
            evrepo.deleteById(id);
            return 1;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    @Override
    public List<Evento> buscarPorEstado(String estado) {
        return evrepo.findByEstado(estado);
    }
}