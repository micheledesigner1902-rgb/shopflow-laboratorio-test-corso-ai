import { useEffect, useState } from 'react';
import { getWishlist, removeFromWishlist, revokeShare, shareWishlist } from '../api/wishlist';
import type { Product } from '../types';

export default function WishlistPage() {
  const [items, setItems] = useState<Product[]>([]);
  const [shareUrl, setShareUrl] = useState<string | null>(null);
  const [error, setError] = useState<string | null>(null);
  const [message, setMessage] = useState<string | null>(null);

  useEffect(() => {
    getWishlist()
      .then(setItems)
      .catch((e: Error) => setError(e.message));
  }, []);

  const handleRemove = (sku: string) => {
    removeFromWishlist(sku)
      .then(setItems)
      .catch((e: Error) => setError(e.message));
  };

  const handleShare = () => {
    setError(null);
    setMessage(null);
    shareWishlist()
      .then((link) => setShareUrl(`${window.location.origin}/shared/${link.token}`))
      .catch((e: Error) => setError(e.message));
  };

  const handleRevoke = () => {
    setError(null);
    revokeShare()
      .then(() => {
        setShareUrl(null);
        setMessage('Link di condivisione revocato');
      })
      .catch((e: Error) => setError(e.message));
  };

  return (
    <section>
      <h1>Wishlist</h1>
      {error !== null && (
        <p className="error" data-testid="wishlist-error-message">
          {error}
        </p>
      )}
      {message !== null && (
        <p className="success" data-testid="wishlist-success-message">
          {message}
        </p>
      )}
      {items.length === 0 ? (
        <p data-testid="wishlist-empty-message">La wishlist è vuota</p>
      ) : (
        <table data-testid="wishlist-items-table">
          <tbody>
            {items.map((product) => (
              <tr key={product.sku} data-testid="wishlist-item-row">
                <td>{product.name}</td>
                <td>{product.price.toFixed(2)} €</td>
                <td>
                  <button
                    className="secondary"
                    onClick={() => handleRemove(product.sku)}
                    data-testid="wishlist-item-remove"
                  >
                    Rimuovi
                  </button>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      )}
      <div className="row" style={{ marginTop: '1rem' }}>
        <button onClick={handleShare} data-testid="wishlist-share-button">
          Condividi wishlist
        </button>
        <button className="secondary" onClick={handleRevoke} data-testid="wishlist-share-revoke">
          Revoca condivisione
        </button>
      </div>
      {shareUrl !== null && (
        <p data-testid="wishlist-share-url">{shareUrl}</p>
      )}
    </section>
  );
}
