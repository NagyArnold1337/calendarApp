package com.nagyarnold.calendarApp.controllers;

import com.nagyarnold.calendarApp.domain.entity.OnCallRotation;
import com.nagyarnold.calendarApp.domain.entity.TeamMember;
import com.nagyarnold.calendarApp.repositories.OnCallRotationRepository;
import com.nagyarnold.calendarApp.repositories.TeamMemberRepository;
import com.nagyarnold.calendarApp.services.OnCallRotationService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping(path="/oncallrotation")
public class OnCallRotationController {
    private OnCallRotationService onCallRotationService;
    private TeamMemberRepository teamMemberRepository;

    public OnCallRotationController(OnCallRotationService onCallRotationService, TeamMemberRepository teamMemberRepository) {
        this.onCallRotationService = onCallRotationService;
        this.teamMemberRepository = teamMemberRepository;
    }

    @GetMapping(path="/all")
    public List<OnCallRotation> listAllOnCallRotation(){
        return onCallRotationService.listOnCallRotations();
    }
}
