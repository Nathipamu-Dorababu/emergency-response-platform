package com.emergency.platform.repository;

import com.emergency.platform.entity.ResponseTeam;
import com.emergency.platform.enums.TeamStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ResponseTeamRepository
        extends JpaRepository<ResponseTeam, Long> {

    List<ResponseTeam> findByActive(boolean active);

}