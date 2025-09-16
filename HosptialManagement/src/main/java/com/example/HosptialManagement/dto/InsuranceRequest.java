package com.example.HosptialManagement.dto;

import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

@Getter
@Setter
public class InsuranceRequest {
    private String policyNumber;
    private LocalDate validUntil;
}
