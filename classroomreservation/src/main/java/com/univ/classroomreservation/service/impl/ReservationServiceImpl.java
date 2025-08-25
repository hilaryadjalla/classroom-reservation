package com.univ.classroomreservation.service.impl;

import com.univ.classroomreservation.dao.ReservationRepository;
import com.univ.classroomreservation.model.Reservation;
import com.univ.classroomreservation.model.Salle;
import com.univ.classroomreservation.service.ReservationService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
@Transactional
@Validated
public class ReservationServiceImpl implements ReservationService {
    private final ReservationRepository repo;

    public ReservationServiceImpl(ReservationRepository repo) {
        this.repo = repo;
    }

    @Override
    public Reservation reserver(Reservation r) {
        if (!r.getHeureFin().isAfter(r.getHeureDebut())) {
            throw new IllegalArgumentException("Heure de fin doit être strictement après l'heure de début.");
        }
        boolean occupe = repo.existsOverlapping(r.getSalle(), r.getDate(), r.getHeureDebut(), r.getHeureFin());
        if (occupe) {
            throw new IllegalStateException("Créneau déjà réservé pour cette salle.");
        }
        return repo.save(r);
    }

    @Override
    public void annuler(Long reservationId) {
        repo.deleteById(reservationId);
    }

    @Override
    public boolean estDisponible(Salle salle, LocalDate date, LocalTime debut, LocalTime fin) {
        return !repo.existsOverlapping(salle, date, debut, fin);
    }

    @Override
    public List<Reservation> reservationsDuJour(Salle salle, LocalDate date) {
        return repo.findBySalleAndDateOrderByHeureDebutAsc(salle, date);
    }

    @Override
    public List<Reservation> listerTout() {
        return repo.findAll();
    }
}
