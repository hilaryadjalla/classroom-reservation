package com.univ.classroomreservation.web;

import com.univ.classroomreservation.dto.ReservationForm;
import com.univ.classroomreservation.model.Reservation;
import com.univ.classroomreservation.model.Salle;
import com.univ.classroomreservation.service.ReservationService;
import com.univ.classroomreservation.service.SalleService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/reservations")
public class ReservationController {

    @Autowired
    private ReservationService reservationService;

    @Autowired
    private SalleService salleService;

    @GetMapping
    public String lister(Model model) {
        model.addAttribute("reservations", reservationService.listerTout());
        model.addAttribute("salles", salleService.lister());
        model.addAttribute("reservationForm", new ReservationForm());
        return "reservations";
    }

    @PostMapping
    public String reserver(@Valid @ModelAttribute("reservationForm") ReservationForm form, BindingResult br, Model model) {
        if (br.hasErrors()) {
            model.addAttribute("reservations", reservationService.listerTout());
            model.addAttribute("salles", salleService.lister());
            return "reservations";
        }
        try {
            Salle salle = salleService.trouverParId(form.getSalleId());
            Reservation reservation = new Reservation(salle, form.getDate(), form.getHeureDebut(), form.getHeureFin(), form.getReservePar(), form.getMotif());
            reservationService.reserver(reservation);
            return "redirect:/reservations/confirmation";
        } catch (RuntimeException ex) {
            model.addAttribute("error", ex.getMessage());
            model.addAttribute("reservations", reservationService.listerTout());
            model.addAttribute("salles", salleService.lister());
            return "reservations";
        }
    }

    @GetMapping("/confirmation")
    public String confirmation() {
        return "confirmation";
    }

    @PostMapping("/{id}/annuler")
    public String annuler(@PathVariable Long id) {
        reservationService.annuler(id);
        return "redirect:/reservations";
    }
}
