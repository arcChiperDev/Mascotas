package com.upiiz.ETS.controllers;

import com.upiiz.ETS.models.Veterinario;
import com.upiiz.ETS.services.VeterinarioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class VeterinariosController {
    private final VeterinarioService veterinarioService;

    public VeterinariosController(VeterinarioService veterinarioService) {
        this.veterinarioService = veterinarioService;
    }

    //Mostrar el listado
    @GetMapping("/veterinarios")
    public String veterinarios(Model model) {
        model.addAttribute("veterinarios", veterinarioService.findAll());
        return "veterinarios-listado";
    }

    //Guardar un veterinario
    //1.- Mostrar el formulario
    @GetMapping("/veterinarios/agregar")
    public String nuevoVeterinarioFormulario(Model model) {
        Veterinario veterinario = new Veterinario();
        model.addAttribute("veterinario", veterinario);
        return "veterinarios-agregar";
    }

    //2.- Guardar el veterinario y redireccionar al listado
    @PostMapping("/veterinarios/agregar")
    public String nuevoVeterinarioAgregar(@ModelAttribute("veterinario") Veterinario veterinario) {
        veterinarioService.save(veterinario);
        return "redirect:/veterinarios";
    }

    //Eliminar un veterinario
    //1.- Mostrar el veterinario en el formulario para eliminar
    @GetMapping("/veterinarios/eliminar/{id}")
    public String eliminarVeterinarioFormulario(@PathVariable int id, Model model) {
        Veterinario veterinario = veterinarioService.getVeterinario(id);
        if (veterinario != null) {
            model.addAttribute("veterinario", veterinario);
            return "veterinarios-eliminar";
        }else
            return "redirect:/veterinarios";
    }

    //2.- Eliminar el veterinario y redireccionar al listado
    @PostMapping("/veterinarios/eliminar")
    public String eliminarVeterinario(@ModelAttribute("veterinario") Veterinario veterinario) {
        veterinarioService.delete(veterinario.getId());
        return "redirect:/veterinarios";
    }

    //Actualizar un veterinario
    //1.- Mostrar el formulario para actualizar
    @GetMapping("/veterinarios/actualizar/{id}")
    public String actualizarVeterinarioFormulario(@PathVariable int id, Model model) {
        Veterinario veterinario = veterinarioService.getVeterinario(id);
        if (veterinario != null) {
            model.addAttribute("veterinario", veterinario);
            return "veterinarios-actualizar";
        }else
            return "redirect:/veterinarios";
    }

    //2.- Actualizar y redirecciona al listado
    @PostMapping("/veterinarios/actualizar")
    public String actualizarVeterinario(@ModelAttribute("veterinario") Veterinario veterinario) {
        veterinarioService.update(veterinario);
        return "redirect:/veterinarios";
    }
}
