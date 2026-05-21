USE dgaresc1105_BBDD;

SET FOREIGN_KEY_CHECKS = 0;

DROP TABLE IF EXISTS cita;
DROP TABLE IF EXISTS cliente;
DROP TABLE IF EXISTS peluquero;
DROP TABLE IF EXISTS servicio;
DROP TABLE IF EXISTS tienda;
DROP TABLE IF EXISTS usuario;

DROP TABLE IF EXISTS CITA;
DROP TABLE IF EXISTS CLIENTE;
DROP TABLE IF EXISTS PELUQUERO;
DROP TABLE IF EXISTS SERVICIO;
DROP TABLE IF EXISTS TIENDA;
DROP TABLE IF EXISTS USUARIO;

DROP TABLE IF EXISTS alquiler;
DROP TABLE IF EXISTS coche;

SET FOREIGN_KEY_CHECKS = 1;

CREATE TABLE usuario (
    idUsuario INT AUTO_INCREMENT PRIMARY KEY,
    nombreUsuario VARCHAR(50) NOT NULL UNIQUE,
    contrasena VARCHAR(255) NOT NULL,
    rol VARCHAR(20) NOT NULL,
    fotoPerfil VARCHAR(255)
);

CREATE TABLE cliente (
    idCliente INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL,
    apellidos VARCHAR(100) NOT NULL,
    dni VARCHAR(20) NOT NULL,
    telefono VARCHAR(20),
    email VARCHAR(100),
    idUsuario INT NOT NULL UNIQUE,
    foto VARCHAR(255) DEFAULT '/var/www/html/dgaresc1105/barber/imagenes/imagenPorDefectoCliente.png',
    CONSTRAINT fk_cliente_usuario
        FOREIGN KEY (idUsuario) REFERENCES usuario(idUsuario)
);

CREATE TABLE peluquero (
    idPeluquero INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL,
    apellidos VARCHAR(100) NOT NULL,
    telefono VARCHAR(20),
    email VARCHAR(100),
    especialidad VARCHAR(100),
    foto VARCHAR(255) DEFAULT '/var/www/html/dgaresc1105/barber/imagenes/imagenPorDefecto.jpg',
    idUsuario INT NOT NULL UNIQUE,
    CONSTRAINT fk_peluquero_usuario
        FOREIGN KEY (idUsuario) REFERENCES usuario(idUsuario)
);

CREATE TABLE servicio (
    idServicio INT AUTO_INCREMENT PRIMARY KEY,
    nombreServicio VARCHAR(100) NOT NULL,
    duracion INT NOT NULL,
    precio DECIMAL(10,2) NOT NULL
);

CREATE TABLE tienda (
    idTienda INT AUTO_INCREMENT PRIMARY KEY,
    nombreTienda VARCHAR(100) NOT NULL,
    direccion VARCHAR(150),
    telefono VARCHAR(20),
    horario VARCHAR(100)
);

CREATE TABLE cita (
    idCita INT AUTO_INCREMENT PRIMARY KEY,
    fecha DATE NOT NULL,
    horaInicio TIME NOT NULL,
    horaFin TIME NOT NULL,
    estadoCita VARCHAR(20) NOT NULL,
    idCliente INT NOT NULL,
    idPeluquero INT NOT NULL,
    idServicio INT NOT NULL,
    CONSTRAINT fk_cita_cliente
        FOREIGN KEY (idCliente) REFERENCES cliente(idCliente),
    CONSTRAINT fk_cita_peluquero
        FOREIGN KEY (idPeluquero) REFERENCES peluquero(idPeluquero),
    CONSTRAINT fk_cita_servicio
        FOREIGN KEY (idServicio) REFERENCES servicio(idServicio)
);

INSERT INTO usuario (nombreUsuario, contrasena, rol, fotoPerfil)
VALUES
('peluquero1', '1234', 'PELUQUERO', NULL),
('cliente1', '1234', 'CLIENTE', NULL);

INSERT INTO cliente (nombre, apellidos, dni, telefono, email, idUsuario, foto)
VALUES
('Laura', 'Martínez Ruiz', '22222222B', '600333444', 'laura@barberquotes.com', 2, '/var/www/html/dgaresc1105/barber/imagenes/imagenPorDefectoCliente.png');

INSERT INTO peluquero (nombre, apellidos, telefono, email, especialidad, foto, idUsuario)
VALUES
('Carlos', 'García López', '600111222', 'carlos@barberquotes.com', 'Corte masculino y barba', '/var/www/html/dgaresc1105/barber/imagenes/imagenPorDefecto.jpg', 1);

INSERT INTO servicio (nombreServicio, duracion, precio)
VALUES
('Corte de pelo', 30, 12.00),
('Arreglo de barba', 20, 8.00),
('Corte + barba', 45, 18.00);

INSERT INTO tienda (nombreTienda, direccion, telefono, horario)
VALUES
('Barber Quotes', 'Calle Principal 1', '600000000', 'Lunes a Viernes 09:00 - 20:00');

INSERT INTO cita (fecha, horaInicio, horaFin, estadoCita, idCliente, idPeluquero, idServicio)
VALUES
('2026-05-20', '10:00:00', '10:30:00', 'CONFIRMADA', 1, 1, 1),
('2026-05-20', '12:00:00', '12:45:00', 'CONFIRMADA', 1, 1, 3);