package com.nagyarnold.calendarApp.services;

import com.nagyarnold.calendarApp.domain.dto.TeamMemberDTO;
import com.nagyarnold.calendarApp.domain.entity.LeaveRequest;
import com.nagyarnold.calendarApp.domain.entity.TeamMember;

import java.util.List;

public interface TeamMemberService {
    List<TeamMember> listTeamMembers();
    void addTeamMember(TeamMember teamMember);
    void randomTeamMembers();
}
