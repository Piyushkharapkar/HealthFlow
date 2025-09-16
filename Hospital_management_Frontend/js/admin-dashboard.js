import { api } from './api.js';

document.addEventListener('DOMContentLoaded', async () => {
    const usersList = document.getElementById('users-list');
    const patientsList = document.getElementById('patients-list');
    const doctorsList = document.getElementById('doctors-list');
    const logoutBtn = document.getElementById('logout-btn');

    try {
        const users = await api.getAllUsers();
        users.forEach(user => {
            const row = document.createElement('tr');
            row.innerHTML = `<td>${user.id}</td><td>${user.username}</td><td>${user.role}</td>`;
            usersList.appendChild(row);
        });

        const patients = await api.getAllPatients();
        patients.forEach(patient => {
            const row = document.createElement('tr');
            row.innerHTML = `<td>${patient.id}</td><td>${patient.name}</td><td>${patient.gender}</td><td>${patient.email}</td>`;
            patientsList.appendChild(row);
        });
        
        const doctors = await api.getAllDoctors();
        doctors.forEach(doctor => {
            const row = document.createElement('tr');
            row.innerHTML = `<td>${doctor.id}</td><td>${doctor.name}</td><td>${doctor.specialization}</td><td>${doctor.email}</td>`;
            doctorsList.appendChild(row);
        });
        
    } catch (error) {
        console.error('Failed to load admin dashboard:', error);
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