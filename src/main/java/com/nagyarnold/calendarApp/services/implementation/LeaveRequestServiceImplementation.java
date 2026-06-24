package com.nagyarnold.calendarApp.services.implementation;

import com.nagyarnold.calendarApp.common.enums.LeaveRequestStatus;
import com.nagyarnold.calendarApp.domain.dto.LeaveRequestDTO;
import com.nagyarnold.calendarApp.domain.entity.LeaveRequest;
import com.nagyarnold.calendarApp.domain.entity.TeamMember;
import com.nagyarnold.calendarApp.repositories.LeaveRequestRepository;
import com.nagyarnold.calendarApp.repositories.TeamMemberRepository;
import com.nagyarnold.calendarApp.services.LeaveRequestService;
import org.springframework.cglib.core.Local;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

import static com.nagyarnold.calendarApp.common.enums.LeaveRequestStatus.APPROVED;
import static com.nagyarnold.calendarApp.common.enums.LeaveRequestStatus.PENDING;

@Service
public class LeaveRequestServiceImplementation implements LeaveRequestService {
    private LeaveRequestRepository leaveRequestRepository;
    private TeamMemberRepository teamMemberRepository;

    public LeaveRequestServiceImplementation(LeaveRequestRepository leaveRequestRepository, TeamMemberRepository teamMemberRepository) {
        this.leaveRequestRepository = leaveRequestRepository;
        this.teamMemberRepository = teamMemberRepository;
    }

    @Override
    public Boolean createLeaveRequest(LeaveRequestDTO leaveRequestDTO) {
        TeamMember member =
                teamMemberRepository.findById(leaveRequestDTO.getTeamMemberId())
                        .orElseThrow(() ->
                                new RuntimeException("Team member not found"));

        if(hasOverlap(leaveRequestDTO, leaveRequestDTO.getTeamMemberId())){
            throw new RuntimeException("Create Leave Request conflict exception");
        }

        //Missing mapper
        LeaveRequest request = new LeaveRequest();
        request.setTeamMember(member);
        request.setStartDate(leaveRequestDTO.getStartDate());
        request.setEndDate(leaveRequestDTO.getEndDate());
        request.setReason(leaveRequestDTO.getReason());

        //Random numbers for randomize the status
        Random random = new Random();
        LeaveRequestStatus status = PENDING;
        Integer randomInt = random.nextInt(10);
        if(randomInt >= 5) {
            status = APPROVED;
        }
            request.setStatus(status);  //Approve default status false

        leaveRequestRepository.save(request);
        return true;
    }

    @Override
    public List<LeaveRequest> listLeaveRequest() {
        return leaveRequestRepository.findAll();
    }

    @Override
    public List<LeaveRequest> listApprovedLeaveRequest() {
        return leaveRequestRepository.findAllByStatus(LeaveRequestStatus.APPROVED);
    }

    @Override
    public List<LeaveRequest> listLeaveRequestByTeamMemberId(Integer teamMemberId) {
        return leaveRequestRepository.findByTeamMemberId(teamMemberId);
    }

    /*
    *   hasOverlap function is check two date interval for prevent the overlapping
    * */
    private Boolean hasOverlap(LeaveRequestDTO leaveRequestDTO, Integer teamMemberId) {

        Boolean conflict = false;

        List<LeaveRequest> leaveRequestList = listLeaveRequestByTeamMemberId(teamMemberId);

        LocalDateTime newStartDate = leaveRequestDTO.getStartDate();
        LocalDateTime newEndDate = leaveRequestDTO.getEndDate();

        for (LeaveRequest req : leaveRequestList) {

            if (!newStartDate.isAfter(req.getEndDate()) &&
                    !newEndDate.isBefore(req.getStartDate())) {

                conflict = true;
                break;
            }
        }

        return conflict;
    }
}
