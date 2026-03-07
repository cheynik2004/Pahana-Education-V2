
CREATE DATABASE pahana_education;
USE pahana_education;

--  USERS
CREATE TABLE users (
    id       INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50)  UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL
);

INSERT IGNORE INTO users (username, password) VALUES ('admin', 'admin246');

-- CUSTOMERS
CREATE TABLE customers (
    id             INT AUTO_INCREMENT PRIMARY KEY,
    account_no     INT         UNIQUE NOT NULL,
    account_number VARCHAR(50) UNIQUE,
    name           VARCHAR(100) NOT NULL,
    age            INT          DEFAULT 0,
    address        TEXT         NOT NULL,
    telephone      VARCHAR(30)  NOT NULL,
    email          VARCHAR(100) DEFAULT '',
    created_at     TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at     TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

CREATE INDEX idx_customer_account_number ON customers(account_number);
CREATE INDEX idx_customer_name           ON customers(name);

INSERT IGNORE INTO customers (account_no, account_number, name, age, address, telephone, email) VALUES
(1, 'ACC-0001', 'Chenula Jayathilaka', 22, '123 Main St, Colombo', '+94706429752', 'chenulaj@gmail.com'),
(2, 'ACC-0002', 'Shavinda Silva', 24, '456 Park Avenue, Kandy', '+94771234568', 'shavde@gmail.com'),
(3, 'ACC-0003', 'Indunil Perera', 28, '784 Pirivena road, Wadduwa', '+94766753142', 'Indunil28@gmail.com');

-- BOOKS

CREATE TABLE books (
    id          INT AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(200)  NOT NULL,
    description VARCHAR(1000) NOT NULL DEFAULT '',
    price       DECIMAL(10,2) NOT NULL,
    created_at  TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at  TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

CREATE INDEX idx_book_name ON books(name);

INSERT IGNORE INTO books (name, description, price) VALUES
('Madol Doova', 'Famous Sri Lankan adventure novel by Martin Wickramasinghe.', 1800.00),
('The Road from Elephant Pass', 'Sri Lankan military thriller by Nihal De Silva.', 2300.00),
('Gone Girl', 'Psychological thriller by Gillian Flynn about a missing wife.', 2400.00),
('Sherlock Holmes: A Study in Scarlet', 'Detective crime novel introducing Sherlock Holmes.', 2100.00),
('The Lord of the Rings - Collector''s Edition', 'Hardcover collector''s edition with illustrations and 
premium binding.', 9500.00),
('Sapiens - Limited Illustrated Edition', 'Limited illustrated hardcover edition of Yuval Noah Harari''s 
bestselling book with full-color artwork.', 10500.00);

-- BILLS
CREATE TABLE bills (
    id            INT AUTO_INCREMENT PRIMARY KEY,
    bill_no       VARCHAR(60) UNIQUE,
    customer_id   INT NULL,
    account_no    INT DEFAULT 0,
    customer_name VARCHAR(100) DEFAULT '',
    bill_date     TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    total_amount  DECIMAL(10,2) NOT NULL DEFAULT 0.00,

    CONSTRAINT fk_bills_customer
	FOREIGN KEY (customer_id) REFERENCES customers(id) ON DELETE SET NULL
);

CREATE INDEX idx_bill_account ON bills(account_no);
CREATE INDEX idx_bill_date    ON bills(bill_date);

-- BILL_ITEMS
CREATE TABLE bill_items (
    id          INT AUTO_INCREMENT PRIMARY KEY,
    bill_id     INT           NOT NULL,
    book_id     INT           NOT NULL,
    quantity    INT           NOT NULL DEFAULT 1,
    unit_price  DECIMAL(10,2) NOT NULL,
    total_price DECIMAL(10,2) NOT NULL,

    CONSTRAINT fk_bill_items_bill
      FOREIGN KEY (bill_id) REFERENCES bills(id) ON DELETE CASCADE,

    CONSTRAINT fk_bill_items_book
      FOREIGN KEY (book_id) REFERENCES books(id) ON DELETE RESTRICT
);

CREATE INDEX idx_bill_item_bill ON bill_items(bill_id);
CREATE INDEX idx_bill_item_book ON bill_items(book_id);

