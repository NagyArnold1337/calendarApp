package com.nagyarnold.calendarApp.services.implementation;

import com.nagyarnold.calendarApp.domain.entity.LeaveRequest;
import com.nagyarnold.calendarApp.domain.entity.TeamMember;
import com.nagyarnold.calendarApp.repositories.TeamMemberRepository;
import com.nagyarnold.calendarApp.services.TeamMemberService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TeamMemberServiceImplementation implements TeamMemberService {
    private TeamMemberRepository teamMemberRepository;

    public TeamMemberServiceImplementation(TeamMemberRepository teamMemberRepository) {
        this.teamMemberRepository = teamMemberRepository;
    }

    @Override
    public List<TeamMember> listTeamMembers() {
        return teamMemberRepository.findAll();
    }

    @Override
    public void addTeamMember(TeamMember teamMember) {
        teamMemberRepository.save(teamMember);
    }

    /*
     *  Generate team members from a string array
     */
    @Override
    public void randomTeamMembers() {
        Long teamMemberCount = teamMemberRepository.count();
        if(teamMemberRepository.count() != 0) {
            return;
        }

        String[] names = {"Erzsi", "Magdi", "Rozi", "Géza", "Zoli", "Tomi"};

        for (String name : names) {
            TeamMember teamMember = new TeamMember();
            teamMember.setName(name);
            teamMemberRepository.save(teamMember);
        }
    }
}
