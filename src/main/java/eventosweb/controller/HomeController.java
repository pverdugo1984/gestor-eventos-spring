package eventosweb.controller;

import eventosweb.dao.UsuarioDao;
import eventosweb.dao.TipoDao;
import eventosweb.dao.PerfilDao;
import eventosweb.dao.EventoDao;
import eventosweb.entidades.Usuario;
import eventosweb.entidades.Tipo;
import eventosweb.entidades.Perfil;
import eventosweb.entidades.Evento;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Controller
@RequestMapping("/home")
public class HomeController {

    @Autowired
    private EventoDao eventoDao;

    @Autowired
    private UsuarioDao usuarioDao;

    @Autowired
    private TipoDao tipoDao;

    @Autowired
    private PerfilDao perfilDao;

    // Página principal que muestra la lista de eventos
    @GetMapping
    public String listarEventos(Model model) {
        List<Evento> eventos = eventoDao.buscarTodos();
        model.addAttribute("eventos", eventos);
        return "home";
    }

    // Formulario para crear un nuevo evento
    @GetMapping("/nuevo")
    public String mostrarFormularioNuevoEvento(Model model) {
        model.addAttribute("evento", new Evento());
        return "nuevo_evento"; // Asegúrate de que este es el nombre correcto del archivo HTML
    }

    // Guardar nuevo evento
    @PostMapping("/nuevo")
    public String guardarEvento(@ModelAttribute Evento evento) {
        evento.setEstado("Activo");  // Establecemos un estado por defecto
        eventoDao.insertUno(evento);  // Guardamos el evento
        return "redirect:/home";  // Redirige a la página principal después de crear el evento
    }

    // Listado de usuarios
    @GetMapping("/usuarios")
    public String listarUsuarios(Model model) {
        List<Usuario> usuarios = usuarioDao.buscarTodos();
        model.addAttribute("usuarios", usuarios);
        return "usuarios";
    }

    // Listado de perfiles
    @GetMapping("/perfiles")
    public String listarPerfiles(Model model) {
        List<Perfil> listaPerfiles = perfilDao.buscarTodos();
        model.addAttribute("perfiles", listaPerfiles);
        return "perfiles";
    }

    // Listado de tipos de evento
    @GetMapping("/tipos")
    public String listarTiposEvento(Model model) {
        List<Tipo> tiposEvento = tipoDao.buscarTodos();
        model.addAttribute("tiposEvento", tiposEvento);
        return "tipos_evento"; // Esto se traduce en "tipos_evento.html"
    }

    // Listado de eventos destacados
    @GetMapping("/eventos/destacados")
    public String listarEventosDestacados(Model model) {
        List<Evento> eventosDestacados = eventoDao.buscarPorEstado("Destacado");
        model.addAttribute("eventos", eventosDestacados);
        return "eventos_destacados";  // Asegúrate de que esta vista exista
    }

    // Listado de eventos cancelados
    @GetMapping("/eventos/cancelados")
    public String listarEventosCancelados(Model model) {
        List<Evento> eventosCancelados = eventoDao.buscarPorEstado("Cancelado");
        model.addAttribute("eventos", eventosCancelados);
        return "eventos_cancelados";  // Asegúrate de que esta vista exista
    }

    // Listado de eventos terminados
    @GetMapping("/eventos/terminados")
    public String listarEventosTerminados(Model model) {
        List<Evento> eventosTerminados = eventoDao.buscarPorEstado("Terminado");
        model.addAttribute("eventos", eventosTerminados);
        return "eventos_terminados";  // Asegúrate de que esta vista exista
    }

    // Formulario para crear un nuevo tipo de evento
    @GetMapping("/tipos/nuevo")
    public String mostrarFormularioNuevoTipo(Model model) {
        model.addAttribute("tipo", new Tipo());  // Crear un nuevo objeto de tipo vacío
        return "nuevo_evento";  // Nombre de la vista para el formulario
    }

    // Detalles del evento
    @GetMapping("/eventos/detalle/{id}")
    public String detalleEvento(@PathVariable Integer id, Model model) {
        Evento evento = eventoDao.buscarUno(id); // Usar eventoDao en lugar de eventoRepository
        if (evento != null) {
            model.addAttribute("evento", evento);
            return "detalle_eventos";
        } else {
            return "evento_no_encontrado";
        }
    }

    // Formulario para editar un evento
    @GetMapping("/eventos/editar/{id}")
    public String editarEvento(@PathVariable Integer id, Model model) {
        Evento evento = eventoDao.buscarUno(id); // Usar eventoDao en lugar de eventoRepository
        if (evento != null) {
            model.addAttribute("evento", evento);
            return "editar_eventos";
        } else {
            return "evento_no_encontrado";
        }
    }

    // Guardar la edición de un evento
    @PostMapping("/editar")
    public String editarEvento(@ModelAttribute Evento evento, RedirectAttributes ratt) {
        eventoDao.updateUno(evento);
        ratt.addFlashAttribute("mensaje", "Evento actualizado correctamente.");
        return "redirect:/eventos/activos";
    }

    // Cancelar un evento
    @PostMapping("/cancelar/{id}")
    public String cancelarEvento(@PathVariable int id, RedirectAttributes ratt) {
        Evento evento = eventoDao.buscarUno(id);
        if (evento != null) {
            evento.setEstado("Cancelado");
            eventoDao.updateUno(evento);
            ratt.addFlashAttribute("mensaje", "Evento cancelado correctamente.");
        }
        return "redirect:/eventos/activos";
    }

    // Eliminar un evento
    @PostMapping("/eliminar/{id}")
    public String eliminarEvento(@PathVariable int id, RedirectAttributes ratt) {
        eventoDao.deleteUno(id);
        ratt.addFlashAttribute("mensaje", "Evento eliminado correctamente.");
        return "redirect:/eventos/activos";
    }
}