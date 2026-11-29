-- =============================================================
-- Practica: Persistencia en Bases de Datos Relacionales
-- Alumna: Gabriela Mejias Ruiz (GMR)
-- Motor: MySQL Server, localhost:3306
-- =============================================================

-- 1) Crear la base de datos si todavía no existe.
CREATE DATABASE IF NOT EXISTS `hotelGMR`
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

-- 2) Seleccionar la base de datos donde se creará la tabla.
USE `hotelGMR`;

-- 3) Crear la tabla con los seis atributos solicitados en la práctica.
CREATE TABLE IF NOT EXISTS `clienteGMR` (
  `idCliente` INT NOT NULL AUTO_INCREMENT,
  `nombre` VARCHAR(100) NOT NULL,
  `apellidos` VARCHAR(150) NOT NULL,
  `email` VARCHAR(150) NOT NULL,
  `dni` VARCHAR(20) NOT NULL,
  `clave` VARCHAR(255) NOT NULL,
  PRIMARY KEY (`idCliente`)
) ENGINE=InnoDB
  DEFAULT CHARACTER SET=utf8mb4
  COLLATE=utf8mb4_unicode_ci;

-- 4) Asegurar la longitud de DNI también en tablas creadas anteriormente.
-- CREATE TABLE IF NOT EXISTS no modifica columnas de una tabla ya existente.
ALTER TABLE `clienteGMR`
  MODIFY COLUMN `dni` VARCHAR(20) NOT NULL;

-- 5) Comprobaciones: deben aparecer hotelGMR y clienteGMR.
SELECT DATABASE() AS base_de_datos_seleccionada;
SHOW TABLES;
DESCRIBE `clienteGMR`;
