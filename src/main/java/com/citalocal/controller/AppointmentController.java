package com.citalocal.controller;

import com.citalocal.dto.AppointmentRequest;
import com.citalocal.dto.AppointmentResponse;
import com.citalocal.services.AppointmentService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

public class AppointmentController {

    private final AppointmentService appointmentService;

    public AppointmentController (AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    @PostMapping("/appointment/create")
    public AppointmentResponse createOne (@RequestBody AppointmentRequest request) {
        return appointmentService.createOne(request);
    }
}
