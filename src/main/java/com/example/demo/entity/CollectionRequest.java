package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "collection_requests")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CollectionRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "contributor_id", nullable = false)
    private SystemUser contributor;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "agent_id")
    private SystemUser agent;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "facility_id")
    private RecyclingFacility facility;

    @Column(nullable = false)
    private String address;

    private String wasteDescription;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private CollectionStatus status = CollectionStatus.PENDING;

    private LocalDateTime requestedAt;

    private LocalDateTime collectedAt;

    private boolean inspectionRequested;

    private boolean approved;

    @OneToMany(mappedBy = "collectionRequest", cascade = CascadeType.ALL)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private List<RecyclableItem> items;

    @PrePersist
    public void prePersist() {
        requestedAt = LocalDateTime.now();
    }
}
