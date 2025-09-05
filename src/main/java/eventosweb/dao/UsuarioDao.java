package eventosweb.dao;

import eventosweb.entidades.Usuario;

public interface UsuarioDao extends IGenericoCrud<Usuario, String> {
    //public List<Reserva> buscarReservasPorUsuario(Long idUsuario) {
    //    return entityManager.createQuery("SELECT r FROM Reserva r WHERE r.usuario.id = :idUsuario", Reserva.class)
    //            .setParameter("idUsuario", idUsuario)
    //            .getResultList();
    //}
}