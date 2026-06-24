package com.nagyarnold.calendarApp.services;

import com.nagyarnold.calendarApp.domain.entity.OnCallRotation;

import java.util.List;

public interface OnCallRotationService {
    List<OnCallRotation> listOnCallRotations();
    Long OnCallRotationsCount();
    OnCallRotation createOnCallRotation(OnCallRotation onCallRotation);
    void randomOnCallRotations();
}
