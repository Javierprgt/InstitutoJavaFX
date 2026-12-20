CREATE DATABASE IF NOT EXISTS instituto
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE instituto;

-- Orden inverso por claves foráneas para poder reejecutar limpio
DROP TABLE IF EXISTS notas;
DROP TABLE IF EXISTS usuarios;
DROP TABLE IF EXISTS asignaturas;
DROP TABLE IF EXISTS estudiantes;

CREATE TABLE IF NOT EXISTS estudiantes (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    apellido VARCHAR(100) NOT NULL,
    carrera VARCHAR(100) NOT NULL,
    edad INT NOT NULL,
    promedio DECIMAL(5,2) NOT NULL
);

CREATE TABLE IF NOT EXISTS asignaturas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    creditos INT NOT NULL
);

CREATE TABLE IF NOT EXISTS usuarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    usuario VARCHAR(50) NOT NULL UNIQUE,
    contrasena VARCHAR(255) NOT NULL,
    perfil ENUM('ESTUDIANTE','PROFESOR') NOT NULL,
    estudiante_id INT UNIQUE,
    FOREIGN KEY (estudiante_id) REFERENCES estudiantes(id),
    CHECK ((perfil='ESTUDIANTE' AND estudiante_id IS NOT NULL)
        OR (perfil='PROFESOR' AND estudiante_id IS NULL))
);

CREATE TABLE IF NOT EXISTS notas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    estudiante_id INT NOT NULL,
    asignatura_id INT NOT NULL,
    profesor_id INT NOT NULL,
    calificacion DECIMAL(4,2) NOT NULL,
    FOREIGN KEY (estudiante_id) REFERENCES estudiantes(id),
    FOREIGN KEY (asignatura_id) REFERENCES asignaturas(id),
    FOREIGN KEY (profesor_id) REFERENCES usuarios(id),
    CHECK (calificacion BETWEEN 0 AND 10),
    UNIQUE (estudiante_id, asignatura_id)
);

-- 8 estudiantes (mínimo 8)
INSERT INTO estudiantes (id, nombre, apellido, carrera, edad, promedio) VALUES
    (1, 'Ana',    'Lopez',   'Software',   20, 9.20),
    (2, 'Luis',   'Perez',   'Redes',      21, 8.00),
    (3, 'Maria',  'Torres',  'Software',   19, 9.25),
    (4, 'Diego',  'Vera',    'Redes',      22, 8.50),
    (5, 'Sofia',  'Ruiz',    'Software',   20, 9.00),
    (6, 'Carlos', 'Mendoza', 'Software',   21, 8.40),
    (7, 'Valeria','Naranjo', 'Redes',      20, 9.10),
    (8, 'Mateo',  'Reyes',   'Software',   23, 7.80);

-- 6 asignaturas (mínimo 6)
INSERT INTO asignaturas (id, nombre, creditos) VALUES
    (1, 'Programacion Orientada a Objetos', 4),
    (2, 'Sistemas Operativos',              3),
    (3, 'Base de Datos',                    4),
    (4, 'Desarrollo de Software',           3),
    (5, 'Redes',                            3),
    (6, 'Ingenieria de Requisitos',         3);

-- 10 usuarios: 8 estudiantes + 2 profesores (mínimo 10)
INSERT INTO usuarios (id, usuario, contrasena, perfil, estudiante_id) VALUES
    (1,  'ana',       SHA2('ana123', 256),      'ESTUDIANTE', 1),
    (2,  'luis',      SHA2('luis123', 256),     'ESTUDIANTE', 2),
    (3,  'maria',     SHA2('maria123', 256),    'ESTUDIANTE', 3),
    (4,  'profesor',  SHA2('profe123', 256),    'PROFESOR',   NULL),
    (5,  'profesor2', SHA2('profe456', 256),    'PROFESOR',   NULL),
    (6,  'diego',     SHA2('diego123', 256),    'ESTUDIANTE', 4),
    (7,  'sofia',     SHA2('sofia123', 256),    'ESTUDIANTE', 5),
    (8,  'carlos',    SHA2('carlos123', 256),   'ESTUDIANTE', 6),
    (9,  'valeria',   SHA2('valeria123', 256),  'ESTUDIANTE', 7),
    (10, 'mateo',     SHA2('mateo123', 256),    'ESTUDIANTE', 8);

-- 15 notas (mínimo 15, una por estudiante y asignatura, entre 0 y 10)
INSERT INTO notas (estudiante_id, asignatura_id, profesor_id, calificacion) VALUES
    (1, 1, 4, 9.50),
    (2, 1, 4, 8.00),
    (3, 2, 5, 9.25),
    (1, 3, 5, 9.20),
    (2, 2, 5, 8.75),
    (3, 1, 4, 9.40),
    (4, 1, 4, 8.50),
    (4, 5, 5, 8.80),
    (5, 1, 4, 9.10),
    (5, 4, 5, 9.00),
    (6, 3, 4, 8.20),
    (6, 6, 5, 8.60),
    (7, 2, 4, 9.00),
    (7, 5, 5, 9.30),
    (8, 4, 4, 7.80);

SELECT * FROM estudiantes;
SELECT * FROM asignaturas;
SELECT id, usuario, perfil, estudiante_id FROM usuarios;
SELECT * FROM notas;