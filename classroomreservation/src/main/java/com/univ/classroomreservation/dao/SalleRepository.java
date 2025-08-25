package com.univ.classroomreservation.dao;

import com.univ.classroomreservation.model.Salle;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface SalleRepository extends JpaRepository<Salle, Long> {
    Optional<Salle> findByCode(String code);
}
