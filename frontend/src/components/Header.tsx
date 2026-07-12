import { Link, useNavigate } from 'react-router-dom';
import { useAuthStore } from '../store/auth';

export default function Header() {
  const { email, logout } = useAuthStore();
  const navigate = useNavigate();

  const handleLogout = () => {
    logout();
    navigate('/');
  };

  return (
    <header className="header">
      <Link to="/" data-testid="header-nav-catalog">
        ShopFlow
      </Link>
      <Link to="/cart" data-testid="header-nav-cart">
        Carrello
      </Link>
      <Link to="/wishlist" data-testid="header-nav-wishlist">
        Wishlist
      </Link>
      <span className="spacer" />
      {email !== null ? (
        <>
          <span data-testid="header-user-email">{email}</span>
          <button className="secondary" onClick={handleLogout} data-testid="header-logout-button">
            Logout
          </button>
        </>
      ) : (
        <Link to="/login" data-testid="header-login-link">
          Login
        </Link>
      )}
    </header>
  );
}
