import { Link } from 'react-router-dom';
import type { Product } from '../types';

interface Props {
  product: Product;
}

export default function ProductCard({ product }: Props) {
  return (
    <div className="card" data-testid="catalog-product-card">
      <h3>{product.name}</h3>
      <span className="price">{product.price.toFixed(2)} €</span>
      <span>Rating: {product.rating.toFixed(1)} ★</span>
      {product.stock === 0 && <span className="out-of-stock">Esaurito</span>}
      <Link to={`/products/${product.sku}`} data-testid="catalog-product-link">
        Dettagli
      </Link>
    </div>
  );
}
