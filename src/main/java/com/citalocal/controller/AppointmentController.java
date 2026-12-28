package com.citalocal.controller;

import com.citalocal.dto.AppointmentRequest;
import com.citalocal.dto.AppointmentResponse;
import com.citalocal.services.AppointmentService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
public class AppointmentController {

    private final AppointmentService appointmentService;

    public AppointmentController (AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    @PostMapping("/appointment/create")
    public AppointmentResponse createOne (@Valid @RequestBody AppointmentRequest request) {
        return appointmentService.createOne(request);
    }

    @GetMapping("/appointment/{id}")
    public AppointmentResponse findById(@PathVariable long id) {
        return appointmentService.findById(id);
    }

    @PutMapping("/appointment/{id}")
    public AppointmentResponse updateById (@Valid @PathVariable long id, @RequestBody AppointmentRequest request) {
        return appointmentService.updateById(id,request);
    }
}
