package com.emergency.platform.repository;

import com.emergency.platform.entity.TeamAssignment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TeamAssignmentRepository
        extends JpaRepository<TeamAssignment, Long> {

    List<TeamAssignment> findByIncidentId(Long incidentId);

    List<TeamAssignment> findByTeamId(Long teamId);

}