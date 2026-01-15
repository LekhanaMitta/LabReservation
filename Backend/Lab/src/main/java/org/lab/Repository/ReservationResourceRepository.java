package org.lab.Repository;

import org.lab.Entity.ReservationResource;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;

public interface ReservationResourceRepository extends JpaRepository<ReservationResource, Long> {

    /**
     * Sum of quantities reserved for a resource during overlapping APPROVED reservations for a lab.
     */
    @Query("""
        SELECT COALESCE(SUM(rr.quantityRequested), 0)
        FROM ReservationResource rr
        JOIN rr.reservation r
        WHERE r.lab.labId = :labId
          AND rr.resource.resourceId = :resourceId
          AND r.status = 'APPROVED'
          AND :newStart < r.endDatetime
          AND :newEnd   > r.startDatetime
    """)
    int sumReservedQuantityForOverlaps(
            @Param("labId") Long labId,
            @Param("resourceId") Long resourceId,
            @Param("newStart") LocalDateTime newStart,
            @Param("newEnd") LocalDateTime newEnd
    );
}
