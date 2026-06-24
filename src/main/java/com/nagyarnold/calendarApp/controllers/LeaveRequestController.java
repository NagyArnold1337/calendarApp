package com.nagyarnold.calendarApp.controllers;

import com.nagyarnold.calendarApp.domain.dto.LeaveRequestDTO;
import com.nagyarnold.calendarApp.domain.entity.LeaveRequest;
import com.nagyarnold.calendarApp.services.LeaveRequestService;
import com.nagyarnold.calendarApp.services.TeamMemberService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping(path="/leaverequest")
public class LeaveRequestController {
    private LeaveRequestService leaveRequestService;

    public LeaveRequestController(LeaveRequestService leaveRequestService) {
        this.leaveRequestService = leaveRequestService;
    }

    @GetMapping(path="/all")
    public List<LeaveRequest> getAllLeaveRequest(){
        List<LeaveRequest> allLeaveRequest = leaveRequestService.listLeaveRequest();
        return allLeaveRequest;
    }

    @GetMapping(path="/allapproved")
    public List<LeaveRequest> getAllLeaveRequestWhichApproved(){
        List<LeaveRequest> allLeaveRequest = leaveRequestService.listApprovedLeaveRequest();
        return allLeaveRequest;
    }

    @PutMapping(path="/create")
    public ResponseEntity<LeaveRequestDTO> createLeaveRequest(@RequestBody LeaveRequestDTO leaveRequestDTO){
        Boolean successCreate = leaveRequestService.createLeaveRequest(leaveRequestDTO);
        return new ResponseEntity<LeaveRequestDTO>(leaveRequestDTO, HttpStatus.OK);
    }

    @GetMapping(path = "/allbyid/{teamMemberId}")
    public List<LeaveRequest> listLeaveRequestById(@PathVariable Integer teamMemberId){
        List<LeaveRequest> allLeaveRequestById = leaveRequestService.listLeaveRequestByTeamMemberId(teamMemberId);
        return allLeaveRequestById;
    }
}
