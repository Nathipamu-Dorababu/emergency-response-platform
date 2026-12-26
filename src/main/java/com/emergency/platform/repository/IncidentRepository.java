package com.emergency.platform.repository;

import com.emergency.platform.entity.Incident;
import com.emergency.platform.enums.IncidentPriority;
import com.emergency.platform.enums.IncidentStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IncidentRepository extends JpaRepository<Incident, Long> {

    List<Incident> findByStatus(IncidentStatus status);

    List<Incident> findByPriority(IncidentPriority priority);

    List<Incident> findByStatusAndPriority(
            IncidentStatus status,
            IncidentPriority priority
    );
}