-- Base de datos de la tienda de videojuegos
CREATE DATABASE IF NOT EXISTS tienda_videojuegos CHARSET utf8mb4 COLLATE utf8mb4_spanish2_ci;
USE tienda_videojuegos;

-- Tabla compatible con la clase Videojuegos.java
CREATE TABLE IF NOT EXISTS videojuegos (
	idVideojuego INT NOT NULL AUTO_INCREMENT,
	titulo VARCHAR(100) NOT NULL,
	plataforma VARCHAR(50) NOT NULL,
	precio DOUBLE NOT NULL,
	PRIMARY KEY (idVideojuego)
);

-- Usuario con el que se conecta Hibernate (ver hibernate.cfg.xml)
CREATE USER IF NOT EXISTS 'hibernateUser'@'localhost' IDENTIFIED BY 'Studium2025#';
GRANT SELECT, INSERT, UPDATE, DELETE ON tienda_videojuegos.* TO 'hibernateUser'@'localhost';
