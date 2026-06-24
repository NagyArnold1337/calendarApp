package com.nagyarnold.calendarApp.services;

import com.nagyarnold.calendarApp.domain.dto.LeaveRequestDTO;
import com.nagyarnold.calendarApp.domain.entity.LeaveRequest;

import java.util.List;

public interface LeaveRequestService {
    Boolean createLeaveRequest(LeaveRequestDTO leaveRequestDTO);
    List<LeaveRequest> listLeaveRequest();
    List<LeaveRequest> listApprovedLeaveRequest();
    List<LeaveRequest> listLeaveRequestByTeamMemberId(Integer teamMemberId);

}
