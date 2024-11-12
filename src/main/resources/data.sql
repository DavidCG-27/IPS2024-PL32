INSERT INTO Usuarios (dni, nombre, apellido, telefono, direccion, fecha_nacimiento) VALUES 
('34567890C', 'Luis', 'Martínez', '600345678', 'Avenida Siempreviva 789', '1985-02-10'),
('45678901D', 'Marta', 'Sánchez', '600456789', 'Calle Libertad 101', '1992-07-23'),
('56789012E', 'Carlos', 'Pérez', '600567890', 'Camino del Rey 202', '1988-11-14'),
('67890123F', 'Lucía', 'González', '600678901', 'Plaza Mayor 303', '1979-05-30'),
('78901234G', 'Pablo', 'Romero', '600789012', 'Calle Olmos 404', '1995-09-12'),
('89012345H', 'Sara', 'Hernández', '600890123', 'Ronda Norte 505', '1983-04-18'),
('90123456I', 'Jorge', 'Torres', '600901234', 'Paseo del Parque 606', '1991-03-03'),
('01234567J', 'Laura', 'Vidal', '600012345', 'Calle Jardines 707', '1987-12-21'),
('12345000K', 'Elena', 'Morales', '600123400', 'Calle Estrella 808', '1993-08-08');

INSERT INTO Credenciales (id, usuario, contrasena, rol) VALUES 
(1, 'jgarcia', 'pass123', 'empleado'),
(2, 'alopez', 'pass456', 'accionista');
INSERT INTO Empleados (id, posicion, salario, es_deportivo) VALUES 
(1, 'Entrenador', 2500.00, 1),
(2, 'Entrenador', 2500.00, 1),
(3, 'Gerente', 2000.00, 0),
(4, 'Jugador', 2000.00, 1),
(5, 'Jugador', 2000.00, 1,
(6, 'Jugador', 2000.00, 1);

INSERT INTO Accionistas (id, estado) VALUES 
(2, 1);
INSERT INTO Horarios (h_inicio, h_fin, fecha) VALUES 
('08:00', '10:00', '2024-01-15'),
('10:00', '12:00', '2024-01-15');
INSERT INTO Instalaciones (nombre_instalacion) VALUES 
('Campo de Fútbol Principal'),
('Gimnasio');
INSERT INTO Equipos (nombre, es_profesional, es_primer_equipo, id_primer_entrenador, id_segundo_entrenador) VALUES 
('Chalaneru', 1, 1, 1, 2);
INSERT INTO Asignacion_Empleados (empleado_id, horario_id, tipo_reserva, tipo_horario) VALUES 
(1, 1, 'TRABAJO', 'DIARIO'),
(2, 2, 'ENTREVISTA', 'SEMANAL');
INSERT INTO Es_Jugador (id_jugador, id_equipo) VALUES 
(4, 1),
(5, 1),
(6, 1);
INSERT INTO Partidos (nombre_equipo_visitante, id_equipo_local, id_horario, es_importante) VALUES 
('Equipo Visitante', 1, 1, 1);
INSERT INTO Facturas (importe, fecha_venta, concepto) VALUES 
(150.00, '2024-02-15', 'MERCHANDISING'),
(200.00, '2024-03-10', 'ENTRADA');
INSERT INTO Entradas (tribuna, seccion, fila, asientos, asientoInicial, asientoFinal, precio, id_partido) VALUES 
('A', 'Norte', 10, 5, 1, 5, 30, 1);
INSERT INTO Merchandising (nombre, tipo, precio) VALUES 
('Camiseta Oficial', 'CAMISETAS', 25.00),
('Bufanda', 'BUFANDAS', 10.00);
INSERT INTO VentasMerchandising (factura_id, merch_id, cantidad) VALUES 
(1, 1, 2),
(1, 2, 1);


