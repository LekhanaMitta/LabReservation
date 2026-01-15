package org.lab.Repository;

import org.lab.Entity.Reservation;
import org.lab.Entity.Reservation.Status;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    List<Reservation> findByUser_UserId(Long userId);

    List<Reservation> findByStatus(Status status);

    /**
     * Overlap rule:
     * newStart < existingEnd AND newEnd > existingStart
     * Only consider APPROVED reservations for conflict checking.
     */
    @Query("""
        SELECT r FROM Reservation r
        WHERE r.lab.labId = :labId
          AND r.status = 'APPROVED'
          AND :newStart < r.endDatetime
          AND :newEnd   > r.startDatetime
    """)
    List<Reservation> findApprovedOverlapsForLab(
            @Param("labId") Long labId,
            @Param("newStart") LocalDateTime newStart,
            @Param("newEnd") LocalDateTime newEnd
    );

    /**
     * Same overlap check but excludes a reservation (useful when editing/modifying).
     */
    @Query("""
        SELECT r FROM Reservation r
        WHERE r.lab.labId = :labId
          AND r.status = 'APPROVED'
          AND r.reservationId <> :excludeReservationId
          AND :newStart < r.endDatetime
          AND :newEnd   > r.startDatetime
    """)
    List<Reservation> findApprovedOverlapsForLabExcludingReservation(
            @Param("labId") Long labId,
            @Param("excludeReservationId") Long excludeReservationId,
            @Param("newStart") LocalDateTime newStart,
            @Param("newEnd") LocalDateTime newEnd
    );
}
