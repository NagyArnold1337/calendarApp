package com.nagyarnold.calendarApp.controllers;

import com.nagyarnold.calendarApp.domain.entity.TeamMember;
import com.nagyarnold.calendarApp.services.TeamMemberService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping(path="teammember")
public class TeamMemberController {
    private final TeamMemberService teamMemberService;

    public TeamMemberController(TeamMemberService teamMemberService) {
        this.teamMemberService = teamMemberService;
    }

    @GetMapping(path="/all")
    public List<TeamMember> getAllTeamMember(){
        List<TeamMember> allTeamMember = teamMemberService.listTeamMembers();
        return allTeamMember;
    }

    @PutMapping(path="/create")
    public ResponseEntity<TeamMember> createTeamMember(@RequestBody TeamMember teamMember){
        TeamMember newTeamMember = teamMember;
        teamMemberService.addTeamMember(newTeamMember);
        return new ResponseEntity<TeamMember>(newTeamMember, HttpStatus.CREATED);
    }
}
