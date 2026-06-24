package com.nagyarnold.calendarApp.repositories;

import com.nagyarnold.calendarApp.domain.entity.LeaveRequest;
import com.nagyarnold.calendarApp.domain.entity.TeamMember;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TeamMemberRepository extends JpaRepository<TeamMember, Integer> {
}
