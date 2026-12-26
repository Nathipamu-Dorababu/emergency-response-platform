package com.emergency.platform.repository;

import com.emergency.platform.entity.IncidentPriorityHistory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IncidentPriorityHistoryRepository
        extends JpaRepository<IncidentPriorityHistory, Long> {

    List<IncidentPriorityHistory> findByIncidentId(Long incidentId);

}