-- ============================================================================
-- SCRIPT SQL PARA BASE DE DATOS: SUMAK MIKUY
-- Sistema de Gestión de Restaurante Andino
-- ============================================================================

-- Crear la base de datos
DROP DATABASE IF EXISTS sumak_mikuy;
CREATE DATABASE sumak_mikuy CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE sumak_mikuy;

-- ============================================================================
-- TABLA: usuarios
-- Descripción: Almacena información de usuarios registrados
-- ============================================================================
CREATE TABLE usuarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombres VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    direccion VARCHAR(255) NOT NULL,
    celular VARCHAR(20) NOT NULL,
    provider ENUM('local', 'google', 'facebook') DEFAULT 'local',
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    ultima_sesion TIMESTAMP NULL,
    status ENUM('activo', 'inactivo', 'suspendido') DEFAULT 'activo',
    INDEX idx_email (email),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
-- Inserción de datos de ejemplo para usuarios
INSERT INTO usuarios (nombres, email, password, direccion, celular, provider, status) VALUES
('Juan Pérez García', 'juan.perez@gmail.com', '$2y$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 'Av. Los Incas 123, San Vicente de Cañete', '987654321', 'local', 'activo'),
('María González López', 'maria.gonzalez@hotmail.com', '$2y$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 'Jr. Miraflores 456, San Vicente de Cañete', '912345678', 'google', 'activo');

select * from usuarios;
