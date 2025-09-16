package com.example.HosptialManagement.dto;


import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
public class AppointmentRequest {
    private LocalDateTime appointmentTime;
    private String reason;
    private Long doctorId;
}