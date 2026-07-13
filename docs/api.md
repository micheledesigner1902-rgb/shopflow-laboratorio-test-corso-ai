# API REST - ShopFlow

Base path: `/api/v1` (da `frontend/src/api/client.ts` e mapping controller backend).

Formato errori: `ApiError { status, error, message, timestamp }` (`ApiExceptionHandler`, `ApiError`).

Autenticazione:

- Header: `Authorization: Bearer <token>`
- Pubblici: `/auth/**`, `GET /products/**`, `/shared/**`
- Altri endpoint: autenticati
- Fonte: `backend/src/main/java/com/shopflow/security/SecurityConfig.java`

---

## AuthController (`/api/v1/auth`)

### POST `/auth/login`

- Auth: pubblica
- Body (`LoginRequest`):
  - `email` (string, required, email)
  - `password` (string, required)
- 200 OK (`TokenResponse`):
  - `token`, `email`, `role`
- Errori:
  - 400 Bad Request (validazione input)
  - 401 Unauthorized (`Invalid credentials`)

---

## ProductController (`/api/v1/products`)

### GET `/products`

- Auth: pubblica
- Query params opzionali:
  - `q` (string)
  - `minPrice` (BigDecimal)
  - `maxPrice` (BigDecimal)
- 200 OK: `ProductResponse[]`

### GET `/products/{sku}`

- Auth: pubblica
- Path params:
  - `sku` (string)
- 200 OK: `ProductResponse`
- Errori:
  - 404 Not Found (`Product not found: {sku}`)

---

## CartController (`/api/v1/cart`)

### GET `/cart`

- Auth: richiesta
- 200 OK (`CartResponse`)

### POST `/cart/items`

- Auth: richiesta
- Body (`CartItemRequest`):
  - `sku` (string, required, not blank)
  - `quantity` (int, required, min 1)
- 200 OK (`CartResponse`)
- Errori:
  - 400 Bad Request (validazione input)
  - 404 Not Found (`Product not found: {sku}`)

### DELETE `/cart/items/{sku}`

- Auth: richiesta
- Path params:
  - `sku` (string)
- 200 OK (`CartResponse`)
- Errori:
  - 404 Not Found (`Item not in cart: {sku}`)

---

## OrderController (`/api/v1/orders`)

### POST `/orders`

- Auth: richiesta
- Body: nessuno
- 201 Created (`OrderResponse`)
- Errori:
  - 400 Bad Request (`Cart is empty`)
  - 422 Unprocessable Entity (`Insufficient stock for {sku}`)
  - 404 Not Found (`User not found`) [DA VERIFICARE: caso reale in runtime standard]

---

## WishlistController (`/api/v1/wishlist`)

### GET `/wishlist`

- Auth: richiesta
- 200 OK: `ProductResponse[]`

### POST `/wishlist`

- Auth: richiesta
- Body (`WishlistAddRequest`):
  - `sku` (string, required, not blank)
- 201 Created: `ProductResponse[]`
- Errori:
  - 400 Bad Request (validazione input)
  - 404 Not Found (`Product not found: {sku}`)
  - 409 Conflict (`Product already in wishlist: {sku}`)

### DELETE `/wishlist/{sku}`

- Auth: richiesta
- Path params:
  - `sku` (string)
- 200 OK: `ProductResponse[]`
- Errori:
  - 404 Not Found (`Product not in wishlist: {sku}`)

### POST `/wishlist/share`

- Auth: richiesta
- Body: nessuno
- 201 Created (`ShareLinkResponse`)
  - `token`, `url`
- Note:
  - Se esiste gia un link attivo, viene riutilizzato (non creato un nuovo token).

### DELETE `/wishlist/share`

- Auth: richiesta
- Body: nessuno
- 204 No Content
- Errori:
  - 404 Not Found (`No active share link`)

---

## SharedWishlistController (`/api/v1/shared`)

### GET `/shared/{token}`

- Auth: pubblica
- Path params:
  - `token` (string)
- 200 OK (`SharedWishlistResponse`)
  - `owner`, `items`
- Errori:
  - 404 Not Found (`Shared wishlist not found`) (token inesistente o revocato)

---

## DTO principali

- `ProductResponse`: `sku`, `name`, `price`, `stock`, `rating`
- `CartResponse`: `items[] { sku, name, unitPrice, quantity, lineTotal }`, `subtotal`
- `OrderResponse`: `id`, `items[] { sku, name, unitPrice, quantity }`, `subtotal`, `total`, `discountApplied`, `createdAt`
- `ShareLinkResponse`: `token`, `url`
- `SharedWishlistResponse`: `owner`, `items`
- `TokenResponse`: `token`, `email`, `role`
