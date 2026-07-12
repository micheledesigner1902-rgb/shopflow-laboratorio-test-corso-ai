import { FormEvent, useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { login } from '../api/auth';
import { useAuthStore } from '../store/auth';

export default function LoginPage() {
  const [email, setEmail] = useState('');
  const [password, setPassword] = useState('');
  const [error, setError] = useState<string | null>(null);
  const setAuth = useAuthStore((s) => s.login);
  const navigate = useNavigate();

  const handleSubmit = (event: FormEvent) => {
    event.preventDefault();
    setError(null);
    login(email, password)
      .then((res) => {
        setAuth(res.token, res.email);
        navigate('/');
      })
      .catch((e: Error) => setError(e.message));
  };

  return (
    <section>
      <h1>Login</h1>
      <form onSubmit={handleSubmit} className="filters">
        <input
          data-testid="login-email"
          type="email"
          placeholder="Email"
          value={email}
          onChange={(e) => setEmail(e.target.value)}
          required
        />
        <input
          data-testid="login-password"
          type="password"
          placeholder="Password"
          value={password}
          onChange={(e) => setPassword(e.target.value)}
          required
        />
        <button type="submit" data-testid="login-submit">
          Accedi
        </button>
      </form>
      {error !== null && (
        <p className="error" data-testid="login-error-message">
          {error}
        </p>
      )}
    </section>
  );
}
