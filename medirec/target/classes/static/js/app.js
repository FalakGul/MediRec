// Global utility functions
function logout() {
    localStorage.removeItem('jwtToken');
    window.location.href = '/index.html';
}

// Check authentication on protected pages
function checkAuth() {
    const token = localStorage.getItem('jwtToken');
    const publicPages = ['/', '/index.html', '/login.html', '/register.html'];
    const currentPage = window.location.pathname;

    if (!publicPages.includes(currentPage) && !token) {
        window.location.href = '/login.html';
        return false;
    }
    return true;
}

// Call this on pages that require authentication
// checkAuth();