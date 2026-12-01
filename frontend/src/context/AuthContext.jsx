import { createContext, useContext, useState } from 'react';
import { logout as logoutService } from '../services/authService';

const AuthContext = createContext(null);

export function AuthProvider({ children }) {
  const [rol, setRol] = useState(localStorage.getItem('rol'));

  function login(nuevoRol) {
    localStorage.setItem('rol', nuevoRol);
    setRol(nuevoRol);
  }

  async function logout() {
    try {
      await logoutService();
    } catch {
      //
    }
    localStorage.removeItem('rol');
    setRol(null);
  }

  const value = { rol, estaAutenticado: !!rol, login, logout };

  return <AuthContext.Provider value={value}>{children}</AuthContext.Provider>;
}

export function useAuth() {
  return useContext(AuthContext);
}