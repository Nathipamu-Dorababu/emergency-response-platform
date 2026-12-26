package com.emergency.platform.repository;

import com.emergency.platform.entity.HospitalCoordinationHistory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HospitalCoordinationHistoryRepository
        extends JpaRepository<HospitalCoordinationHistory, Long> {

}