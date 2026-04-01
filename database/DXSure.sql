CREATE DATABASE IF NOT EXISTS dxsure_crm;
USE dxsure_crm;

-- ─────────────────────────────────────────
-- USERS
-- ─────────────────────────────────────────

CREATE TABLE IF NOT EXISTS users (
    id          INT AUTO_INCREMENT PRIMARY KEY,
    username    VARCHAR(50)  NOT NULL UNIQUE,
    password    VARCHAR(255)  NOT NULL,
    full_name   VARCHAR(100) NOT NULL,
    email       VARCHAR(100) NOT NULL UNIQUE,
    role        ENUM('admin','employee') NOT NULL DEFAULT 'employee',
    active      TINYINT(1) DEFAULT 1,
    created_at  TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

INSERT IGNORE INTO users (username, password, full_name, email, role) VALUES
('admin',
 '$2a$10$EixZaYVK1fsbw1ZfbX3OXePaWxn96p36WQoeG6Lruj3vjPGga31lW',
 'Administrator',
 'admin@dxsure.com',
 'admin'),
('employee1',
 '$2a$10$EixZaYVK1fsbw1ZfbX3OXePaWxn96p36WQoeG6Lruj3vjPGga31lW',
 'John Employee',
 'john@dxsure.com',
 'employee');
 
-- ─────────────────────────────────────────
-- CLIENTS
-- ─────────────────────────────────────────

CREATE TABLE IF NOT EXISTS clients (
    id              INT AUTO_INCREMENT PRIMARY KEY,
    company_name    VARCHAR(150) NOT NULL,
    contact_person  VARCHAR(100),
    email           VARCHAR(100),
    phone           VARCHAR(15),
    address         TEXT,
    industry        VARCHAR(80),
    status          ENUM('ACTIVE','INACTIVE','LEAD') NOT NULL DEFAULT 'ACTIVE',
    created_at      TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_clients_status ON clients(status);

-- ─────────────────────────────────────────
-- SOFTWARE REQUIREMENTS
-- ─────────────────────────────────────────

CREATE TABLE IF NOT EXISTS software_requirements (
    id          INT AUTO_INCREMENT PRIMARY KEY,
    client_id   INT NOT NULL,
    title       VARCHAR(200) NOT NULL,
    description TEXT,
    priority    ENUM('LOW','MEDIUM','HIGH','CRITICAL') NOT NULL DEFAULT 'MEDIUM',
    status      ENUM('PENDING','IN_PROGRESS','COMPLETED','CANCELLED') NOT NULL DEFAULT 'PENDING',
    created_at  TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (client_id) REFERENCES clients(id) ON DELETE CASCADE
);

CREATE INDEX idx_sr_status ON software_requirements(status);

-- ─────────────────────────────────────────
-- VENDORS
-- ─────────────────────────────────────────

CREATE TABLE IF NOT EXISTS vendors (
    id              INT AUTO_INCREMENT PRIMARY KEY,
    vendor_name     VARCHAR(150) NOT NULL,
    contact_person  VARCHAR(100),
    email           VARCHAR(100),
    phone           VARCHAR(15),
    vendor_type     VARCHAR(80),
    address         TEXT,
    status          ENUM('ACTIVE','INACTIVE') NOT NULL DEFAULT 'ACTIVE',
    created_at      TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_vendors_status ON vendors(status);

-- ─────────────────────────────────────────
-- TICKETS
-- ─────────────────────────────────────────

CREATE TABLE IF NOT EXISTS tickets (
    id              INT AUTO_INCREMENT PRIMARY KEY,
    ticket_no       VARCHAR(30) NOT NULL UNIQUE,
    client_id       INT,
    subject         VARCHAR(250) NOT NULL,
    description     TEXT,
    priority        ENUM('LOW','MEDIUM','HIGH','CRITICAL') NOT NULL DEFAULT 'MEDIUM',
    status          ENUM('OPEN','IN_PROGRESS','RESOLVED','CLOSED') NOT NULL DEFAULT 'OPEN',
    assigned_to     INT,
    created_by      INT,
    created_at      TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at      TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (client_id)   REFERENCES clients(id) ON DELETE SET NULL,
    FOREIGN KEY (assigned_to) REFERENCES users(id)   ON DELETE SET NULL,
    FOREIGN KEY (created_by)  REFERENCES users(id)   ON DELETE SET NULL
);

CREATE INDEX idx_tickets_status   ON tickets(status);
CREATE INDEX idx_tickets_priority ON tickets(priority);

-- ─────────────────────────────────────────
-- ENQUIRIES
-- ─────────────────────────────────────────

CREATE TABLE IF NOT EXISTS enquiries (
    id          INT AUTO_INCREMENT PRIMARY KEY,
    client_id   INT,
    subject     VARCHAR(250),
    message     TEXT,
    follow_up   DATE,
    status      ENUM('NEW','CONTACTED','FOLLOW_UP','CLOSED') NOT NULL DEFAULT 'NEW',
    created_by  INT,
    created_at  TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (client_id)  REFERENCES clients(id) ON DELETE SET NULL,
    FOREIGN KEY (created_by) REFERENCES users(id)   ON DELETE SET NULL
);

CREATE INDEX idx_enquiries_status ON enquiries(status);

-- ─────────────────────────────────────────
-- LEADS
-- ─────────────────────────────────────────
CREATE TABLE IF NOT EXISTS leads (
    id              INT AUTO_INCREMENT PRIMARY KEY,
    company_name    VARCHAR(150),
    contact_person  VARCHAR(100),
    email           VARCHAR(100),
    phone           VARCHAR(15),
    source          VARCHAR(80),
    status          ENUM('NEW','CONTACTED','QUALIFIED','LOST','CONVERTED') NOT NULL DEFAULT 'NEW',
    notes           TEXT,
    created_by      INT,
    created_at      TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (created_by) REFERENCES users(id) ON DELETE SET NULL
);

CREATE INDEX idx_leads_status ON leads(status);

-- ─────────────────────────────────────────
-- PAYMENTS
-- ─────────────────────────────────────────

DROP TABLE IF EXISTS payments;

CREATE TABLE payments (
    id           INT AUTO_INCREMENT PRIMARY KEY,
    payment_type ENUM('CLIENT','VENDOR','EMPLOYEE') NOT NULL,
    reference_id INT NOT NULL,
    amount       DECIMAL(12,2) NOT NULL,
    payment_date DATE NOT NULL,
    payment_mode ENUM('CASH','UPI','CARD','BANK_TRANSFER') NOT NULL,
    description  VARCHAR(255),
    created_by   INT,
    created_at   TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (created_by) REFERENCES users(id) ON DELETE SET NULL
);

CREATE INDEX idx_payments_date ON payments(payment_date);

-- ─────────────────────────────────────────
-- PETTY CASH
-- ─────────────────────────────────────────

CREATE TABLE IF NOT EXISTS petty_cash (
    id           INT AUTO_INCREMENT PRIMARY KEY,
    category     VARCHAR(100),
    description  VARCHAR(255),
    amount       DECIMAL(10,2) NOT NULL,
    expense_date DATE NOT NULL,
    created_by   INT,
    created_at   TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (created_by) REFERENCES users(id) ON DELETE SET NULL
);

CREATE INDEX idx_pettycash_date ON petty_cash(expense_date);
