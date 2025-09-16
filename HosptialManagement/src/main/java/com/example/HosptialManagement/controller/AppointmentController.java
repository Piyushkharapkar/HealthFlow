package com.example.HosptialManagement.controller;


import com.example.HosptialManagement.dto.AppointmentRequest;
import com.example.HosptialManagement.entity.Appointment;
import com.example.HosptialManagement.entity.User;
import com.example.HosptialManagement.service.AppointmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    private final AppointmentService appointmentService;

    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    @PostMapping
    @PreAuthorize("hasRole('PATIENT')")
    public ResponseEntity<Appointment> bookAppointment(@AuthenticationPrincipal User user, @RequestBody AppointmentRequest request) {
        try {
            Appointment newAppointment = appointmentService.bookAppointment(user.getId(), request);
            return ResponseEntity.ok(newAppointment);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(null);
        }
    }
}
