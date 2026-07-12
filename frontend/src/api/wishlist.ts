import { request } from './client';
import type { Product, ShareLink, SharedWishlist } from '../types';

export function getWishlist(): Promise<Product[]> {
  return request<Product[]>('/wishlist');
}

export function addToWishlist(sku: string): Promise<Product[]> {
  return request<Product[]>('/wishlist', {
    method: 'POST',
    body: JSON.stringify({ sku }),
  });
}

export function removeFromWishlist(sku: string): Promise<Product[]> {
  return request<Product[]>(`/wishlist/${encodeURIComponent(sku)}`, { method: 'DELETE' });
}

export function shareWishlist(): Promise<ShareLink> {
  return request<ShareLink>('/wishlist/share', { method: 'POST' });
}

export function revokeShare(): Promise<void> {
  return request<void>('/wishlist/share', { method: 'DELETE' });
}

export function getSharedWishlist(token: string): Promise<SharedWishlist> {
  return request<SharedWishlist>(`/shared/${encodeURIComponent(token)}`);
}
