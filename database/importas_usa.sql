-- Esquema independiente: no modifica control_de_stock.
CREATE DATABASE IF NOT EXISTS importas_usa CHARACTER SET utf8mb4;
USE importas_usa;
CREATE TABLE IF NOT EXISTS producto (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    descripcion VARCHAR(255),
    marca VARCHAR(80) NOT NULL,
    precio DECIMAL(12,2) NOT NULL CHECK (precio >= 0),
    costo DECIMAL(12,2) NOT NULL CHECK (costo >= 0),
    cantidad INT NOT NULL DEFAULT 0 CHECK (cantidad >= 0)
);
