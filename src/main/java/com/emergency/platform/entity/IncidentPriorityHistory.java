
package com.emergency.platform.entity;

import com.emergency.platform.enums.IncidentPriority;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "incident_priority_history")
public class IncidentPriorityHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "incident_id", nullable = false)
    private Incident incident;

    @Enumerated(EnumType.STRING)
    @Column(name = "previous_priority", length = 20)
    private IncidentPriority previousPriority;

    @Enumerated(EnumType.STRING)
    @Column(name = "new_priority", nullable = false, length = 20)
    private IncidentPriority newPriority;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "changed_by", nullable = false)
    private User changedBy;

    @Column(length = 500)
    private String reason;

    @Column(name = "changed_at", insertable = false, updatable = false)
    private LocalDateTime changedAt;

    public IncidentPriorityHistory() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Incident getIncident() {
        return incident;
    }

    public void setIncident(Incident incident) {
        this.incident = incident;
    }

    public IncidentPriority getPreviousPriority() {
        return previousPriority;
    }

    public void setPreviousPriority(IncidentPriority previousPriority) {
        this.previousPriority = previousPriority;
    }

    public IncidentPriority getNewPriority() {
        return newPriority;
    }

    public void setNewPriority(IncidentPriority newPriority) {
        this.newPriority = newPriority;
    }

    public User getChangedBy() {
        return changedBy;
    }

    public void setChangedBy(User changedBy) {
        this.changedBy = changedBy;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public LocalDateTime getChangedAt() {
        return changedAt;
    }
}
