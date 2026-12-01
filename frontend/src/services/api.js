import axios from 'axios';

const api = axios.create({
  baseURL: import.meta.env.VITE_API_URL,
  withCredentials: true,
});

api.interceptors.response.use(
  (respuesta) => respuesta,
  (error) => {
    const status = error.response?.status;
    const esAuth = error.config?.url?.startsWith('/auth');
    if ((status === 401 || status === 403) && !esAuth) {
      localStorage.removeItem('rol');
      window.location.href = '/login';
    }
    return Promise.reject(error);
  },
);

export default api;