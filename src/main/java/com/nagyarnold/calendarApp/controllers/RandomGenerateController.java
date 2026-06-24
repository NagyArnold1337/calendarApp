package com.nagyarnold.calendarApp.controllers;

import com.nagyarnold.calendarApp.services.OnCallRotationService;
import com.nagyarnold.calendarApp.services.TeamMemberService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.http.HttpResponse;

@RestController
public class RandomGenerateController {
    private TeamMemberService teamMemberService;
    private OnCallRotationService onCallRotationService;

    public RandomGenerateController(TeamMemberService teamMemberService, OnCallRotationService onCallRotationService) {
        this.teamMemberService = teamMemberService;
        this.onCallRotationService = onCallRotationService;
    }

    @PostMapping("/randomgenerate")
    public ResponseEntity<String> generateRandom() {

        teamMemberService.randomTeamMembers();
        onCallRotationService.randomOnCallRotations();;

        return ResponseEntity.ok("Random generation completed");
    }
}
