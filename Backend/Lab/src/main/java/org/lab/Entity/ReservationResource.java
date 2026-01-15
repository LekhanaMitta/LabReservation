package org.lab.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "reservation_resources")
public class ReservationResource {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long reservationResourceId;

    @ManyToOne(optional = false)
    @JoinColumn(name = "reservation_id")
    private Reservation reservation;

    @ManyToOne(optional = false)
    @JoinColumn(name = "resource_id")
    private Resource resource;

    @Column(nullable = false)
    private Integer quantityRequested;

    // getters/setters
}
