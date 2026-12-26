package com.emergency.platform.repository;

import com.emergency.platform.entity.IncidentNumberSequence;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IncidentNumberSequenceRepository
        extends JpaRepository<IncidentNumberSequence, Integer> {

}