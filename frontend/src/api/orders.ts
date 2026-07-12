import { request } from './client';
import type { Order } from '../types';

export function checkout(): Promise<Order> {
  return request<Order>('/orders', { method: 'POST' });
}
