package com.nagyarnold.calendarApp.services.implementation;

import com.nagyarnold.calendarApp.domain.entity.OnCallRotation;
import com.nagyarnold.calendarApp.domain.entity.TeamMember;
import com.nagyarnold.calendarApp.repositories.OnCallRotationRepository;
import com.nagyarnold.calendarApp.services.OnCallRotationService;
import com.nagyarnold.calendarApp.services.TeamMemberService;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.io.Console;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OnCallRotationServiceImplementation implements OnCallRotationService {
    private OnCallRotationRepository onCallRotationRepository;
    private TeamMemberService teamMemberService;

    public OnCallRotationServiceImplementation(OnCallRotationRepository onCallRotationRepository, TeamMemberService teamMemberService) {
        this.onCallRotationRepository = onCallRotationRepository;
        this.teamMemberService = teamMemberService;
    }

    @Override
    public List<OnCallRotation> listOnCallRotations() {
        return onCallRotationRepository.findAll();
    }

    @Override
    public Long OnCallRotationsCount() {
        return onCallRotationRepository.count();
    }

    @Override
    public OnCallRotation createOnCallRotation(OnCallRotation onCallRotation) {
        return onCallRotationRepository.save(onCallRotation);
    }

    /*
    *   Generate On Call data for every team members for 2 weeks
    * */
    @Override
    public void randomOnCallRotations() {
        if(OnCallRotationsCount() == 0){
            List<TeamMember> teamMemberList = teamMemberService.listTeamMembers();
            Integer registeredTeamMember = teamMemberList.size();
            if(!registeredTeamMember.equals(0)){
                LocalDateTime startOfWeek =
                        LocalDate.now()
                                .with(DayOfWeek.MONDAY)
                                .atStartOfDay();
                for(Integer i = 0; i < 2; i++) {
                    for (TeamMember member : teamMemberList) {
                        OnCallRotation onCallRotation = new OnCallRotation();
                        onCallRotation.setStartDate(startOfWeek);
                        startOfWeek = startOfWeek.plusDays(6);
                        startOfWeek = startOfWeek.withHour(23);
                        startOfWeek = startOfWeek.withMinute(59);
                        startOfWeek = startOfWeek.withSecond(59);
                        onCallRotation.setEndDate(startOfWeek);
                        startOfWeek = startOfWeek.plusDays(1);
                        startOfWeek = startOfWeek.withHour(0);
                        startOfWeek = startOfWeek.withMinute(0);
                        startOfWeek = startOfWeek.withSecond(0);
                        onCallRotation.setTeamMember(member);
                        createOnCallRotation(onCallRotation);
                    }
                }
            }
        }
    }
}
