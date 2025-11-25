package pe.edu.tecsup.mvc.app.controllers;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import pe.edu.tecsup.mvc.app.models.Tarea;
import pe.edu.tecsup.mvc.app.models.TareaServicio;

@Controller
public class TareaControlador {

    private final TareaServicio servicio;

    public TareaControlador(TareaServicio servicio) {
        this.servicio = servicio;
    }

    @GetMapping("/")
    public String listar(Model model) {
        model.addAttribute("tareas", servicio.buscarTareas());
        model.addAttribute("nuevaTarea", new Tarea());
        return "index";
    }

    @PostMapping("/tareas")
    public String crear(@ModelAttribute("nuevaTarea") Tarea tarea) {
        tarea.setId(0);
        servicio.guardar(tarea);
        return "redirect:/";
    }

    @PostMapping("/tareas/{id}/actualizar")
    public String actualizar(@PathVariable int id, @ModelAttribute("tarea") Tarea tarea) {
        tarea.setId(id);
        servicio.guardar(tarea);
        return "redirect:/";
    }

    @PostMapping("/tareas/{id}/eliminar")
    public String eliminar(@PathVariable int id) {
        servicio.eliminar(id);
        return "redirect:/";
    }
}
