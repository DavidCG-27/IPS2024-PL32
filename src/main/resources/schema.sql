--Primero se deben borrar todas las tablas (de detalle a maestro) y lugo anyadirlas (de maestro a detalle)
--(en este caso en cada aplicacion se usa solo una tabla, por lo que no hace falta)

--Para giis.demo.tkrun:
drop table Empleados
drop table Horarios
drop table Instalaciones
drop table Asignacion_Empleados
drop table Equipos
drop table Es_Jugador
drop table Facturas
drop table Entradas

CREATE TABLE Empleados (
    dni VARCHAR(20) PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL,
    apellido VARCHAR(50) NOT NULL,
    telefono VARCHAR(15),
    fecha_nacimiento DATE NOT NULL,
    posicion VARCHAR(50),
    salario DECIMAL(10, 2) NOT NULL,
    es_deportivo BOOLEAN DEFAULT FALSE,
);

CREATE TABLE Horarios (
    id INT PRIMARY KEY AUTO_INCREMENT,
    h_inicio TIME NOT NULL,
    h_fin TIME NOT NULL,
    fecha DATE NOT NULL
);

CREATE TABLE Instalaciones (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nombre_instalacion VARCHAR(100) NOT NULL
);

CREATE TABLE Asignacion_Empleados (
    empleado_id VARCHAR(20),
    horario_id INT,
    tipo_reserva VARCHAR(50),
    PRIMARY KEY (empleado_id, horario_id),
    FOREIGN KEY (empleado_id) REFERENCES Empleados(dni),
    FOREIGN KEY (horario_id) REFERENCES Horario(id),
    CHECK (tipo_reserva IN ('TRABAJO', 'ENTREVISTA'))
);

CREATE TABLE Asignacion_Instalacion (
    instalacion_id INT,
    horario_id INT,
    PRIMARY KEY (instalacion_id, horario_id),
    FOREIGN KEY (instalacion_id) REFERENCES Instalacion(id),
    FOREIGN KEY (horario_id) REFERENCES Horario(id)
);

CREATE TABLE Equipos (
    id_equipo INT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(100) NOT NULL,
    es_profesional BOOLEAN NOT NULL,        
    es_primer_equipo BOOLEAN,              
    categoria VARCHAR(50),                  
    id_primer_entrenador INT NOT NULL,      
    id_segundo_entrenador INT NOT NULL,     
    CONSTRAINT fk_primer_entrenador FOREIGN KEY (id_primer_entrenador) REFERENCES Empleado(id_empleado),
    CONSTRAINT fk_segundo_entrenador FOREIGN KEY (id_segundo_entrenador) REFERENCES Empleado(id_empleado),
    CHECK ((es_profesional = TRUE AND categoria IS NULL) OR (es_profesional = FALSE AND categoria IS NOT NULL)),
    CHECK (es_profesional = FALSE OR es_primer_equipo IS NOT NULL)
);

CREATE TABLE Es_Jugador (
    id_jugador VARCHAR(20),
    id_equipo INT,
    PRIMARY KEY (id_jugador, id_equipo),
    FOREIGN KEY (id_jugador) REFERENCES Jugadores(dni),
    FOREIGN KEY (id_equipo) REFERENCES Equipos(id)
);

CREATE TABLE Facturas (
    id INT PRIMARY KEY AUTO_INCREMENT,
    importe DECIMAL(10, 2) NOT NULL,
    fecha_venta TIMESTAMP NOT NULL.
    concepto VARCHAR(50),
    CHECK (concepto IN ('MERCHANDISING', 'ENTRADA', 'INSTALACION'))
);

CREATE TABLE Entradas (
    id INT PRIMARY KEY AUTO_INCREMENT,
    tribuna VARCHAR(50) NOT NULL,
    seccion VARCHAR(50) NOT NULL,
    fila INT NOT NULL,
    asiento INT NOT NULL,
    UNIQUE (tribuna, seccion, fila, asiento)
);

CREATE TABLE Merchandising (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(50),
    precio DECIMAL(6, 2),
    tipo VARCHAR(50),
);

