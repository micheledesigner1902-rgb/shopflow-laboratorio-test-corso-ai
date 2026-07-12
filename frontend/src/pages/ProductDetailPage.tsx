import { useEffect, useState } from 'react';
import { useParams } from 'react-router-dom';
import { getProduct } from '../api/products';
import { addToCart } from '../api/cart';
import { addToWishlist } from '../api/wishlist';
import type { Product } from '../types';

export default function ProductDetailPage() {
  const { sku } = useParams<{ sku: string }>();
  const [product, setProduct] = useState<Product | null>(null);
  const [quantity, setQuantity] = useState(1);
  const [message, setMessage] = useState<string | null>(null);
  const [error, setError] = useState<string | null>(null);

  useEffect(() => {
    if (sku !== undefined) {
      getProduct(sku)
        .then(setProduct)
        .catch((e: Error) => setError(e.message));
    }
  }, [sku]);

  const handleAddToCart = () => {
    if (product === null) return;
    setMessage(null);
    setError(null);
    addToCart(product.sku, quantity)
      .then(() => setMessage('Aggiunto al carrello'))
      .catch((e: Error) => setError(e.message));
  };

  const handleAddToWishlist = () => {
    if (product === null) return;
    setMessage(null);
    setError(null);
    addToWishlist(product.sku)
      .then(() => setMessage('Aggiunto alla wishlist'))
      .catch((e: Error) => setError(e.message));
  };

  if (product === null) {
    return error !== null ? (
      <p className="error" data-testid="product-error-message">
        {error}
      </p>
    ) : (
      <p>Caricamento...</p>
    );
  }

  return (
    <section>
      <h1 data-testid="product-name-title">{product.name}</h1>
      <p>SKU: {product.sku}</p>
      <p className="price" data-testid="product-price-label">
        {product.price.toFixed(2)} €
      </p>
      <p>Rating: {product.rating.toFixed(1)} ★</p>
      <p data-testid="product-stock-label">
        {product.stock > 0 ? `Disponibili: ${product.stock}` : 'Esaurito'}
      </p>
      <div className="row">
        <input
          data-testid="product-quantity-input"
          type="number"
          min={1}
          value={quantity}
          onChange={(e) => setQuantity(Number(e.target.value))}
        />
        <button onClick={handleAddToCart} data-testid="product-add-to-cart">
          Aggiungi al carrello
        </button>
        <button className="secondary" onClick={handleAddToWishlist} data-testid="product-add-to-wishlist">
          Aggiungi alla wishlist
        </button>
      </div>
      {message !== null && (
        <p className="success" data-testid="product-success-message">
          {message}
        </p>
      )}
      {error !== null && (
        <p className="error" data-testid="product-error-message">
          {error}
        </p>
      )}
    </section>
  );
}
