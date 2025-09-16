import { api } from './api.js';

document.addEventListener('DOMContentLoaded', async () => {
    const doctorSelect = document.getElementById('doctor-select');
    const appointmentForm = document.getElementById('appointment-form');
    const appointmentError = document.getElementById('appointment-error');

    try {
        const doctors = await api.getAllDoctors();
        doctors.forEach(doctor => {
            const option = document.createElement('option');
            option.value = doctor.id;
            option.textContent = `Dr. ${doctor.name} - ${doctor.specialization}`;
            doctorSelect.appendChild(option);
        });
    } catch (error) {
        appointmentError.textContent = 'Failed to load doctor list. Please try again.';
    }

    appointmentForm.addEventListener('submit', async (e) => {
        e.preventDefault();
        appointmentError.textContent = '';
        
        const formData = new FormData(appointmentForm);
        const appointmentDetails = Object.fromEntries(formData.entries());

        const appointmentTime = new Date(appointmentDetails.appointmentTime).toISOString();
        appointmentDetails.appointmentTime = appointmentTime;
        appointmentDetails.doctorId = parseInt(appointmentDetails.doctorId);

        try {
            const result = await api.bookAppointment(appointmentDetails);
            alert(`Appointment booked successfully! ID: ${result.id}`);
            window.location.href = 'dashboard.html';
        } catch (error) {
            appointmentError.textContent = error.message;
        }
    });
});