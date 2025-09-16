package com.example.HosptialManagement.repository;


import com.example.HosptialManagement.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    // Custom finder methods, e.g., to find appointments for a specific patient or doctor
    java.util.List<Appointment> findByPatientId(Long patientId);
    java.util.List<Appointment> findByDoctorId(Long doctorId);
}
