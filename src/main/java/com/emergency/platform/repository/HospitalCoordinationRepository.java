package com.emergency.platform.repository;

import com.emergency.platform.entity.HospitalCoordination;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HospitalCoordinationRepository
        extends JpaRepository<HospitalCoordination, Long> {

    List<HospitalCoordination> findByIncidentId(Long incidentId);

    List<HospitalCoordination> findByHospitalId(Long hospitalId);

}