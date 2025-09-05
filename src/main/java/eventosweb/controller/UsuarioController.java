package eventosweb.controller;


import eventosweb.dao.EventoDao;
import eventosweb.dao.PerfilDao;
import eventosweb.dao.TipoDao;
import eventosweb.dao.UsuarioDao;
import eventosweb.entidades.Evento;
import eventosweb.entidades.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.ui.Model;
import java.util.List;


@Controller
@RequestMapping("/homeUsuarios")
public class UsuarioController {

    @Autowired
    private EventoDao eventoDao;

    @Autowired
    private UsuarioDao usuarioDao;

    @Autowired
    private TipoDao tipoDao;

    @Autowired
    private PerfilDao perfilDao;

    // Muestra lista de eventos
    @GetMapping
    public String listarEventos(Model model) {
        List<Evento> eventos = eventoDao.buscarTodos();
        model.addAttribute("eventos", eventos);
        return "homeUsuarios";
    }


    // @GetMapping("/reservas")
    // public String listarReservas(Model model) {
    //     List<Reserva> reservas = usuarioDao.buscarReservas(); // Método para obtener reservas del usuario
    //     model.addAttribute("reservas", reservas);
    //     return "reservas";
    // }
}