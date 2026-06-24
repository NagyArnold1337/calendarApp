package com.nagyarnold.calendarApp.domain.dto;

import com.nagyarnold.calendarApp.common.enums.LeaveRequestStatus;
import jakarta.persistence.Enumerated;

import java.time.LocalDateTime;

public class LeaveRequestDTO {
    private Integer teamMemberId;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private String reason;
    private  LeaveRequestStatus status;

    public Integer getTeamMemberId() {
        return teamMemberId;
    }

    public void setTeamMemberId(Integer teamMemberId) {
        this.teamMemberId = teamMemberId;
    }

    public LocalDateTime getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDateTime startDate) {
        this.startDate = startDate;
    }

    public LocalDateTime getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDateTime endDate) {
        this.endDate = endDate;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }
}
