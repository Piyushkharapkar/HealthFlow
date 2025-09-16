package com.example.HosptialManagement.service;


import com.example.HosptialManagement.dto.AppointmentRequest;
import com.example.HosptialManagement.entity.Appointment;
import com.example.HosptialManagement.entity.Doctor;
import com.example.HosptialManagement.entity.Patient;
import com.example.HosptialManagement.repository.AppointmentRepository;
import com.example.HosptialManagement.repository.DoctorRepository;
import com.example.HosptialManagement.repository.PatientRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;

    public AppointmentService(AppointmentRepository appointmentRepository, DoctorRepository doctorRepository, PatientRepository patientRepository) {
        this.appointmentRepository = appointmentRepository;
        this.doctorRepository = doctorRepository;
        this.patientRepository = patientRepository;
    }

    @Transactional
    public Appointment bookAppointment(Long patientUserId, AppointmentRequest request) {
        // Find the patient based on their user ID
        Patient patient = patientRepository.findByUserId(patientUserId)
                .orElseThrow(() -> new IllegalArgumentException("Patient not found."));

        // Find the doctor
        Doctor doctor = doctorRepository.findById(request.getDoctorId())
                .orElseThrow(() -> new IllegalArgumentException("Doctor not found."));

        // Simple validation check: Ensure doctor is available at the requested time (a more complex system would handle conflicts)
        // For now, we'll assume availability.

        Appointment appointment = new Appointment();
        appointment.setAppointmentTime(request.getAppointmentTime());
        appointment.setReason(request.getReason());
        appointment.setStatus("PENDING");
        appointment.setPatient(patient);
        appointment.setDoctor(doctor);

        return appointmentRepository.save(appointment);
    }
}