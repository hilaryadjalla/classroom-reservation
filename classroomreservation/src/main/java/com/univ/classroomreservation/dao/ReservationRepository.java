package com.univ.classroomreservation.dao;

import com.univ.classroomreservation.model.Reservation;
import com.univ.classroomreservation.model.Salle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    @Query("""
        SELECT CASE WHEN COUNT(r) > 0 THEN true ELSE false END
        FROM Reservation r
        WHERE r.salle = :salle
          AND r.date = :date
          AND r.heureDebut < :fin
          AND r.heureFin > :debut
    """)
    boolean existsOverlapping(@Param("salle") Salle salle,
                              @Param("date") LocalDate date,
                              @Param("debut") LocalTime debut,
                              @Param("fin") LocalTime fin);

    List<Reservation> findBySalleAndDateOrderByHeureDebutAsc(Salle salle, LocalDate date);
}
