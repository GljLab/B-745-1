// Basic API handling
const API_BASE = '/api';

async function post(url, data) {
    const response = await fetch(`${API_BASE}${url}`, {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify(data)
    });
    if (!response.ok) {
        const err = await response.json();
        throw new Error(err.message || 'Error');
    }
    return response.json();
}

async function get(url) {
    const response = await fetch(`${API_BASE}${url}`);
    if (!response.ok) {
        throw new Error('Network response was not ok');
    }
    return response.json();
}

function getCurrentUser() {
    const userStr = localStorage.getItem('user');
    return userStr ? JSON.parse(userStr) : null;
}

function checkAuth() {
    if (!localStorage.getItem('user')) {
        window.location.href = 'login.html';
    }
}

function logout() {
    localStorage.removeItem('user');
    window.location.href = 'login.html';
}
