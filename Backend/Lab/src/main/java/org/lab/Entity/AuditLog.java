package org.lab.Entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "audit_logs")
public class AuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long auditId;

    @ManyToOne(optional = false)
    @JoinColumn(name = "actor_user_id")
    private User actorUser;

    @Column(nullable = false)
    private String actionType;   // CREATE_RESERVATION, APPROVE_RESERVATION, etc.

    @Column(nullable = false)
    private String entityType;   // LAB, RESOURCE, RESERVATION, etc.

    @Column(nullable = false)
    private Long entityId;

    @Column(nullable = false)
    private LocalDateTime timestamp;

    @Column(columnDefinition = "TEXT")
    private String details;

    @PrePersist
    void onCreate() {
        timestamp = LocalDateTime.now();
    }

    // getters/setters
}
