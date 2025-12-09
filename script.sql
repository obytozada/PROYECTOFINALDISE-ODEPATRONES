drop database if exists db_marcacion_asistencia;
create database db_marcacion_asistencia;
use db_marcacion_asistencia;

CREATE TABLE tipo_documento (
    id_tipo_documento INT NOT NULL PRIMARY KEY,
    descripcion VARCHAR(45) NOT NULL
);

CREATE TABLE cargo (
    id_cargo INT NOT NULL PRIMARY KEY AUTO_INCREMENT,
    descripcion VARCHAR(50) NOT NULL
);

INSERT INTO cargo (descripcion) VALUES
('Administrador'),
('Asistente'),
('Supervisor'),
('Recepcionista'),
('Contador'),
('Secretaria'),
('Soporte TI'),
('Vigilante'),
('Recursos Humanos'),
('Auxiliar');

CREATE TABLE empleado (
    id_empleado INT NOT NULL PRIMARY KEY AUTO_INCREMENT,
    id_tipo_documento INT NOT NULL,
    id_cargo INT NOT NULL,
    genero VARCHAR(15) NOT NULL,
    nro_documento VARCHAR(20) NOT NULL,
    nombres VARCHAR(45) NOT NULL,
    apellido_paterno VARCHAR(45) NOT NULL,
    apellido_materno VARCHAR(45) NOT NULL,
    fecha_nacimiento DATE,
    direccion VARCHAR(160),
    telefono VARCHAR(11),
    correo_electronico VARCHAR(160),
    fecha_ingreso DATETIME NOT NULL,
    FOREIGN KEY (id_tipo_documento) REFERENCES tipo_documento(id_tipo_documento) ON UPDATE CASCADE ON DELETE RESTRICT,
	FOREIGN KEY (id_cargo) REFERENCES cargo(id_cargo) ON UPDATE CASCADE ON DELETE RESTRICT
);

