import { api } from './api.js';

document.addEventListener('DOMContentLoaded', () => {
    const loginForm = document.getElementById('login-form');
    const registerForm = document.getElementById('register-form');
    const loginError = document.getElementById('login-error');
    const registerError = document.getElementById('register-error');
    const registerRoleSelect = document.getElementById('register-role');
    const doctorFields = document.getElementById('doctor-fields');
    const patientFields = document.getElementById('patient-fields');

    // Handle role-specific fields
    if (registerRoleSelect) {
        registerRoleSelect.addEventListener('change', (e) => {
            if (e.target.value === 'DOCTOR') {
                doctorFields.style.display = 'block';
                patientFields.style.display = 'none';
            } else {
                doctorFields.style.display = 'none';
                patientFields.style.display = 'block';
            }
        });
    }

    if (loginForm) {
        loginForm.addEventListener('submit', async (e) => {
            e.preventDefault();
            loginError.textContent = '';
            const formData = new FormData(loginForm);
            const credentials = Object.fromEntries(formData.entries());
            try {
                await api.login(credentials);
                window.location.href = 'dashboard.html';
            } catch (error) {
                loginError.textContent = error.message;
            }
        });
    }

    if (registerForm) {
        registerForm.addEventListener('submit', async (e) => {
            e.preventDefault();
            registerError.textContent = '';
            const formData = new FormData(registerForm);
            const userData = Object.fromEntries(formData.entries());
            try {
                await api.register(userData);
                alert('Registration successful! You can now log in.');
                window.location.href = 'login.html';
            } catch (error) {
                registerError.textContent = error.message;
            }
        });
    }
});