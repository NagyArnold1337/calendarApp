package com.nagyarnold.calendarApp.domain.entity;

import com.nagyarnold.calendarApp.common.enums.LeaveRequestStatus;
import jakarta.persistence.*;
import org.springframework.boot.context.properties.bind.DefaultValue;

import java.time.LocalDateTime;

@Entity
public class LeaveRequest {
    @Id
    @GeneratedValue
    Integer id;

    @ManyToOne
    @JoinColumn(name = "TEAM_MEMBER_ID")
    private TeamMember teamMember;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private String reason;
    @Enumerated(EnumType.STRING)
    private LeaveRequestStatus status;

    public LeaveRequest(){}

    public LeaveRequest(Integer id, TeamMember teamMember, LocalDateTime startDate, LocalDateTime endDate, String reason, LeaveRequestStatus status) {
        this.id = id;
        this.teamMember = teamMember;
        this.startDate = startDate;
        this.endDate = endDate;
        this.reason = reason;
        this.status = status;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public TeamMember getTeamMember() {
        return teamMember;
    }

    public void setTeamMember(TeamMember teamMember) {
        this.teamMember = teamMember;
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

    public LeaveRequestStatus getStatus() {
        return status;
    }

    public void setStatus(LeaveRequestStatus status) {
        this.status = status;
    }
}
