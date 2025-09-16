package com.example.HosptialManagement.service;


import com.example.HosptialManagement.dto.RegisterRequest;
import com.example.HosptialManagement.entity.Doctor;
import com.example.HosptialManagement.entity.Patient;
import com.example.HosptialManagement.entity.Role;
import com.example.HosptialManagement.entity.User;
import com.example.HosptialManagement.repository.DoctorRepository;
import com.example.HosptialManagement.repository.PatientRepository;
import com.example.HosptialManagement.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository, PatientRepository patientRepository, DoctorRepository doctorRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.patientRepository = patientRepository;
        this.doctorRepository = doctorRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public void register(RegisterRequest request) {
        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
            throw new IllegalArgumentException("Username already exists.");
        }

        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.valueOf(request.getRole().toUpperCase()));

        userRepository.save(user);

        if (user.getRole() == Role.PATIENT) {
            Patient patient = new Patient();
            patient.setName(request.getName());
            patient.setUser(user);
            patientRepository.save(patient);
        } else if (user.getRole() == Role.DOCTOR) {
            Doctor doctor = new Doctor();
            doctor.setName(request.getName());
            doctor.setEmail(request.getEmail());
            doctor.setSpecialization(request.getSpecialization());
            doctor.setUser(user);
            doctorRepository.save(doctor);
        }
    }

    public List<User> findAllUsers() {
        return userRepository.findAll();
    }
}