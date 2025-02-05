package eventosweb.dao;

import eventosweb.entidades.Evento;
import java.util.List;

public interface EventoDao extends IGenericoCrud<Evento, Integer> {
    List<Evento> buscarPorEstado(String estado);
}
