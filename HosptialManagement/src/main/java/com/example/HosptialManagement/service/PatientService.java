package com.example.HosptialManagement.service;

import com.example.HosptialManagement.entity.Patient;
import com.example.HosptialManagement.exception.ResourceNotFoundException;
import com.example.HosptialManagement.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {

    private final PatientRepository patientRepository;

    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    public Patient findByUserId(Long userId) {
        return patientRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found."));
    }

    public List<Patient> findAll() {
        return patientRepository.findAll();
    }
}
