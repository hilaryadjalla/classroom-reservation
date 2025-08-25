package com.univ.classroomreservation.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.*;

@Entity
@Table(indexes = { @Index(name="idx_reservation_salle_date", columnList = "salle_id, date, heureDebut, heureFin") })
public class Reservation {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private Salle salle;

    @NotNull private LocalDate date;
    @NotNull private LocalTime heureDebut;
    @NotNull private LocalTime heureFin;
    @NotBlank private String reservePar;
    @NotBlank private String motif;

    public Reservation() {}
    public Reservation(Salle salle, LocalDate date, LocalTime heureDebut, LocalTime heureFin, String reservePar, String motif) {
        this.salle = salle; this.date = date; this.heureDebut = heureDebut; this.heureFin = heureFin; this.reservePar = reservePar; this.motif = motif;
    }

    public Long getId() { return id; }
    public Salle getSalle() { return salle; }
    public void setSalle(Salle salle) { this.salle = salle; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public LocalTime getHeureDebut() { return heureDebut; }
    public void setHeureDebut(LocalTime heureDebut) { this.heureDebut = heureDebut; }
    public LocalTime getHeureFin() { return heureFin; }
    public void setHeureFin(LocalTime heureFin) { this.heureFin = heureFin; }
    public String getReservePar() { return reservePar; }
    public void setReservePar(String reservePar) { this.reservePar = reservePar; }
    public String getMotif() { return motif; }
    public void setMotif(String motif) { this.motif = motif; }
}
