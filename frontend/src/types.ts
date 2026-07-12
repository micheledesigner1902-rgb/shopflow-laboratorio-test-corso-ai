export interface Product {
  sku: string;
  name: string;
  price: number;
  stock: number;
  rating: number;
}

export interface CartLine {
  sku: string;
  name: string;
  unitPrice: number;
  quantity: number;
  lineTotal: number;
}

export interface Cart {
  items: CartLine[];
  subtotal: number;
}

export interface OrderLine {
  sku: string;
  name: string;
  unitPrice: number;
  quantity: number;
}

export interface Order {
  id: number;
  items: OrderLine[];
  subtotal: number;
  total: number;
  discountApplied: boolean;
  createdAt: string;
}

export interface TokenResponse {
  token: string;
  email: string;
  role: string;
}

export interface ShareLink {
  token: string;
  url: string;
}

export interface SharedWishlist {
  owner: string;
  items: Product[];
}
