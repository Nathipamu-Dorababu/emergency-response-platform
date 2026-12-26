package com.emergency.platform.repository;

import com.emergency.platform.entity.IncidentProgressNote;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IncidentProgressNoteRepository
        extends JpaRepository<IncidentProgressNote, Long> {

    List<IncidentProgressNote> findByIncidentId(Long incidentId);

}