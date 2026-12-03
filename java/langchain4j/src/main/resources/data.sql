INSERT OR IGNORE INTO Products (name, quantity, price) VALUES
    ('Notebook', 25, 4.99),
    ('Pen', 100, 1.49),
    ('Desk Lamp', 12, 24.95),
    ('Keyboard', 18, 39.99),
    ('Mouse', 30, 19.99);

INSERT OR IGNORE INTO Orders (id, product_id, order_date, quantity, unit_price)
SELECT 1001, id, '2026-11-20', 3, 4.99 FROM Products WHERE name = 'Notebook'
UNION ALL SELECT 1002, id, '2026-11-21', 10, 1.49 FROM Products WHERE name = 'Pen'
UNION ALL SELECT 1003, id, '2026-11-22', 1, 24.95 FROM Products WHERE name = 'Desk Lamp'
UNION ALL SELECT 1004, id, '2026-11-23', 2, 39.99 FROM Products WHERE name = 'Keyboard'
UNION ALL SELECT 1005, id, '2026-11-24', 2, 19.99 FROM Products WHERE name = 'Mouse'
UNION ALL SELECT 1006, id, '2026-11-27', 5, 4.99 FROM Products WHERE name = 'Notebook'
UNION ALL SELECT 1007, id, '2026-11-28', 20, 1.49 FROM Products WHERE name = 'Pen'
UNION ALL SELECT 1008, id, '2026-11-29', 2, 24.95 FROM Products WHERE name = 'Desk Lamp'
UNION ALL SELECT 1009, id, '2026-11-30', 1, 39.99 FROM Products WHERE name = 'Keyboard'
UNION ALL SELECT 1010, id, '2026-12-01', 3, 19.99 FROM Products WHERE name = 'Mouse';
