package com.univ.classroomreservation.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.time.LocalTime;

public class ReservationForm {
    @NotNull
    private Long salleId;
    @NotNull
    private LocalDate date;
    @NotNull
    private LocalTime heureDebut;
    @NotNull
    private LocalTime heureFin;
    @NotBlank
    private String reservePar;
    @NotBlank
    private String motif;

    // Getters et Setters
    public Long getSalleId() {
        return salleId;
    }

    public void setSalleId(Long salleId) {
        this.salleId = salleId;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public LocalTime getHeureDebut() {
        return heureDebut;
    }

    public void setHeureDebut(LocalTime heureDebut) {
        this.heureDebut = heureDebut;
    }

    public LocalTime getHeureFin() {
        return heureFin;
    }

    public void setHeureFin(LocalTime heureFin) {
        this.heureFin = heureFin;
    }

    public String getReservePar() {
        return reservePar;
    }

    public void setReservePar(String reservePar) {
        this.reservePar = reservePar;
    }

    public String getMotif() {
        return motif;
    }

    public void setMotif(String motif) {
        this.motif = motif;
    }
}

