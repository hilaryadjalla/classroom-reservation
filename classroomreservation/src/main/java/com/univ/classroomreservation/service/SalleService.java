package com.univ.classroomreservation.service;

import com.univ.classroomreservation.model.Salle;
import java.util.List;
import java.util.Optional;

public interface SalleService {
    Salle creer(Salle s);
    List<Salle> lister();
    Optional<Salle> chercherParId(Long id);
    Optional<Salle> chercherParCode(String code);
    void supprimer(Long id);
    Salle trouverParId(Long id);
}
