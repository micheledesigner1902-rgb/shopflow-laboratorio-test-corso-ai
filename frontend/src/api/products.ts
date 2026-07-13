import { request } from './client';
import type { Product } from '../types';

export interface ProductFilters {
  q?: string;
  minPrice?: string;
  maxPrice?: string;
}

export function listProducts(filters: ProductFilters = {}): Promise<Product[]> {
  const params = new URLSearchParams();

  if (filters.q) params.set('q', filters.q);
  if (filters.minPrice) params.set('minPrice', filters.minPrice);
  if (filters.maxPrice) params.set('maxPrice', filters.maxPrice);

  const query = params.toString();

  return request<Product[]>(`/products${query ? `?${query}` : ''}`);
}

export function getProduct(sku: string): Promise<Product> {
  return request<Product>(`/products/${encodeURIComponent(sku)}`);
}
