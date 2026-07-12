import { useEffect, useState } from 'react';
import { useParams } from 'react-router-dom';
import { getSharedWishlist } from '../api/wishlist';
import type { SharedWishlist } from '../types';

export default function SharedWishlistPage() {
  const { token } = useParams<{ token: string }>();
  const [wishlist, setWishlist] = useState<SharedWishlist | null>(null);
  const [error, setError] = useState<string | null>(null);

  useEffect(() => {
    if (token !== undefined) {
      getSharedWishlist(token)
        .then(setWishlist)
        .catch((e: Error) => setError(e.message));
    }
  }, [token]);

  if (error !== null) {
    return (
      <p className="error" data-testid="shared-error-message">
        Wishlist non trovata
      </p>
    );
  }

  if (wishlist === null) {
    return <p>Caricamento...</p>;
  }

  return (
    <section>
      <h1 data-testid="shared-owner-title">Wishlist di {wishlist.owner}</h1>
      <table data-testid="shared-wishlist-list">
        <tbody>
          {wishlist.items.map((product) => (
            <tr key={product.sku} data-testid="shared-wishlist-item">
              <td>{product.name}</td>
              <td>{product.price.toFixed(2)} €</td>
            </tr>
          ))}
        </tbody>
      </table>
    </section>
  );
}
