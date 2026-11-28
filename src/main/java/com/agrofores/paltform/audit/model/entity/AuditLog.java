package com.agrofores.paltform.audit.model.entity;

import com.agrofores.paltform.user.model.entity.User;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "audit_logs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;


    private String username;

    @Enumerated(EnumType.STRING)
    private AuditModule module;

    @Enumerated(EnumType.STRING)
    private AuditAction action;

    private String entityId;

    private String entityType;

    @Column(length = 1000)
    private String description;

    private String endpoint;

    private String method;

    private String ipAddress;

    @Column(length = 1000)
    private String userAgent;

    @Enumerated(EnumType.STRING)
    private AuditStatus status;

    private LocalDateTime createdAt;
    @ManyToOne(fetch = FetchType.LAZY)
    private User user;
}
