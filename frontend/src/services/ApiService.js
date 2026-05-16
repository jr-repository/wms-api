const API_BASE_URL = 'http://localhost:8080/api';

function headers() {
  const token = localStorage.getItem('token');
  return {
    'Content-Type': 'application/json',
    ...(token ? { Authorization: `Bearer ${token}` } : {})
  };
}

async function request(path, options = {}) {
  const response = await fetch(`${API_BASE_URL}${path}`, {
    ...options,
    headers: headers()
  });
  const body = await response.json();
  if (!response.ok || body.success === false) {
    throw new Error(body.message || 'Request failed');
  }
  return body.data;
}

export const ApiService = {
  login(payload) {
    return request('/auth/login', {
      method: 'POST',
      body: JSON.stringify(payload)
    });
  },
  list(path) {
    return request(path);
  },
  create(path, payload) {
    return request(path, {
      method: 'POST',
      body: JSON.stringify(payload)
    });
  },
  update(path, id, payload) {
    return request(`${path}/${id}`, {
      method: 'PUT',
      body: JSON.stringify(payload)
    });
  },
  remove(path, id) {
    return request(`${path}/${id}`, {
      method: 'DELETE'
    });
  }
};
