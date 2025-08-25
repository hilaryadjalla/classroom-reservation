package com.univ.classroomreservation.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
public class Salle {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(unique = true)
    private String code;

    @Min(1)
    private int capacite;

    @NotBlank
    private String type;

    public Salle() {}
    public Salle(String code, int capacite, String type) {
        this.code = code; this.capacite = capacite; this.type = type;
    }
    public Long getId() { return id; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public int getCapacite() { return capacite; }
    public void setCapacite(int capacite) { this.capacite = capacite; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
}
