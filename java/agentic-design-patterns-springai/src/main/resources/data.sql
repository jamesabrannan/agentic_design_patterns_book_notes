-- Insert only missing demo rows; preserve existing tool data and session history.
INSERT INTO Products (name, quantity, price)
SELECT seed.name, seed.quantity, seed.price
FROM (VALUES
    ('Notebook', 25, 4.99),
    ('Pen', 100, 1.49),
    ('Desk Lamp', 12, 24.95),
    ('Keyboard', 18, 39.99),
    ('Mouse', 30, 19.99)
) AS seed(name, quantity, price)
WHERE NOT EXISTS (SELECT 1 FROM Products p WHERE p.name = seed.name);

INSERT INTO Orders (id, product_id, order_date, quantity, unit_price)
SELECT seed.id, p.id, CAST(seed.order_date AS DATE), seed.quantity, seed.unit_price
FROM (VALUES
    (1001, 'Notebook', '2026-11-20', 3, 4.99),
    (1002, 'Pen', '2026-11-21', 10, 1.49),
    (1003, 'Desk Lamp', '2026-11-22', 1, 24.95),
    (1004, 'Keyboard', '2026-11-23', 2, 39.99),
    (1005, 'Mouse', '2026-11-24', 2, 19.99),
    (1006, 'Notebook', '2026-11-27', 5, 4.99),
    (1007, 'Pen', '2026-11-28', 20, 1.49),
    (1008, 'Desk Lamp', '2026-11-29', 2, 24.95),
    (1009, 'Keyboard', '2026-11-30', 1, 39.99),
    (1010, 'Mouse', '2026-12-01', 3, 19.99)
) AS seed(id, product_name, order_date, quantity, unit_price)
JOIN Products p ON p.name = seed.product_name
WHERE NOT EXISTS (SELECT 1 FROM Orders o WHERE o.id = seed.id);
