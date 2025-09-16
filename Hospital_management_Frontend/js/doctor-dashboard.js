import { api } from './api.js';

document.addEventListener('DOMContentLoaded', async () => {
    const doctorNameSpan = document.getElementById('doctor-name');
    const doctorSpecializationSpan = document.getElementById('doctor-specialization');
    const appointmentsList = document.getElementById('appointments-list');
    const logoutBtn = document.getElementById('logout-btn');

    try {
        const doctorProfile = await api.getDoctorProfile();
        doctorNameSpan.textContent = doctorProfile.name;
        doctorSpecializationSpan.textContent = doctorProfile.specialization;
        
        if (doctorProfile.appointments && doctorProfile.appointments.length > 0) {
            doctorProfile.appointments.forEach(appointment => {
                const row = document.createElement('tr');
                row.innerHTML = `
                    <td>${new Date(appointment.appointmentTime).toLocaleString()}</td>
                    <td>${appointment.patient.name}</td>
                    <td>${appointment.reason}</td>
                    <td>${appointment.status}</td>
                `;
                appointmentsList.appendChild(row);
            });
        } else {
            appointmentsList.innerHTML = '<tr><td colspan="4">No appointments found.</td></tr>';
        }

    } catch (error) {
        console.error('Failed to load doctor dashboard:', error);
        window.location.href = 'login.html';
    }
    
    logoutBtn.addEventListener('click', async () => {
        try {
            await api.logout();
            window.location.href = 'login.html';
        } catch (error) {
            alert('Logout failed.');
        }
    });
});