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
-- ============================================================================
-- TABLA: mesas
-- Descripción: Información de las mesas del restaurante
-- ============================================================================

CREATE TABLE mesas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    numero_mesa INT NOT NULL UNIQUE,
    capacidad INT NOT NULL,
    ubicacion ENUM('interior', 'exterior', 'terraza', 'vip') DEFAULT 'interior',
    descripcion VARCHAR(255),
    status ENUM('disponible', 'ocupada', 'reservada', 'mantenimiento') DEFAULT 'disponible',
    INDEX idx_status (status),
    INDEX idx_numero (numero_mesa)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Inserción de datos de ejemplo para mesas
INSERT INTO mesas (numero_mesa, capacidad, ubicacion, descripcion, status) VALUES
(1, 4, 'interior', 'Mesa cerca de la ventana con vista al jardín', 'disponible'),
(2, 2, 'interior', 'Mesa íntima para parejas', 'disponible'),
(3, 6, 'exterior', 'Mesa grande en la terraza con vista panorámica', 'disponible'),
(4, 4, 'interior', 'Mesa central del salón principal', 'ocupada'),
(5, 8, 'vip', 'Mesa VIP con servicio premium', 'disponible'),
(6, 4, 'terraza', 'Mesa en terraza con ambiente natural', 'disponible'),
(7, 2, 'interior', 'Mesa junto a la chimenea', 'reservada'),
(8, 4, 'exterior', 'Mesa con vista al jardín de hierbas', 'disponible'),
(9, 6, 'interior', 'Mesa familiar en zona tranquila', 'disponible'),
(10, 4, 'terraza', 'Mesa con vista a las montañas', 'disponible');

