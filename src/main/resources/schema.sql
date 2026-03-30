-- ============================================
-- E-Commerce Shop Database Schema
-- MySQL/MariaDB
-- ============================================

-- Create database
CREATE DATABASE IF NOT EXISTS ecommerce_db;
USE ecommerce_db;

-- ============================================
-- Categories Table
-- ============================================
CREATE TABLE IF NOT EXISTS categories (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE,
    description VARCHAR(500),
    created_at DATETIME,
    INDEX idx_name (name)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================
-- Products Table
-- ============================================
CREATE TABLE IF NOT EXISTS products (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(200) NOT NULL,
    description VARCHAR(1000),
    price DECIMAL(10,2) NOT NULL,
    image_url VARCHAR(500),
    category_id BIGINT NOT NULL,
    created_at DATETIME,
    INDEX idx_name (name),
    INDEX idx_category (category_id),
    INDEX idx_price (price),
    FOREIGN KEY (category_id) REFERENCES categories(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================
-- Cart Items Table
-- ============================================
CREATE TABLE IF NOT EXISTS cart_items (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    session_id VARCHAR(100) NOT NULL,
    product_id BIGINT NOT NULL,
    quantity INT NOT NULL,
    added_at DATETIME,
    INDEX idx_session (session_id),
    INDEX idx_product (product_id),
    INDEX idx_session_product (session_id, product_id),
    FOREIGN KEY (product_id) REFERENCES products(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================
-- Orders Table
-- ============================================
CREATE TABLE IF NOT EXISTS orders (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    customer_name VARCHAR(100) NOT NULL,
    customer_email VARCHAR(100) NOT NULL,
    customer_phone VARCHAR(20) NOT NULL,
    address VARCHAR(500) NOT NULL,
    total_amount DECIMAL(10,2) NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'PENDING',
    created_at DATETIME,
    INDEX idx_email (customer_email),
    INDEX idx_status (status),
    INDEX idx_created (created_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================
-- Order Details Table
-- ============================================
CREATE TABLE IF NOT EXISTS order_details (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    order_id BIGINT NOT NULL,
    product_id BIGINT NOT NULL,
    quantity INT NOT NULL,
    unit_price DECIMAL(10,2) NOT NULL,
    subtotal DECIMAL(10,2) NOT NULL,
    INDEX idx_order (order_id),
    INDEX idx_product (product_id),
    FOREIGN KEY (order_id) REFERENCES orders(id) ON DELETE CASCADE,
    FOREIGN KEY (product_id) REFERENCES products(id) ON DELETE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================
-- Sample Data (Optional - DataInitializer will handle this)
-- ============================================

-- Insert Categories
INSERT INTO categories (name, description, created_at) VALUES
('Electronics', 'Electronic devices and gadgets', NOW()),
('Clothing', 'Fashion and apparel', NOW()),
('Books', 'Books and publications', NOW()),
('Home & Garden', 'Home improvement and garden supplies', NOW()),
('Sports & Outdoors', 'Sports equipment and outdoor gear', NOW());

-- Note: Products will be inserted by DataInitializer.java on application startup

-- ============================================
-- Useful Queries
-- ============================================

-- Get all products with category
-- SELECT p.*, c.name as category_name FROM products p JOIN categories c ON p.category_id = c.id;

-- Get products by category
-- SELECT p.* FROM products p JOIN categories c ON p.category_id = c.id WHERE c.id = 1;

-- Search products by name
-- SELECT * FROM products WHERE LOWER(name) LIKE LOWER('%keyword%');

-- Get cart items for session
-- SELECT ci.*, p.name, p.price FROM cart_items ci JOIN products p ON ci.product_id = p.id WHERE ci.session_id = 'session-id';

-- Get order with details
-- SELECT o.*, od.quantity, od.unit_price, od.subtotal, p.name as product_name 
-- FROM orders o 
-- JOIN order_details od ON o.id = od.order_id 
-- JOIN products p ON od.product_id = p.id 
-- WHERE o.id = 1;
