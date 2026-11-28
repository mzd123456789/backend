package com.agrofores.paltform.agroforestry.model.entity;

import com.agrofores.paltform.location.model.entity.Location;
import com.agrofores.paltform.user.model.entity.User;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.UuidGenerator;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "agroforestry_systems")
@Getter
@Setter
public class AgroforestrySystem {

    @Id
    @GeneratedValue
    @UuidGenerator
    private UUID id;

    @Column(nullable = false, unique = true)
    private String systemCode;

    // ===================== RELATIONS =====================

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "location_id", nullable = false)
    private Location location;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    // ===================== BASIC INFO =====================

    private LocalDate collectionDate;

    private String investigator;

    private String farmName;

    // ===================== SYSTEM CHARACTERISTICS =====================

    private String systemType ;

    private String systemOrigin;

    private Boolean isNew;
    @ElementCollection
    @CollectionTable(name = "system_spatial_structures", joinColumns = @JoinColumn(name = "system_id"))
    @Column(name = "structure")
    private List<String> spatialStructure = new ArrayList<>();

    private String sustainabilityLevel;

    private String replicationInterest;

    @ElementCollection
    @CollectionTable(name = "system_innovations", joinColumns = @JoinColumn(name = "system_id"))
    @Column(name = "value")
    private List<String> innovations = new ArrayList<>();

    @ElementCollection
    @CollectionTable(name = "system_traditional_practices", joinColumns = @JoinColumn(name = "system_id"))
    @Column(name = "value")
    private List<String> traditionalPractices = new ArrayList<>();

    // ===================== ASSESSMENT =====================

    @ElementCollection
    @CollectionTable(name = "system_functions", joinColumns = @JoinColumn(name = "system_id"))
    @Column(name = "value")
    private List<String> mainFunctions = new ArrayList<>();


    @ElementCollection
    @CollectionTable(name = "system_advantages", joinColumns = @JoinColumn(name = "system_id"))
    @Column(name = "value")
    private List<String> advantages = new ArrayList<>();
    // ===================== GALORY =====================
    @OneToMany(mappedBy = "system",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    private List<SystemImage> images = new ArrayList<>();
    // ===================== STATUS =====================

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SystemStatus status = SystemStatus.DRAFT;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    // ===================== CHILD ENTITIES =====================

    @OneToMany(mappedBy = "system",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    private List<Tree> trees = new ArrayList<>();

    @OneToMany(mappedBy = "system",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    private List<AnnualCrop> annualCrops = new ArrayList<>();

    @OneToMany(mappedBy = "system",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    private List<Livestock> livestock = new ArrayList<>();

    @OneToOne(mappedBy = "system",
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            fetch = FetchType.LAZY)
    private ManagementPractice managementPractice;

    public void addImage(SystemImage image) {
        images.add(image);
        image.setSystem(this);
    }
}