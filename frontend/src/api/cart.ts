import { request } from './client';
import type { Cart } from '../types';

export function getCart(): Promise<Cart> {
  return request<Cart>('/cart');
}

export function addToCart(sku: string, quantity: number): Promise<Cart> {
  return request<Cart>('/cart/items', {
    method: 'POST',
    body: JSON.stringify({ sku, quantity }),
  });
}

export function removeFromCart(sku: string): Promise<Cart> {
  return request<Cart>(`/cart/items/${encodeURIComponent(sku)}`, { method: 'DELETE' });
}
