package com.nagyarnold.calendarApp.domain.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class OnCallRotation {
    @Id
    @GeneratedValue
    private Integer id;
    @ManyToOne
    @JoinColumn(name = "TEAM_MEMBER_ID")
    private TeamMember teamMember;
    private LocalDateTime startDate;
    private LocalDateTime endDate;

    public OnCallRotation() {
    }

    public OnCallRotation(Integer id, TeamMember teamMember, LocalDateTime startDate, LocalDateTime endDate) {
        this.id = id;
        this.teamMember = teamMember;
        this.startDate = startDate;
        this.endDate = endDate;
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
}
