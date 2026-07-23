package com.example.T1.PracticaCalificada1.controller;
import com.example.T1.PracticaCalificada1.ITrabajadorService;
import com.example.T1.PracticaCalificada1.model.Trabajador;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/trabajador")
public class TrabajadorController {

    @Autowired
    private ITrabajadorService trabajadorService;
    // 1. Mostrar Listado con opción de filtro
    @GetMapping
    public String listado(@RequestParam(name = "filtro", required = false) String filtro, Model model) {
        if (filtro != null && !filtro.trim().isEmpty()) {
            model.addAttribute("trabajadores", trabajadorService.buscarPorFiltro(filtro));
            model.addAttribute("filtro", filtro);
        } else {
            model.addAttribute("trabajadores", trabajadorService.listarTodos());
        }
        return "listadoCapillo"; // Recuerda usar el nombre exacto de tu plantilla
    }

    // 2. Abrir formulario para Nuevo Registro
    @GetMapping("/formulario")
    public String nuevoFormulario(Model model) {
        model.addAttribute("trabajador", new Trabajador());
        return "registroCapillo";
    }

    // 3. Abrir formulario para Editar un Trabajador existente
    @GetMapping("/formulario/{id}")
    public String editarFormulario(@PathVariable("id") Integer id, Model model) {
        Trabajador trabajador = trabajadorService.obtenerPorId(id);
        model.addAttribute("trabajador", trabajador);
        return "registroCapillo";
    }

    // 4. Procesar el Guardado (Nuevo o Edición)
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Trabajador trabajador, RedirectAttributes redirectAttrs) {
        try {
            trabajadorService.guardar(trabajador);
            redirectAttrs.addFlashAttribute("mensajeExito", "¡Trabajador guardado correctamente!");
        } catch (Exception e) {
            redirectAttrs.addFlashAttribute("mensajeError", "Ocurrió un error al guardar el trabajador.");
        }
        return "redirect:/trabajador"; // Redirecciona al listado
    }

    // 5. Eliminar Trabajador
    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable("id") Integer id, RedirectAttributes redirectAttrs) {
        try {
            trabajadorService.eliminar(id);
            redirectAttrs.addFlashAttribute("mensajeExito", "Trabajador eliminado correctamente.");
        } catch (Exception e) {
            redirectAttrs.addFlashAttribute("mensajeError", "Ocurrió un error al eliminar el trabajador.");
        }
        return "redirect:/trabajador";
    }
}
