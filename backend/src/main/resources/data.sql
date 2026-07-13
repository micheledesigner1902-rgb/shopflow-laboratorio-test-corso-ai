-- qa@example.com S3cret!
-- admin@example.com Adm1n!
INSERT INTO users (email, password, role) VALUES
  ('qa@example.com', '$2y$10$g1oOeRlmlKALB3394.pa7.xI9GWkqMcFXLYL4FFzGTM/MUUUBZQcK', 'CUSTOMER'),
  ('admin@example.com', '$2y$10$qygnNe1ENltuZgWoQrqkqOHehQ7RB/xlOXdkDTZLDjOjkQOzLuZ5C', 'ADMIN');

INSERT INTO products (sku, name, price, stock, rating) VALUES
  ('SF-001', 'Tastiera meccanica RGB', 89.90, 25, 4.5),
  ('SF-002', 'Mouse wireless ergonomico', 34.50, 40, 4.2),
  ('SF-003', 'Monitor 27" QHD', 249.00, 12, 4.7),
  ('SF-004', 'Cuffie over-ear ANC', 99.99, 18, 4.4),
  ('SF-005', 'Webcam 4K', 100.00, 15, 4.1),
  ('SF-006', 'Dock USB-C 11-in-1', 100.01, 20, 4.3),
  ('SF-007', 'SSD NVMe 1TB', 79.90, 30, 4.8),
  ('SF-008', 'Sedia da gaming', 189.00, 0, 3.9),
  ('SF-009', 'Lampada da scrivania LED', 24.90, 50, 4.0),
  ('SF-010', 'Microfono USB a condensatore', 119.00, 8, 4.6),
  ('SF-011', 'Hub Ethernet 5 porte', 45.00, 0, 3.8),
  ('SF-012', 'Supporto laptop in alluminio', 39.90, 35, 4.5);
