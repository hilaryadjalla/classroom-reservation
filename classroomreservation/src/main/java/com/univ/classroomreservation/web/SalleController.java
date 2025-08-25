package com.univ.classroomreservation.web;

import com.univ.classroomreservation.model.Salle;
import com.univ.classroomreservation.service.SalleService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/salles")
public class SalleController {
    private final SalleService service;
    public SalleController(SalleService service) { this.service = service; }

    @GetMapping
    public String lister(Model model) {
        model.addAttribute("salles", service.lister());
        model.addAttribute("salle", new Salle());
        return "salles";
    }

    @PostMapping
    public String creer(@Valid @ModelAttribute("salle") Salle salle, BindingResult br, Model model) {
        if (br.hasErrors()) {
            model.addAttribute("salles", service.lister());
            return "salles";
        }
        service.creer(salle);
        return "redirect:/salles";
    }

    @PostMapping("/{id}/supprimer")
    public String supprimer(@PathVariable Long id) {
        service.supprimer(id);
        return "redirect:/salles";
    }
}
