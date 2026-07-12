import { useEffect, useState } from 'react';
import { getCart } from '../api/cart';
import { checkout } from '../api/orders';
import type { Cart, Order } from '../types';

export default function CheckoutPage() {
  const [cart, setCart] = useState<Cart | null>(null);
  const [order, setOrder] = useState<Order | null>(null);
  const [error, setError] = useState<string | null>(null);

  useEffect(() => {
    getCart()
      .then(setCart)
      .catch((e: Error) => setError(e.message));
  }, []);

  const handleCheckout = () => {
    setError(null);
    checkout()
      .then(setOrder)
      .catch((e: Error) => setError(e.message));
  };

  if (order !== null) {
    return (
      <section>
        <h1>Ordine confermato</h1>
        <p className="success" data-testid="checkout-success-message">
          Ordine #{order.id} creato con successo
        </p>
        <p data-testid="checkout-order-subtotal">Subtotale: {order.subtotal.toFixed(2)} €</p>
        {order.discountApplied && (
          <p className="success" data-testid="checkout-discount-label">
            Sconto 10% applicato
          </p>
        )}
        <p className="price" data-testid="checkout-order-total">
          Totale: {order.total.toFixed(2)} €
        </p>
      </section>
    );
  }

  return (
    <section>
      <h1>Checkout</h1>
      {cart !== null && (
        <p className="price" data-testid="checkout-subtotal-label">
          Subtotale carrello: {cart.subtotal.toFixed(2)} €
        </p>
      )}
      {error !== null && (
        <p className="error" data-testid="checkout-error-message">
          {error}
        </p>
      )}
      <button
        onClick={handleCheckout}
        disabled={cart === null || cart.items.length === 0}
        data-testid="checkout-order-submit"
      >
        Conferma ordine
      </button>
    </section>
  );
}
