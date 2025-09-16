document.addEventListener('DOMContentLoaded', () => {
    const isAuthenticated = document.cookie.includes('JSESSIONID');
    const isAuthPage = window.location.pathname.endsWith('login.html') || window.location.pathname.endsWith('register.html');

    if (isAuthenticated && isAuthPage) {
        window.location.href = 'dashboard.html';
    } else if (!isAuthenticated && !isAuthPage) {
        window.location.href = 'login.html';
    }
});