package com.example.HosptialManagement.controller;

import com.example.HosptialManagement.dto.InsuranceRequest;
import com.example.HosptialManagement.entity.Insurance;
import com.example.HosptialManagement.entity.User;
import com.example.HosptialManagement.service.InsuranceService;
import com.example.HosptialManagement.service.PatientService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/insurance")
public class InsuranceController {

    private final InsuranceService insuranceService;
    private final PatientService patientService;

    public InsuranceController(InsuranceService insuranceService, PatientService patientService) {
        this.insuranceService = insuranceService;
        this.patientService = patientService;
    }

    // Endpoint for a patient to manage their own insurance
    @PostMapping("/me")
    @PreAuthorize("hasRole('PATIENT')")
    public ResponseEntity<Insurance> createOrUpdateMyInsurance(@AuthenticationPrincipal User user, @RequestBody InsuranceRequest request) {
        Long patientId = patientService.findByUserId(user.getId()).getId();
        Insurance insurance = insuranceService.createOrUpdateInsurance(patientId, request);
        return ResponseEntity.ok(insurance);
    }

    @GetMapping("/me")
    @PreAuthorize("hasRole('PATIENT')")
    public ResponseEntity<Insurance> getMyInsurance(@AuthenticationPrincipal User user) {
        Long patientId = patientService.findByUserId(user.getId()).getId();
        Insurance insurance = insuranceService.findByPatientId(patientId);
        return ResponseEntity.ok(insurance);
    }

    // Endpoint for an admin to manage any patient's insurance
    @PostMapping("/{patientId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Insurance> createOrUpdateInsuranceForPatient(@PathVariable Long patientId, @RequestBody InsuranceRequest request) {
        Insurance insurance = insuranceService.createOrUpdateInsurance(patientId, request);
        return ResponseEntity.ok(insurance);
    }
}
