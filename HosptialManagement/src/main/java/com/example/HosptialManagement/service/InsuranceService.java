package com.example.HosptialManagement.service;

import com.example.HosptialManagement.dto.InsuranceRequest;
import com.example.HosptialManagement.entity.Insurance;
import com.example.HosptialManagement.entity.Patient;
import com.example.HosptialManagement.exception.ResourceNotFoundException;
import com.example.HosptialManagement.repository.InsuranceRepository;
import com.example.HosptialManagement.repository.PatientRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Optional;

@Service
public class InsuranceService {

    private final InsuranceRepository insuranceRepository;
    private final PatientRepository patientRepository;

    public InsuranceService(InsuranceRepository insuranceRepository, PatientRepository patientRepository) {
        this.insuranceRepository = insuranceRepository;
        this.patientRepository = patientRepository;
    }

    @Transactional
    public Insurance createOrUpdateInsurance(Long patientId, InsuranceRequest request) {
        Optional<Patient> patientOptional = patientRepository.findById(patientId);
        if (patientOptional.isEmpty()) {
            throw new ResourceNotFoundException("Patient not found with ID: " + patientId);
        }

        Patient patient = patientOptional.get();

        Optional<Insurance> existingInsurance = insuranceRepository.findByPatientId(patientId);
        Insurance insurance;
        if (existingInsurance.isPresent()) {
            insurance = existingInsurance.get();
        } else {
            insurance = new Insurance();
            insurance.setPatient(patient);
        }

        insurance.setPolicyNumber(request.getPolicyNumber());
        insurance.setValidUntil(request.getValidUntil());

        return insuranceRepository.save(insurance);
    }

    public Insurance findByPatientId(Long patientId) {
        return insuranceRepository.findByPatientId(patientId)
                .orElseThrow(() -> new ResourceNotFoundException("Insurance not found for patient ID: " + patientId));
    }
}
