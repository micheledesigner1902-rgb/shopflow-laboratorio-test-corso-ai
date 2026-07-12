import { useEffect, useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { getCart, removeFromCart } from '../api/cart';
import type { Cart } from '../types';

export default function CartPage() {
  const [cart, setCart] = useState<Cart | null>(null);
  const [error, setError] = useState<string | null>(null);
  const navigate = useNavigate();

  useEffect(() => {
    getCart()
      .then(setCart)
      .catch((e: Error) => setError(e.message));
  }, []);

  const handleRemove = (sku: string) => {
    removeFromCart(sku)
      .then(setCart)
      .catch((e: Error) => setError(e.message));
  };

  if (error !== null) {
    return (
      <p className="error" data-testid="cart-error-message">
        {error}
      </p>
    );
  }

  if (cart === null) {
    return <p>Caricamento...</p>;
  }

  return (
    <section>
      <h1>Carrello</h1>
      {cart.items.length === 0 ? (
        <p data-testid="cart-empty-message">Il carrello è vuoto</p>
      ) : (
        <>
          <table data-testid="cart-items-table">
            <thead>
              <tr>
                <th>Prodotto</th>
                <th>Prezzo</th>
                <th>Quantità</th>
                <th>Totale</th>
                <th></th>
              </tr>
            </thead>
            <tbody>
              {cart.items.map((line) => (
                <tr key={line.sku} data-testid="cart-item-row">
                  <td>{line.name}</td>
                  <td>{line.unitPrice.toFixed(2)} €</td>
                  <td>{line.quantity}</td>
                  <td>{line.lineTotal.toFixed(2)} €</td>
                  <td>
                    <button
                      className="secondary"
                      onClick={() => handleRemove(line.sku)}
                      data-testid="cart-item-remove"
                    >
                      Rimuovi
                    </button>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
          <p className="price" data-testid="cart-subtotal-label">
            Subtotale: {cart.subtotal.toFixed(2)} €
          </p>
          <button onClick={() => navigate('/checkout')} data-testid="cart-checkout-submit">
            Vai al checkout
          </button>
        </>
      )}
    </section>
  );
}
