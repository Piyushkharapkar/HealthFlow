import { api } from './api.js';

document.addEventListener('DOMContentLoaded', async () => {
    const profileName = document.getElementById('profile-name');
    const profileUsername = document.getElementById('profile-username');
    const profileRole = document.getElementById('profile-role');
    const logoutBtn = document.getElementById('logout-btn');

    try {
        const userProfile = await api.getPatientProfile();
        
        profileName.textContent = userProfile.name;
        profileUsername.textContent = userProfile.user.username;
        profileRole.textContent = userProfile.user.role;
    } catch (error) {
        console.error('Dashboard error:', error);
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