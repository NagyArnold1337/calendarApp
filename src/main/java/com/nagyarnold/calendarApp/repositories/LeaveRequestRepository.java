package com.nagyarnold.calendarApp.repositories;

import com.nagyarnold.calendarApp.common.enums.LeaveRequestStatus;
import com.nagyarnold.calendarApp.domain.entity.LeaveRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface LeaveRequestRepository extends JpaRepository<LeaveRequest, Integer> {

    //list all Leave Request filtering by approve status
    List<LeaveRequest> findAllByStatus(LeaveRequestStatus leaveRequestStatus);

    //list all Leave Request by Team Member Id
    List<LeaveRequest> findByTeamMemberId(Integer teamMemberId);

}
