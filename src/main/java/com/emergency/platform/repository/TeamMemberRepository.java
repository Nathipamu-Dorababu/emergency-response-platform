package com.emergency.platform.repository;

import com.emergency.platform.entity.TeamMember;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TeamMemberRepository
        extends JpaRepository<TeamMember, Long> {

}