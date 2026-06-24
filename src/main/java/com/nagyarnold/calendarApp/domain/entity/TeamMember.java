package com.nagyarnold.calendarApp.domain.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class TeamMember {
    @Id
    @GeneratedValue
    Integer id;
    private String name;

    public TeamMember(){}

    public TeamMember(Integer id, String Name) {
        this.id = id;
        this.name = Name;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
