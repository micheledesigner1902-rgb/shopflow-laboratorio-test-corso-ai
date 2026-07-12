import { create } from 'zustand';
import { getStoredToken, storeToken } from '../api/client';

const EMAIL_KEY = 'shopflow-email';

interface AuthState {
  token: string | null;
  email: string | null;
  login: (token: string, email: string) => void;
  logout: () => void;
}

export const useAuthStore = create<AuthState>((set) => ({
  token: getStoredToken(),
  email: localStorage.getItem(EMAIL_KEY),
  login: (token, email) => {
    storeToken(token);
    localStorage.setItem(EMAIL_KEY, email);
    set({ token, email });
  },
  logout: () => {
    storeToken(null);
    localStorage.removeItem(EMAIL_KEY);
    set({ token: null, email: null });
  },
}));
