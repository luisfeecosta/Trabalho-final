INSERT INTO tb_order (customer_name, order_date, status, total_amount) VALUES ('João Silva', '2024-12-01 10:30:00', 'PENDING', 1549.98);
INSERT INTO tb_order (customer_name, order_date, status, total_amount) VALUES ('Maria Santos', '2024-12-02 14:15:00', 'CONFIRMED', 2849.97);
INSERT INTO tb_order (customer_name, order_date, status, total_amount) VALUES ('Pedro Costa', '2024-12-03 09:45:00', 'SHIPPED', 349.99);

INSERT INTO tb_order_item (order_id, product_id, product_name, quantity, unit_price, subtotal) VALUES (1, 2, 'iPhone 15 Pro', 1, 1199.99, 1199.99);
INSERT INTO tb_order_item (order_id, product_id, product_name, quantity, unit_price, subtotal) VALUES (1, 4, 'Sony Headphones WH-1000XM5', 1, 349.99, 349.99);

INSERT INTO tb_order_item (order_id, product_id, product_name, quantity, unit_price, subtotal) VALUES (2, 5, 'MacBook Pro M3', 1, 2499.99, 2499.99);
INSERT INTO tb_order_item (order_id, product_id, product_name, quantity, unit_price, subtotal) VALUES (2, 4, 'Sony Headphones WH-1000XM5', 1, 349.99, 349.99);

INSERT INTO tb_order_item (order_id, product_id, product_name, quantity, unit_price, subtotal) VALUES (3, 4, 'Sony Headphones WH-1000XM5', 1, 349.99, 349.99);
