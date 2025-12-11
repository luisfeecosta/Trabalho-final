CREATE TABLE tb_currency (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    from_currency VARCHAR(3) NOT NULL,
    to_currency VARCHAR(3) NOT NULL,
    conversion_factor DECIMAL(10, 6) NOT NULL
);
