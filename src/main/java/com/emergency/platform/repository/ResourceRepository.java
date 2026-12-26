package com.emergency.platform.repository;

import com.emergency.platform.entity.Resource;
import com.emergency.platform.enums.ResourceStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ResourceRepository
        extends JpaRepository<Resource, Long> {

    List<Resource> findByAvailabilityStatus(ResourceStatus availabilityStatus);

}