package com.upiiz.ETS.controllers;

import com.upiiz.ETS.models.Cita;
import com.upiiz.ETS.services.CitaService;
import com.upiiz.ETS.services.MascotaService;
import com.upiiz.ETS.services.VeterinarioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class CitasController {
    private final CitaService citaService;
    private final MascotaService mascotaService;
    private final VeterinarioService veterinarioService;

    public CitasController(CitaService citaService, MascotaService mascotaService, VeterinarioService veterinarioService) {
        this.citaService = citaService;
        this.mascotaService = mascotaService;
        this.veterinarioService = veterinarioService;
    }

    //Mostrar el listado
    @GetMapping("/citas")
    public String citas(Model model) {
        model.addAttribute("citas", citaService.findAll());
        model.addAttribute("mascotas", mascotaService.findAll());
        model.addAttribute("veterinarios", veterinarioService.findAll());
        return "citas-listado";
    }

    //Guardar una cita
    //1.- Mostrar el formulario
    @GetMapping("/citas/agregar")
    public String nuevaCitaFormulario(Model model) {
        Cita cita = new Cita();
        model.addAttribute("cita", cita);
        model.addAttribute("mascotas", mascotaService.findAll());
        model.addAttribute("veterinarios", veterinarioService.findAll());
        return "citas-agregar";
    }

    //2.- Guardar la cita y redireccionar al listado
    @PostMapping("/citas/agregar")
    public String nuevaCitaAgregar(@ModelAttribute("cita") Cita cita) {
        citaService.save(cita);
        return "redirect:/citas";
    }

    //Eliminar una cita
    //1.- Mostrar la cita en el formulario para eliminar
    @GetMapping("/citas/eliminar/{id}")
    public String eliminarCitaFormulario(@PathVariable int id, Model model) {
        Cita cita = citaService.getCita(id);
        if (cita != null) {
            model.addAttribute("cita", cita);
            model.addAttribute("mascotas", mascotaService.findAll());
            model.addAttribute("veterinarios", veterinarioService.findAll());
            return "citas-eliminar";
        }else
            return "redirect:/citas";
    }

    //2.- Eliminar la cita y redireccionar al listado
    @PostMapping("/citas/eliminar")
    public String eliminarCita(@ModelAttribute("cita") Cita cita) {
        citaService.delete(cita.getId());
        return "redirect:/citas";
    }

    //Actualizar una cita
    //1.- Mostrar el formulario para actualizar
    @GetMapping("/citas/actualizar/{id}")
    public String actualizarCitaFormulario(@PathVariable int id, Model model) {
        Cita cita = citaService.getCita(id);
        if (cita != null) {
            model.addAttribute("cita", cita);
            model.addAttribute("mascotas", mascotaService.findAll());
            model.addAttribute("veterinarios", veterinarioService.findAll());
            return "citas-actualizar";
        }else
            return "redirect:/citas";
    }

    //2.- Actualizar y redirecciona al listado
    @PostMapping("/citas/actualizar")
    public String actualizarCita(@ModelAttribute("cita") Cita cita) {
        citaService.update(cita);
        return "redirect:/citas";
    }
}
