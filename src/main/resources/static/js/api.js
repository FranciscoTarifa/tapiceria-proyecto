const API_BASE = '/api';

const api = {
    async getProducts() {
        const response = await fetch(`${API_BASE}/products`);
        return response.json();
    },

    async getProduct(id) {
        const response = await fetch(`${API_BASE}/products/${id}`);
        return response.json();
    },

    async getPortfolio() {
        const response = await fetch(`${API_BASE}/portfolio`);
        return response.json();
    },

    async getPortfolioItem(id) {
        const response = await fetch(`${API_BASE}/portfolio/${id}`);
        return response.json();
    },

    async sendContact(data) {
        const response = await fetch(`${API_BASE}/contact`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(data)
        });
        return response.json();
    },

    async createPreference(data) {
        const response = await fetch(`${API_BASE}/payments/create-preference`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(data)
        });
        return response.json();
    },

    async login(username, password) {
        const formData = new FormData();
        formData.append('username', username);
        formData.append('password', password);

        const response = await fetch(`${API_BASE}/auth/login`, {
            method: 'POST',
            body: formData
        });
        return response.json();
    },

    async getAdminProducts() {
        const response = await fetch(`${API_BASE}/admin/products`, {
            credentials: 'include'
        });
        return response.json();
    },

    async createProduct(data) {
        const response = await fetch(`${API_BASE}/admin/products`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(data),
            credentials: 'include'
        });
        return response.json();
    },

    async updateProduct(id, data) {
        const response = await fetch(`${API_BASE}/admin/products/${id}`, {
            method: 'PUT',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(data),
            credentials: 'include'
        });
        return response.json();
    },

    async deleteProduct(id) {
        const response = await fetch(`${API_BASE}/admin/products/${id}`, {
            method: 'DELETE',
            credentials: 'include'
        });
        return response.json();
    },

    async uploadImage(file, folder) {
        const formData = new FormData();
        formData.append('file', file);

        const response = await fetch(`${API_BASE}/admin/${folder}/upload-image`, {
            method: 'POST',
            body: formData,
            credentials: 'include'
        });
        return response.json();
    },

    async getAdminPortfolio() {
        const response = await fetch(`${API_BASE}/admin/portfolio`, {
            credentials: 'include'
        });
        return response.json();
    },

    async createPortfolio(data) {
        const response = await fetch(`${API_BASE}/admin/portfolio`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(data),
            credentials: 'include'
        });
        return response.json();
    },

    async updatePortfolio(id, data) {
        const response = await fetch(`${API_BASE}/admin/portfolio/${id}`, {
            method: 'PUT',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(data),
            credentials: 'include'
        });
        return response.json();
    },

    async deletePortfolio(id) {
        const response = await fetch(`${API_BASE}/admin/portfolio/${id}`, {
            method: 'DELETE',
            credentials: 'include'
        });
        return response.json();
    },

    async getMessages() {
        const response = await fetch(`${API_BASE}/admin/contact-messages`, {
            credentials: 'include'
        });
        return response.json();
    },

    async getOrders() {
        const response = await fetch(`${API_BASE}/admin/orders`, {
            credentials: 'include'
        });
        return response.json();
    },

    async logout() {
        await fetch(`${API_BASE}/auth/logout`, {
            method: 'POST',
            credentials: 'include'
        });
    }
};