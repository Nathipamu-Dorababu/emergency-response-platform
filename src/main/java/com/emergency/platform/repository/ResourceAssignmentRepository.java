package com.emergency.platform.repository;

import com.emergency.platform.entity.ResourceAssignment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ResourceAssignmentRepository
        extends JpaRepository<ResourceAssignment, Long> {

    List<ResourceAssignment> findByIncidentId(Long incidentId);

    List<ResourceAssignment> findByResourceId(Long resourceId);

}