-- ============================================================
-- MiniSpotify DB - Laboratorio 6 TEL137
-- Base de datos para Login y Registro de usuarios
-- ============================================================

CREATE DATABASE IF NOT EXISTS minispotify_db;
USE minispotify_db;

-- Tabla de roles
CREATE TABLE IF NOT EXISTS roles (
    id   BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50) NOT NULL UNIQUE
);

-- Tabla de usuarios
CREATE TABLE IF NOT EXISTS users (
    id       BIGINT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50)  NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    enabled  BOOLEAN      DEFAULT TRUE,
    role_id  BIGINT NOT NULL,
    CONSTRAINT fk_user_role FOREIGN KEY (role_id) REFERENCES roles(id)
);

-- Insertar roles base
INSERT IGNORE INTO roles(name) VALUES ('ROLE_ADMIN');
INSERT IGNORE INTO roles(name) VALUES ('ROLE_USER');

-- Usuario ADMIN por defecto
-- password: admin123 (BCrypt)
INSERT IGNORE INTO users(username, password, enabled, role_id)
VALUES ('admin', '$2a$10$7QKG2XUiS6SIY4ym6a5jg.mX8YNjIPRFkAuPdFGRq9/4B/j0TIOEK', true,
        (SELECT id FROM roles WHERE name = 'ROLE_ADMIN'));

-- Usuario USER por defecto
-- password: user123 (BCrypt)
INSERT IGNORE INTO users(username, password, enabled, role_id)
VALUES ('usuario', '$2a$10$MtxlMMQeP5P2RM5eTZcByuG5Y2hm6nEnVPnrWqiYJb0R8KNKAy53e', true,
        (SELECT id FROM roles WHERE name = 'ROLE_USER'));
