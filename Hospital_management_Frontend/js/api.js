const API_BASE_URL = 'http://localhost:8084/api';

export const api = {
    async register(userData) {
        try {
            const response = await fetch(`${API_BASE_URL}/auth/register`, {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify(userData)
            });
            const data = await response.text();
            if (!response.ok) {
                const errorBody = JSON.parse(data);
                throw new Error(errorBody.message || 'Registration failed');
            }
            return data;
        } catch (error) {
            console.error('Registration error:', error);
            throw error;
        }
    },

    async login(credentials) {
        try {
            const response = await fetch(`${API_BASE_URL}/auth/login`, {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify(credentials)
            });
            if (!response.ok) {
                throw new Error('Login failed. Please check your username and password.');
            }
            return 'Login successful';
        } catch (error) {
            console.error('Login error:', error);
            throw error;
        }
    },

    async getAuthenticatedUser() {
        try {
            const response = await fetch(`${API_BASE_URL}/auth/current-user`, { method: 'GET' });
            if (!response.ok) {
                throw new Error('User not authenticated.');
            }
            const data = await response.json();
            return data;
        } catch (error) {
            console.error('Failed to get authenticated user:', error);
            throw error;
        }
    },

    async logout() {
        try {
            const response = await fetch(`${API_BASE_URL}/auth/logout`, { method: 'POST' });
            if (!response.ok) {
                throw new Error('Logout failed.');
            }
            return 'Logout successful';
        } catch (error) {
            console.error('Logout error:', error);
            throw error;
        }
    },

    async getPatientProfile() {
        try {
            const response = await fetch(`${API_BASE_URL}/patients/me`, { method: 'GET' });
            if (!response.ok) {
                throw new Error('Failed to fetch patient profile.');
            }
            return await response.json();
        } catch (error) {
            console.error('Fetch patient profile error:', error);
            throw error;
        }
    },

    async getDoctorProfile() {
        try {
            const response = await fetch(`${API_BASE_URL}/doctors/me`, { method: 'GET' });
            if (!response.ok) {
                throw new Error('Failed to fetch doctor profile.');
            }
            return await response.json();
        } catch (error) {
            console.error('Fetch doctor profile error:', error);
            throw error;
        }
    },

    async getAllDoctors() {
        try {
            const response = await fetch(`${API_BASE_URL}/doctors`, { method: 'GET' });
            if (!response.ok) {
                throw new Error('Failed to fetch doctors.');
            }
            return await response.json();
        } catch (error) {
            console.error('Fetch doctors error:', error);
            throw error;
        }
    },

    async bookAppointment(appointmentDetails) {
        try {
            const response = await fetch(`${API_BASE_URL}/appointments`, {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify(appointmentDetails)
            });
            if (!response.ok) {
                const errorData = await response.text();
                throw new Error(errorData || 'Failed to book appointment.');
            }
            return await response.json();
        } catch (error) {
            console.error('Book appointment error:', error);
            throw error;
        }
    },

    async getAllUsers() {
        try {
            const response = await fetch(`${API_BASE_URL}/admin/users`, { method: 'GET' });
            if (!response.ok) {
                throw new Error('Failed to fetch users.');
            }
            return await response.json();
        } catch (error) {
            console.error('Fetch users error:', error);
            throw error;
        }
    },
    
    async getAllPatients() {
        try {
            const response = await fetch(`${API_BASE_URL}/admin/patients`, { method: 'GET' });
            if (!response.ok) {
                throw new Error('Failed to fetch patients.');
            }
            return await response.json();
        } catch (error) {
            console.error('Fetch patients error:', error);
            throw error;
        }
    },
    
    async getDoctorsAndAppointments() {
        try {
            const doctorProfile = await this.getDoctorProfile();
            const appointmentsResponse = await fetch(`${API_BASE_URL}/appointments/doctor`, { method: 'GET' });
            if (!appointmentsResponse.ok) {
                throw new Error('Failed to fetch doctor appointments.');
            }
            const appointments = await appointmentsResponse.json();
            return { doctorProfile, appointments };
        } catch (error) {
            console.error('Failed to get doctor appointments:', error);
            throw error;
        }
    }
};