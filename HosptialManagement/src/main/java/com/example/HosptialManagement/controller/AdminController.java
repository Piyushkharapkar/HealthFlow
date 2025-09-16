package com.example.HosptialManagement.controller;

import com.example.HosptialManagement.entity.User;
import com.example.HosptialManagement.service.AuthService;
import com.example.HosptialManagement.service.PatientService;
import com.example.HosptialManagement.service.DoctorService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    private final AuthService authService;
    private final PatientService patientService;
    private final DoctorService doctorService;

    public AdminController(AuthService authService, PatientService patientService, DoctorService doctorService) {
        this.authService = authService;
        this.patientService = patientService;
        this.doctorService = doctorService;
    }

    // Example: Get all users in the system (requires ADMIN role)
    @GetMapping("/users")
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(authService.findAllUsers());
    }

    // Example: Create a new user (requires ADMIN role)
    // @PostMapping("/users")
    // public ResponseEntity<?> createNewUser(@RequestBody User user) {
    //    authService.createNewUser(user);
    //    return ResponseEntity.ok("User created successfully!");
    // }

    // Example: View all patients
    @GetMapping("/patients")
    public ResponseEntity<?> getAllPatients() {
        return ResponseEntity.ok(patientService.findAll());
    }

    // Example: View all doctors
    @GetMapping("/doctors")
    public ResponseEntity<?> getAllDoctors() {
        return ResponseEntity.ok(doctorService.findAll());
    }
}
