import { FormEvent, useEffect, useState } from 'react';
import { listProducts } from '../api/products';
import type { Product } from '../types';
import ProductCard from '../components/ProductCard';

export default function CatalogPage() {
  const [products, setProducts] = useState<Product[]>([]);
  const [q, setQ] = useState('');
  const [minPrice, setMinPrice] = useState('');
  const [maxPrice, setMaxPrice] = useState('');
  const [error, setError] = useState<string | null>(null);

  const load = (filters: { q?: string; minPrice?: string; maxPrice?: string } = {}) => {
    listProducts(filters)
      .then(setProducts)
      .catch((e: Error) => setError(e.message));
  };

  useEffect(() => {
    load();
  }, []);

  const handleSearch = (event: FormEvent) => {
    event.preventDefault();
    setError(null);
    load({ q, minPrice, maxPrice });
  };

  return (
    <section>
      <h1>Catalogo</h1>
      <form className="filters" onSubmit={handleSearch}>
        <input
          data-testid="catalog-search-input"
          placeholder="Cerca prodotti..."
          value={q}
          onChange={(e) => setQ(e.target.value)}
        />
        <input
          data-testid="catalog-minprice-input"
          placeholder="Prezzo min"
          type="number"
          step="0.01"
          value={minPrice}
          onChange={(e) => setMinPrice(e.target.value)}
        />
        <input
          data-testid="catalog-maxprice-input"
          placeholder="Prezzo max"
          type="number"
          step="0.01"
          value={maxPrice}
          onChange={(e) => setMaxPrice(e.target.value)}
        />
        <button type="submit" data-testid="catalog-search-submit">
          Cerca
        </button>
      </form>
      {error !== null && (
        <p className="error" data-testid="catalog-error-message">
          {error}
        </p>
      )}
      <div className="grid" data-testid="catalog-product-grid">
        {products.map((product) => (
          <ProductCard key={product.sku} product={product} />
        ))}
      </div>
    </section>
  );
}
