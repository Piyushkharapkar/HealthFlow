import { api } from './api.js';

document.addEventListener('DOMContentLoaded', async () => {
    const profileName = document.getElementById('profile-name');
    const profileGender = document.getElementById('profile-gender');
    const profileBirthDate = document.getElementById('profile-birthDate');
    const profileBloodGroup = document.getElementById('profile-bloodGroup');
    const insurancePolicy = document.getElementById('insurance-policy');
    const insuranceValidUntil = document.getElementById('insurance-validUntil');

    try {
        const userProfile = await api.getPatientProfile();
        
        profileName.textContent = userProfile.name;
        profileGender.textContent = userProfile.gender || 'N/A';
        profileBirthDate.textContent = userProfile.birthDate || 'N/A';
        profileBloodGroup.textContent = userProfile.bloodGroup || 'N/A';

        // Check for insurance details
        const insuranceResponse = await fetch('http://localhost:8084/api/insurance/me', { method: 'GET' });
        if (insuranceResponse.ok) {
            const insurance = await insuranceResponse.json();
            insurancePolicy.textContent = insurance.policyNumber;
            insuranceValidUntil.textContent = insurance.validUntil;
        } else {
            insurancePolicy.textContent = 'No insurance found.';
            insuranceValidUntil.textContent = 'N/A';
        }

    } catch (error) {
        console.error('Error loading profile:', error);
        window.location.href = 'login.html';
    }
});