CREATE TABLE asistencias (
    id_asistencia INT NOT NULL PRIMARY KEY AUTO_INCREMENT,
    id_empleado INT NOT NULL,
    fecha DATE NOT NULL,
    hora_entrada TIME NOT NULL,
    hora_salida TIME DEFAULT NULL,
    observacion VARCHAR(255) DEFAULT NULL, 
    creado_en DATETIME DEFAULT CURRENT_TIMESTAMP,
    actualizado_en DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_asistencia_empleado FOREIGN KEY (id_empleado)
        REFERENCES empleado(id_empleado)
        ON UPDATE CASCADE
        ON DELETE CASCADE,
    UNIQUE KEY uk_empleado_fecha (id_empleado, fecha) 
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

INSERT INTO tipo_documento (id_tipo_documento, descripcion) VALUES
(1, 'DNI'),
(2, 'Carnet'),
(3, 'Pasaporte');

INSERT INTO empleado (
    id_empleado,
    id_tipo_documento,
    id_cargo,
    genero,
    nro_documento,
    nombres,
    apellido_paterno,
    apellido_materno,
    fecha_nacimiento,
    direccion,
    telefono,
    correo_electronico,
    fecha_ingreso
) VALUES

(1, 1,  2, 'Masculino', '78451236', 'Juan', 'Perez', 'Gomez', '1990-05-15', 'Av. Lima 123', '999888777', 'juan.perez@gmail.com', '2024-11-30 08:00:00'),

(2, 2, 1, 'Femenino', 'C1234567', 'Maria', 'Lopez', 'Ramos', '1995-08-20', 'Jr. Arequipa 456', '988777666', 'maria.lopez@gmail.com', '2024-11-30 08:05:00'),

(3, 1, 2, 'Masculino', '74589632', 'Carlos', 'Sanchez', 'Torres', '1988-03-10', 'Av. Grau 789', '977666555', 'carlos.sanchez@gmail.com', '2024-11-30 08:10:00'),

(4, 3, 1, 'Femenino', 'P9874563', 'Lucia', 'Martinez', 'Vega', '1997-01-25', 'Calle Los Olivos 321', '966555444', 'lucia.martinez@gmail.com', '2024-11-30 08:15:00'),

(5, 1,2, 'Masculino', '71234569', 'Pedro', 'Castro', 'Huaman', '1985-11-05', 'Av. Universitaria 852', '955444333', 'pedro.castro@gmail.com', '2024-11-30 08:20:00'),

(6, 2, 4, 'Femenino', 'C7654321', 'Ana', 'Flores', 'Mendoza', '1998-07-14', 'Jr. Ayacucho 159', '944333222', 'ana.flores@gmail.com', '2024-11-30 08:25:00'),

(7, 1, 5, 'Masculino', '70123456', 'Luis', 'Ramirez', 'Salazar', '1992-02-18', 'Av. El Sol 951', '933222111', 'luis.ramirez@gmail.com', '2024-11-30 08:30:00'),

(8, 3, 2, 'Masculino', 'P4567891', 'Jorge', 'Quispe', 'Condori', '1983-09-22', 'Calle San Martin 753', '922111000', 'jorge.quispe@gmail.com', '2024-11-30 08:35:00'),

(9, 1,1, 'Femenino', '73456987', 'Rosa', 'Navarro', 'Pineda', '1991-12-03', 'Av. Industrial 369', '911000999', 'rosa.navarro@gmail.com', '2024-11-30 08:40:00'),

(10, 2, 4, 'Masculino', 'C1122334', 'Miguel', 'Ortega', 'Aguilar', '2000-04-09', 'Jr. Las Flores 147', '900999888', 'miguel.ortega@gmail.com', '2024-11-30 08:45:00');

INSERT INTO asistencias (id_empleado, fecha, hora_entrada, hora_salida, observacion) VALUES
-- Semana 1
(1, '2025-11-03', '08:00:00', '17:00:00', NULL),
(2, '2025-11-03', '08:05:00', '17:10:00', NULL),
(3, '2025-11-03', '08:10:00', '17:05:00', NULL),
(4, '2025-11-03', '08:15:00', '17:10:00', NULL),
(5, '2025-11-03', '08:20:00', '17:15:00', NULL),

(1, '2025-11-04', '08:02:00', '17:02:00', NULL),
(2, '2025-11-04', '08:06:00', '17:12:00', NULL),
(3, '2025-11-04', '08:09:00', '17:06:00', NULL),
(4, '2025-11-04', '08:14:00', '17:09:00', NULL),
(5, '2025-11-04', '08:19:00', '17:14:00', NULL),

(1, '2025-11-05', '08:01:00', '17:01:00', NULL),
(2, '2025-11-05', '08:04:00', '17:08:00', NULL),
(3, '2025-11-05', '08:08:00', '17:03:00', NULL),
(4, '2025-11-05', '08:13:00', '17:07:00', NULL),
(5, '2025-11-05', '08:18:00', '17:12:00', NULL),

(1, '2025-11-06', '08:00:00', '17:00:00', NULL),
(2, '2025-11-06', '08:05:00', '17:05:00', NULL),
(3, '2025-11-06', '08:10:00', '17:08:00', NULL),
(4, '2025-11-06', '08:15:00', '17:10:00', NULL),
(5, '2025-11-06', '08:20:00', '17:15:00', NULL),

(1, '2025-11-07', '08:01:00', '17:01:00', NULL),
(2, '2025-11-07', '08:06:00', '17:06:00', NULL),
(3, '2025-11-07', '08:09:00', '17:09:00', NULL),
(4, '2025-11-07', '08:12:00', '17:12:00', NULL),
(5, '2025-11-07', '08:18:00', '17:18:00', NULL),

-- Semana 2
(1, '2025-11-10', '08:00:00', '17:00:00', NULL),
(2, '2025-11-10', '08:05:00', '17:10:00', NULL),
(3, '2025-11-10', '08:10:00', '17:05:00', NULL),
(4, '2025-11-10', '08:15:00', '17:10:00', NULL),
(5, '2025-11-10', '08:20:00', '17:15:00', NULL),

(1, '2025-11-11', '08:02:00', '17:02:00', NULL),
(2, '2025-11-11', '08:06:00', '17:12:00', NULL),
(3, '2025-11-11', '08:09:00', '17:06:00', NULL),
(4, '2025-11-11', '08:14:00', '17:09:00', NULL),
(5, '2025-11-11', '08:19:00', '17:14:00', NULL),

(1, '2025-11-12', '08:01:00', '17:01:00', NULL),
(2, '2025-11-12', '08:04:00', '17:08:00', NULL),
(3, '2025-11-12', '08:08:00', '17:03:00', NULL),
(4, '2025-11-12', '08:13:00', '17:07:00', NULL),
(5, '2025-11-12', '08:18:00', '17:12:00', NULL),

(1, '2025-11-13', '08:00:00', '17:00:00', NULL),
(2, '2025-11-13', '08:05:00', '17:05:00', NULL),
(3, '2025-11-13', '08:10:00', '17:08:00', NULL),
(4, '2025-11-13', '08:15:00', '17:10:00', NULL),
(5, '2025-11-13', '08:20:00', '17:15:00', NULL),

(1, '2025-11-14', '08:01:00', '17:01:00', NULL),
(2, '2025-11-14', '08:06:00', '17:06:00', NULL),
(3, '2025-11-14', '08:09:00', '17:09:00', NULL),
(4, '2025-11-14', '08:12:00', '17:12:00', NULL),
(5, '2025-11-14', '08:18:00', '17:18:00', NULL);

select * from empleado;
select * from asistencias;
