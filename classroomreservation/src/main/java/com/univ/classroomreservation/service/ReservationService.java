package com.univ.classroomreservation.service;

import com.univ.classroomreservation.model.Reservation;
import com.univ.classroomreservation.model.Salle;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import jakarta.validation.Valid;

public interface ReservationService {
    Reservation reserver(@Valid Reservation r);
    void annuler(Long reservationId);
    boolean estDisponible(Salle salle, LocalDate date, LocalTime debut, LocalTime fin);
    List<Reservation> reservationsDuJour(Salle salle, LocalDate date);
    List<Reservation> listerTout();

}
