package com.example.HosptialManagement.repository;

import com.example.HosptialManagement.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor, Long> {
    Optional<Doctor> findByEmail(String email);
    java.util.List<Doctor> findBySpecialization(String specialization);
}