-- ============================================================================
-- TABLA: reservas
-- Descripción: Gestión de reservas de mesas
-- ============================================================================
CREATE TABLE reservas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    usuario_id INT NOT NULL,
    mesa_id INT NOT NULL,
    numero_personas INT NOT NULL,
    fecha_reserva DATE NOT NULL,
    hora_reserva TIME NOT NULL,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    notas TEXT,
    status ENUM('pendiente', 'confirmada', 'completada', 'cancelada', 'no_asistio') DEFAULT 'pendiente',
    FOREIGN KEY (usuario_id) REFERENCES usuarios(id) ON DELETE CASCADE,
    FOREIGN KEY (mesa_id) REFERENCES mesas(id) ON DELETE RESTRICT,
    INDEX idx_fecha (fecha_reserva),
    INDEX idx_status (status),
    INDEX idx_usuario (usuario_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Inserción de datos de ejemplo para reservas
INSERT INTO reservas (usuario_id, mesa_id, numero_personas, fecha_reserva, hora_reserva, notas, status) VALUES
(1, 3, 6, '2025-10-10', '19:00:00', 'Celebración de cumpleaños, necesitamos decoración especial', 'confirmada'),
(2, 7, 2, '2025-10-08', '20:30:00', 'Cena romántica, preferencia por mesa tranquila', 'confirmada');

select*from reservas;

-- ============================================================================
-- TABLA: categorias_menu
-- Descripción: Categorías de platos del menú
-- ============================================================================
CREATE TABLE categorias_menu (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    descripcion TEXT,
    orden INT DEFAULT 0,
    status ENUM('activo', 'inactivo') DEFAULT 'activo',
    INDEX idx_orden (orden),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Inserción de datos de ejemplo para categorías
INSERT INTO categorias_menu (nombre, descripcion, orden, status) VALUES
('Entradas', 'Deliciosas entradas andinas para comenzar tu experiencia culinaria', 1, 'activo'),
('Platos Principales', 'Platos típicos de la cocina andina peruana', 2, 'activo'),
('Sopas y Caldos', 'Sopas tradicionales de la sierra peruana', 3, 'activo'),
('Postres', 'Postres tradicionales andinos', 4, 'activo'),
('Bebidas', 'Bebidas típicas y refrescantes', 5, 'activo');

-- ============================================================================
-- TABLA: platos
-- Descripción: Platos del menú del restaurante
-- ============================================================================


CREATE TABLE platos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    categoria_id INT NOT NULL,
    nombre VARCHAR(150) NOT NULL,
    descripcion TEXT NOT NULL,
    precio DECIMAL(10, 2) NOT NULL,
    imagen_url VARCHAR(255),
    tiempo_preparacion INT COMMENT 'Tiempo en minutos',
    ingredientes TEXT,
    es_vegetariano BOOLEAN DEFAULT FALSE,
    es_picante BOOLEAN DEFAULT FALSE,
    status ENUM('disponible', 'agotado', 'descontinuado') DEFAULT 'disponible',
    FOREIGN KEY (categoria_id) REFERENCES categorias_menu(id) ON DELETE RESTRICT,
    INDEX idx_categoria (categoria_id),
    INDEX idx_status (status),
    INDEX idx_precio (precio)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
-- ============================================================================
-- TABLA: pedidos
-- Descripción: Pedidos realizados por los clientes
-- ============================================================================
CREATE TABLE pedidos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    usuario_id INT NOT NULL,
    mesa_id INT,
    reserva_id INT,
    fecha_pedido TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    total DECIMAL(10, 2) NOT NULL,
    metodo_pago ENUM('efectivo', 'tarjeta', 'yape', 'plin', 'transferencia') DEFAULT 'efectivo',
    notas_especiales TEXT,
    status ENUM('pendiente', 'en_preparacion', 'listo', 'entregado', 'cancelado') DEFAULT 'pendiente',
    FOREIGN KEY (usuario_id) REFERENCES usuarios(id) ON DELETE CASCADE,
    FOREIGN KEY (mesa_id) REFERENCES mesas(id) ON DELETE SET NULL,
    FOREIGN KEY (reserva_id) REFERENCES reservas(id) ON DELETE SET NULL,
    INDEX idx_fecha (fecha_pedido),
    INDEX idx_status (status),
    INDEX idx_usuario (usuario_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
-- Inserción de datos de ejemplo para pedidos
INSERT INTO pedidos (usuario_id, mesa_id, reserva_id, total, metodo_pago, notas_especiales, status) VALUES
(1, 3, 1, 180.00, 'tarjeta', 'Sin cebolla en el lomo saltado', 'entregado'),
(2, 7, 2, 110.00, 'efectivo', 'Poco picante por favor', 'en_preparacion');

-- ============================================================================
-- TABLA: detalle_pedidos
-- Descripción: Detalle de los platos en cada pedido
-- ============================================================================
CREATE TABLE detalle_pedidos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    pedido_id INT NOT NULL,
    plato_id INT NOT NULL,
    cantidad INT NOT NULL DEFAULT 1,
    precio_unitario DECIMAL(10, 2) NOT NULL,
    subtotal DECIMAL(10, 2) NOT NULL,
    notas VARCHAR(255),
    status ENUM('pendiente', 'preparando', 'listo', 'entregado') DEFAULT 'pendiente',
    FOREIGN KEY (pedido_id) REFERENCES pedidos(id) ON DELETE CASCADE,
    FOREIGN KEY (plato_id) REFERENCES platos(id) ON DELETE RESTRICT,
    INDEX idx_pedido (pedido_id),
    INDEX idx_plato (plato_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Inserción de datos de ejemplo para detalle de pedidos
INSERT INTO detalle_pedidos (pedido_id, plato_id, cantidad, precio_unitario, subtotal, notas, status) VALUES
(1, 1, 2, 45.00, 90.00, 'Término medio', 'entregado'),
(1, 5, 2, 35.00, 70.00, 'Sin cebolla', 'entregado'),
(1, 6, 2, 15.00, 30.00, NULL, 'entregado'),
(2, 2, 1, 55.00, 55.00, 'Poco picante', 'preparando'),
(2, 3, 2, 25.00, 50.00, 'Bien cocido', 'preparando');

-- ============================================================================
-- TABLA: contactos
-- Descripción: Mensajes de contacto enviados por los usuarios
-- ============================================================================
CREATE TABLE contactos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    telefono VARCHAR(20) NOT NULL,
    mensaje TEXT NOT NULL,
    fecha_envio TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    fecha_respuesta TIMESTAMP NULL,
    respondido_por INT NULL,
    respuesta TEXT,
    status ENUM('nuevo', 'leido', 'respondido', 'archivado') DEFAULT 'nuevo',
    FOREIGN KEY (respondido_por) REFERENCES usuarios(id) ON DELETE SET NULL,
    INDEX idx_fecha (fecha_envio),
    INDEX idx_status (status),
    INDEX idx_email (email)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Inserción de datos de ejemplo para contactos
INSERT INTO contactos (nombre, email, telefono, mensaje, status) VALUES
('Carlos Mendoza', 'carlos.mendoza@gmail.com', '998877665', '¡Excelente servicio! La comida estuvo deliciosa, especialmente la pachamanca. Volveremos pronto.', 'leido'),
('Ana Torres', 'ana.torres@yahoo.com', '987123456', 'Me gustaría saber si tienen opciones vegetarianas en el menú. También quisiera información sobre eventos privados.', 'nuevo');

-- ============================================================================
-- TABLA: sesiones
-- Descripción: Control de sesiones de usuarios
-- ============================================================================
CREATE TABLE sesiones (
    id INT AUTO_INCREMENT PRIMARY KEY,
    usuario_id INT NOT NULL,
    token VARCHAR(255) NOT NULL UNIQUE,
    ip_address VARCHAR(45),
    user_agent VARCHAR(255),
    fecha_inicio TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    fecha_expiracion TIMESTAMP NOT NULL,
    ultima_actividad TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    status ENUM('activa', 'expirada', 'cerrada') DEFAULT 'activa',
    FOREIGN KEY (usuario_id) REFERENCES usuarios(id) ON DELETE CASCADE,
    INDEX idx_token (token),
    INDEX idx_usuario (usuario_id),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Inserción de datos de ejemplo para sesiones
INSERT INTO sesiones (usuario_id, token, ip_address, user_agent, fecha_expiracion, status) VALUES
(1, 'a1b2c3d4e5f6g7h8i9j0k1l2m3n4o5p6', '192.168.1.100', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64)', DATE_ADD(NOW(), INTERVAL 7 DAY), 'activa'),
(2, 'z9y8x7w6v5u4t3s2r1q0p9o8n7m6l5k4', '192.168.1.101', 'Mozilla/5.0 (iPhone; CPU iPhone OS 14_0)', DATE_ADD(NOW(), INTERVAL 7 DAY), 'activa');

-- ============================================================================
-- TABLA: valoraciones
-- Descripción: Valoraciones y reseñas de platos por usuarios
-- ============================================================================
CREATE TABLE valoraciones (
    id INT AUTO_INCREMENT PRIMARY KEY,
    usuario_id INT NOT NULL,
    plato_id INT NOT NULL,
    pedido_id INT,
    calificacion INT NOT NULL CHECK (calificacion BETWEEN 1 AND 5),
    comentario TEXT,
    fecha_valoracion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    status ENUM('publicada', 'pendiente', 'rechazada') DEFAULT 'publicada',
    FOREIGN KEY (usuario_id) REFERENCES usuarios(id) ON DELETE CASCADE,
    FOREIGN KEY (plato_id) REFERENCES platos(id) ON DELETE CASCADE,
    FOREIGN KEY (pedido_id) REFERENCES pedidos(id) ON DELETE SET NULL,
    INDEX idx_plato (plato_id),
    INDEX idx_calificacion (calificacion),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Inserción de datos de ejemplo para valoraciones
INSERT INTO valoraciones (usuario_id, plato_id, pedido_id, calificacion, comentario, status) VALUES
(1, 1, 1, 5, 'La pachamanca estaba espectacular, los sabores muy auténticos y la presentación impecable', 'publicada'),
(2, 2, 2, 4, 'Muy rico el cuy chactado, aunque esperaba que estuviera un poco más crocante', 'publicada');

-- ============================================================================
-- FIN DEL SCRIPT
-- ============================================================================

-- Mensaje de confirmación
SELECT 'Base de datos SUMAK MIKUY creada exitosamente con 10 tablas' AS mensaje;
SELECT status FROM platos WHERE status = 'disponible';


USE sumak_mikuy;

-- ============================================================================
-- TABLA: platos
-- ============================================================================
CREATE TABLE platos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    categoria_id INT NOT NULL,
    nombre VARCHAR(150) NOT NULL,
    descripcion TEXT NOT NULL,
    precio DECIMAL(10, 2) NOT NULL,
    imagen_url VARCHAR(255),
    tiempo_preparacion INT COMMENT 'Tiempo en minutos',
    ingredientes TEXT,
    es_vegetariano BOOLEAN DEFAULT FALSE,
    es_picante BOOLEAN DEFAULT FALSE,
    status ENUM('disponible', 'agotado', 'descontinuado') DEFAULT 'disponible',
    FOREIGN KEY (categoria_id) REFERENCES categorias_menu(id) ON DELETE RESTRICT,
    INDEX idx_categoria (categoria_id),
    INDEX idx_status (status),
    INDEX idx_precio (precio)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================================================
-- INSERTAR PLATOS DEL MENÚ ANDINO
-- ============================================================================

INSERT INTO platos (nombre, descripcion, precio, categoria, estado) VALUES
('Papa a la Huancaína', 'Papas sancochadas con salsa de ají amarillo, queso fresco, leche y huevo duro.', 12.00, 'Entradas', 'disponible'),
('Tamal', 'Masa de maíz sazonada con ají y rellena de pollo, envuelta en hoja de plátano.', 10.00, 'Entradas', 'disponible'),
('Ocopa', 'Papas bañadas con salsa de huacatay, maní, queso y ají mirasol.', 11.00, 'Entradas', 'disponible'),
('Choclo con queso', 'Choclo tierno acompañado con rodajas de queso fresco serrano.', 9.00, 'Entradas', 'disponible'),
('Sopa de quinua', 'Caldo con quinua, verduras, papa y trozos de carne.', 10.00, 'Entradas', 'disponible'),
('Crema de calabaza', 'Sopa cremosa hecha con zapallo loche, cebolla, leche y pan tostado.', 10.00, 'Entradas', 'disponible'),
('Picante de yuyo', 'Algas marinas cocidas con papa, maní molido y ají colorado.', 11.00, 'Entradas', 'disponible'),
('Ensalada de quinua con ternera', 'Quinua cocida con trozos de carne, tomate, cebolla y palta.', 13.00, 'Entradas', 'disponible'),
('Papa con huevo', 'Papas sancochadas servidas con huevo frito, cebolla y tomate.', 8.00, 'Entradas', 'disponible'),
('Pachamanca a la olla', 'Carne de cerdo, pollo y res cocidas con hierbas andinas, papas, habas y camote.', 22.00, 'Platos Fuertes', 'disponible'),
('Caldo de mote', 'Sopa espesa con mote de maíz, carne de res, papa y hierbas aromáticas.', 18.00, 'Platos Fuertes', 'disponible'),
('Cuy chactado', 'Cuy frito al estilo andino, acompañado con papas doradas y ensalada criolla.', 25.00, 'Platos Fuertes', 'disponible'),
('Rocoto relleno con pastel de papa', 'Rocoto relleno con carne molida, maní, pasas y acompañado con pastel de papa.', 20.00, 'Platos Fuertes', 'disponible'),
('Picante de trigo', 'Trigo guisado con carne de res, ají panca, papa y arvejas.', 17.00, 'Platos Fuertes', 'disponible'),
('Chanfainita', 'Guiso de bofe de res con papa, ají panca y cebolla.', 16.00, 'Platos Fuertes', 'disponible'),
('Patita con maní', 'Patitas de cerdo cocidas con maní molido, papa y hierbas andinas.', 18.00, 'Platos Fuertes', 'disponible'),
('Trucha frita con ensalada', 'Trucha dorada servida con papas fritas y ensalada de cebolla y tomate.', 19.00, 'Platos Fuertes', 'disponible'),
('Olluquito con charqui', 'Olluco cortado en tiras con charqui (carne seca) y ají amarillo.', 17.00, 'Platos Fuertes', 'disponible'),
('Mazamorra de calabaza', 'Postre hecho con calabaza, leche, canela y clavo de olor.', 7.00, 'Postres', 'disponible'),
('Homuta', 'Dulce de maíz molido con pasas, azúcar, canela y envuelto en hoja de choclo.', 6.00, 'Postres', 'disponible'),
('Dulce de quinua con leche', 'Postre cremoso preparado con quinua, leche, azúcar y canela.', 7.00, 'Postres', 'disponible'),
('Chapanas', 'Masa de yuca con chancaca y anís, cocida envuelta en hoja de plátano.', 6.00, 'Postres', 'disponible'),
('Rosquitas de anís', 'Galletas suaves hechas con harina, huevo, anís y mantequilla.', 5.00, 'Postres', 'disponible'),
('Queso helado', 'Helado artesanal con leche, coco rallado, canela y vainilla.', 8.00, 'Postres', 'disponible'),
('Mazamorra de tuna', 'Dulce elaborado con pulpa de tuna, maicena, azúcar y clavo de olor.', 7.00, 'Postres', 'disponible'),
('Galletas de chuño', 'Galletas crocantes hechas con chuño, mantequilla y azúcar rubia.', 6.00, 'Postres', 'disponible'),
('Mazamorra de maíz', 'Tradicional postre de maíz morado con frutas secas y canela.', 7.00, 'Postres', 'disponible'),
('Mate de muña', 'Infusión natural de hojas de muña con aroma mentolado y propiedades digestivas.', 5.00, 'Bebidas', 'disponible'),
('Mate de coca', 'Infusión de hojas de coca con efecto energizante y antioxidante.', 5.00, 'Bebidas', 'disponible'),
('Chicha de Jora', 'Bebida fermentada de maíz jora con sabor ligeramente ácido.', 6.00, 'Bebidas', 'disponible'),
('Chicha de quinua', 'Refrescante bebida hecha con quinua cocida, piña y canela.', 6.00, 'Bebidas', 'disponible'),
('Jugo de sauco', 'Jugo natural de sauco con agua, azúcar y limón.', 5.00, 'Bebidas', 'disponible'),
('Chocolate caliente andino', 'Chocolate espeso preparado con leche, cacao nativo y canela.', 7.00, 'Bebidas', 'disponible'),
('Jugo de aguaymanto', 'Bebida natural hecha con aguaymanto fresco y miel.', 6.00, 'Bebidas', 'disponible'),
('Ponche de habas', 'Bebida caliente elaborada con habas, leche, canela y clavo de olor.', 6.00, 'Bebidas', 'disponible'),
('Emoliente', 'Infusión tibia de cebada, linaza, hierbas medicinales y limón.', 5.00, 'Bebidas', 'disponible');

SELECT * FROM platos;

ALTER TABLE platos
ADD COLUMN categoria VARCHAR(50) AFTER precio;
INSERT INTO platos (nombre, descripcion, precio, categoria_id, estado) VALUES
('Papa a la Huancaína', 'Papas sancochadas con salsa de ají amarillo, queso fresco, leche y huevo duro.', 12.00, 1, 'disponible'),
('Tamal', 'Masa de maíz sazonada con ají y rellena de pollo, envuelta en hoja de plátano.', 10.00, 1, 'disponible'),
('Ocopa', 'Papas bañadas con salsa de huacatay, maní, queso y ají mirasol.', 11.00, 1, 'disponible'),
('Pachamanca a la olla', 'Carne de cerdo, pollo y res cocidas con hierbas andinas, papas, habas y camote.', 22.00, 2, 'disponible'),
('Cuy chactado', 'Cuy frito al estilo andino, acompañado con papas doradas y ensalada criolla.', 25.00, 2, 'disponible'),
('Mazamorra de calabaza', 'Postre hecho con calabaza, leche, canela y clavo de olor.', 7.00, 3, 'disponible'),
('Mate de coca', 'Infusión de hojas de coca con efecto energizante y antioxidante.', 5.00, 4, 'disponible');
SELECT * FROM platos;
ALTER TABLE platos ADD COLUMN estado ENUM('disponible', 'no disponible') DEFAULT 'disponible' AFTER categoria;
SELECT * FROM categorias_menu;

CREATE TABLE IF NOT EXISTS reserva_platos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    reserva_id INT NOT NULL,
    plato_id INT NOT NULL,
    cantidad INT DEFAULT 1,
    FOREIGN KEY (reserva_id) REFERENCES reservas(id) ON DELETE CASCADE,
    FOREIGN KEY (plato_id) REFERENCES platos(id) ON DELETE CASCADE
);

select * from usuarios;

SHOW DATABASES;

