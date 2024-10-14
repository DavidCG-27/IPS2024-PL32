
--Datos para carga inicial de la base de datos
-- Insertar empleados en la tabla Empleados
INSERT INTO Empleados (dni, nombre, apellido, telefono, fecha_nacimiento, posicion, salario, es_deportivo) VALUES
('12345678A', 'Juan', 'García', '555-1234', '15/07/1985', 'Gerente', 45000.00, 0),
('87654321B', 'María', 'López', '555-5678', '22/05/1990', 'Secretaria', 30000.00, 0),
('11223344C', 'Carlos', 'Martínez', '555-9876', '30/11/1982', 'Entrenador', 40000.00, 1),
('99887766D', 'Laura', 'Sánchez', '555-4321', '10/02/1995', 'Desarrollador', 35000.00, 0),
('55667788E', 'Pedro', 'Fernández', '555-2468', '05/04/1993', 'Jugador', 48000.00, 1),
('44332211F', 'Ana', 'Jiménez', '555-1357', '15/01/1989', 'Gestor de instalaciones', 32000.00, 0),
('22334455G', 'Luis', 'Alonso', '555-2468', '01/08/1980', 'Vendedor de entradas/abonos', 28000.00, 0),
('33445566H', 'Sofia', 'Pérez', '555-7890', '17/03/1992', 'Entrenador', 50000.00, 1),
('99887722I', 'Ricardo', 'Díaz', '555-9999', '28/09/1986', 'Cocinero', 27000.00, 0),
('10101010J', 'Pepe', 'Grillo', '555-8888', '01/04/1970', 'Director de comunicaciones', 60000.00, 0),
('20202020K', 'Nico', 'Williams', '555-5555', '29/02/2000', 'Jugador', 45000.00, 1),
('30303030L', 'Rita', 'Pérez', '555-6543', '15/04/1999', 'Jardinería', 25000.00, 0),
('40404040M', 'Zoe', 'Lucas', '555-3333', '07/12/1994', 'Empleados de tienda', 23000.00, 0),
('98765432B', 'Pedro', 'Pérez', '666123456', '20/02/1985', 'Gerente', 3500.00, 0),
('12345679C', 'Ana', 'Martínez', '666654321', '10/05/1992', 'Vendedor de entradas/abonos', 1500.00, 0),
('12345680D', 'Luis', 'Gómez', '666987654', '15/09/1990', 'Encargados de tienda', 1800.00, 0),
('12345681E', 'María', 'Fernández', '666321654', '25/11/1988', 'Gestor de instalaciones', 2800.00, 0),
('12345682F', 'Carlos', 'Sánchez', '666147258', '30/07/1980', 'Empleados de tienda', 1200.00, 0),
('12345683G', 'Javier', 'Ramírez', '666369258', '01/01/1995', 'Jardinería', 1100.00, 0),
('12345684H', 'Elena', 'López', '666258147', '12/12/1992', 'Cocina', 1300.00, 0),
('12345685I', 'José', 'Torres', '666456789', '08/08/1984', 'Director de comunicaciones', 4500.00, 0),
('23456789J', 'David', 'Jiménez', '666789456', '02/02/1993', 'Entrenador', 3000.00, 1),
('23456790K', 'Sara', 'Morales', '666321789', '05/06/1986', 'Jugador', 2500.00, 1),
('23456791L', 'Raúl', 'Castillo', '666654789', '14/10/1991', 'Entrenador', 3200.00, 1),
('23456792M', 'Laura', 'Vargas', '666789123', '19/04/1994', 'Jugador', 2700.00, 1),
('23456793N', 'Marta', 'Ponce', '666789654', '22/03/1987', 'Gerente', 3600.00, 0),
('23456794O', 'Fernando', 'Cruz', '666321987', '16/08/1990', 'Vendedor de entradas/abonos', 1600.00, 0),
('23456795P', 'Patricia', 'Moreno', '666654123', '28/12/1983', 'Encargados de tienda', 1900.00, 0),
('23456796Q', 'Alberto', 'Rojas', '666147852', '11/11/1989', 'Gestor de instalaciones', 2900.00, 0),
('23456797R', 'Inés', 'Gutiérrez', '666963852', '07/09/1995', 'Empleados de tienda', 1400.00, 0),
('23456798S', 'Victor', 'Salas', '666357159', '30/04/1988', 'Jardinería', 1150.00, 0),
('23456799T', 'Carmen', 'Peña', '666159753', '01/10/1991', 'Cocina', 1350.00, 0),
('34567890U', 'Sergio', 'Córdoba', '666753159', '04/07/1985', 'Director de comunicaciones', 4700.00, 0),
('34567891V', 'Diego', 'Soto', '666321456', '09/03/1992', 'Entrenador', 3100.00, 1),
('34567892W', 'Gabriela', 'Alonso', '666654789', '15/01/1990', 'Jugador', 2800.00, 1),
('34567893X', 'Cristian', 'González', '666987123', '20/02/1994', 'Entrenador', 3300.00, 1),
('34567894Y', 'Natalia', 'Fuentes', '666258963', '12/05/1993', 'Jugador', 2900.00, 1); 

-- Jugadores del Primer Equipo
INSERT INTO Empleados (dni, nombre, apellido, telefono, fecha_nacimiento, posicion, salario, es_deportivo) VALUES
('PRI001', 'Álvaro', 'Gutiérrez', '666259011', '12/07/1993', 'Jugador', 3500.00, 1),
('PRI002', 'Sara', 'Molina', '666259012', '25/11/1991', 'Jugador', 3600.00, 1),
('PRI003', 'David', 'Cordero', '666259013', '05/03/1992', 'Jugador', 3700.00, 1),
('PRI004', 'Clara', 'Morales', '666259014', '22/04/1994', 'Jugador', 3400.00, 1),
('PRI005', 'Javier', 'Reyes', '666259015', '18/01/1991', 'Jugador', 3800.00, 1),
('PRI006', 'Lucía', 'Fernández', '666259016', '30/08/1992', 'Jugador', 3300.00, 1),
('PRI007', 'Sergio', 'Vargas', '666259017', '10/12/1990', 'Jugador', 3900.00, 1);

-- Jugadores de categoría Juvenil
INSERT INTO Empleados (dni, nombre, apellido, telefono, fecha_nacimiento, posicion, salario, es_deportivo) VALUES
('JUV001', 'Lucas', 'Martínez', '666258963', '15/06/2005', 'Jugador', 1500.00, 1),
('JUV002', 'Mía', 'González', '666258964', '22/05/2005', 'Jugador', 1500.00, 1),
('JUV003', 'Sofía', 'Pérez', '666258965', '10/04/2005', 'Jugador', 1500.00, 1),
('JUV004', 'Liam', 'Fernández', '666258966', '05/03/2005', 'Jugador', 1500.00, 1),
('JUV005', 'Noah', 'Rodríguez', '666258967', '25/02/2005', 'Jugador', 1500.00, 1),
('JUV006', 'Emma', 'Hernández', '666258968', '30/01/2005', 'Jugador', 1500.00, 1),
('JUV007', 'Olivia', 'García', '666258969', '18/07/2005', 'Jugador', 1500.00, 1);

-- Jugadores de categoría Cadete
INSERT INTO Empleados (dni, nombre, apellido, telefono, fecha_nacimiento, posicion, salario, es_deportivo) VALUES
('CAD001', 'Ethan', 'López', '666258970', '15/06/2007', 'Jugador', 1200.00, 1),
('CAD002', 'Isabella', 'Martín', '666258971', '22/05/2007', 'Jugador', 1200.00, 1),
('CAD003', 'Ava', 'Cruz', '666258972', '10/04/2007', 'Jugador', 1200.00, 1),
('CAD004', 'Mason', 'Torres', '666258973', '05/03/2007', 'Jugador', 1200.00, 1),
('CAD005', 'Lily', 'Ramírez', '666258974', '25/02/2007', 'Jugador', 1200.00, 1),
('CAD006', 'James', 'Vásquez', '666258975', '30/01/2007', 'Jugador', 1200.00, 1),
('CAD007', 'Zoe', 'Soto', '666258976', '18/07/2007', 'Jugador', 1200.00, 1);

-- Jugadores de categoría Infantil
INSERT INTO Empleados (dni, nombre, apellido, telefono, fecha_nacimiento, posicion, salario, es_deportivo) VALUES
('INF001', 'Alexander', 'Díaz', '666258977', '15/06/2009', 'Jugador', 1000.00, 1),
('INF002', 'Charlotte', 'Bermúdez', '666258978', '22/05/2009', 'Jugador', 1000.00, 1),
('INF003', 'Aiden', 'Reyes', '666258979', '10/04/2009', 'Jugador', 1000.00, 1),
('INF004', 'Harper', 'Ortega', '666258980', '05/03/2009', 'Jugador', 1000.00, 1),
('INF005', 'Santiago', 'Castillo', '666258981', '25/02/2009', 'Jugador', 1000.00, 1),
('INF006', 'Ella', 'Maldonado', '666258982', '30/01/2009', 'Jugador', 1000.00, 1),
('INF007', 'Benjamin', 'Salazar', '666258983', '18/07/2009', 'Jugador', 1000.00, 1);

-- Jugadores de categoría Alevín
INSERT INTO Empleados (dni, nombre, apellido, telefono, fecha_nacimiento, posicion, salario, es_deportivo) VALUES
('ALE001', 'David', 'Cano', '666258984', '15/06/2011', 'Jugador', 800.00, 1),
('ALE002', 'Grace', 'Paniagua', '666258985', '22/05/2011', 'Jugador', 800.00, 1),
('ALE003', 'Daniel', 'Mena', '666258986', '10/04/2011', 'Jugador', 800.00, 1),
('ALE004', 'Chloe', 'Rivas', '666258987', '05/03/2011', 'Jugador', 800.00, 1),
('ALE005', 'Gabriel', 'Zambrano', '666258988', '25/02/2011', 'Jugador', 800.00, 1),
('ALE006', 'Madison', 'Guzmán', '666258989', '30/01/2011', 'Jugador', 800.00, 1),
('ALE007', 'Lucas', 'Flores', '666258990', '18/07/2011', 'Jugador', 800.00, 1);

-- Jugadores de categoría Benjamín
INSERT INTO Empleados (dni, nombre, apellido, telefono, fecha_nacimiento, posicion, salario, es_deportivo) VALUES
('BEN001', 'Jackson', 'Lara', '666258991', '15/06/2013', 'Jugador', 600.00, 1),
('BEN002', 'Scarlett', 'Cervantes', '666258992', '22/05/2013', 'Jugador', 600.00, 1),
('BEN003', 'Henry', 'Vera', '666258993', '10/04/2013', 'Jugador', 600.00, 1),
('BEN004', 'Avery', 'Ceballos', '666258994', '05/03/2013', 'Jugador', 600.00, 1),
('BEN005', 'Samuel', 'Ayala', '666258995', '25/02/2013', 'Jugador', 600.00, 1),
('BEN006', 'Mila', 'Sierra', '666258996', '30/01/2013', 'Jugador', 600.00, 1),
('BEN007', 'Carter', 'Rondón', '666258997', '18/07/2013', 'Jugador', 600.00, 1);

-- Jugadores de categoría Pre-Benjamín
INSERT INTO Empleados (dni, nombre, apellido, telefono, fecha_nacimiento, posicion, salario, es_deportivo) VALUES
('PRE001', 'Owen', 'Salas', '6606258998', '15/06/2016', 'Jugador', 500.00, 1),
('PRE002', 'Luna', 'Núñez', '6662580999', '22/05/2017', 'Jugador', 500.00, 1),
('PRE003', 'Isaiah', 'Montero', '6660258984','10/04/2017', 'Jugador', 500.00, 1),
('PRE004', 'Ella', 'Pérez', '6606258984','05/03/2017', 'Jugador', 500.00, 1),
('PRE005', 'Henry', 'Ibarra', '6606258984','25/02/2017', 'Jugador', 500.00, 1),
('PRE006', 'Layla', 'Gallegos','6662058984', '30/01/2017', 'Jugador', 500.00, 1),
('PRE007', 'Mason', 'Pérez', '6662508984','18/07/2017', 'Jugador', 500.00, 1);



INSERT INTO Empleados (dni, nombre, apellido, telefono, fecha_nacimiento, posicion, salario, es_deportivo) VALUES 
('ENT001', 'Fernando', 'Sánchez', '123456821', '15/01/1980', 'Entrenador', 3000, 1),
('ENT002', 'María', 'López', '123456822', '20/02/1985', 'Entrenador', 3200, 1),
('ENT003', 'Carlos', 'Martínez', '123456823', '25/03/1978', 'Entrenador', 3500, 1),
('ENT004', 'Ana', 'González', '123456824', '30/04/1990', 'Entrenador', 3100, 1),
('ENT005', 'Javier', 'Pérez', '123456825', '05/05/1982', 'Entrenador', 3000, 1),
('ENT006', 'Laura', 'Hernández', '123456826', '10/06/1988', 'Entrenador', 3400, 1),
('ENT007', 'José', 'Torres', '123456827', '15/07/1983', 'Entrenador', 3300, 1),
('ENT008', 'Patricia', 'Ramírez', '123456828', '20/08/1986', 'Entrenador', 3600, 1),
('ENT009', 'Diego', 'Vásquez', '123456829', '25/09/1975', 'Entrenador', 3700, 1),
('ENT010', 'Claudia', 'Salazar', '123456830', '30/10/1992', 'Entrenador', 3000, 1);

INSERT INTO Merchandising (nombre, tipo, precio) VALUES
('Camiseta Roja', 'camisetas', 18.50),
('Pantalón Vaquero', 'pantalones', 49.99),
('Medias de Lana', 'medias', 7.25),
('Mochila Deportiva', 'mochilas', 29.99),
('Bufanda de Seda', 'bufandas', 22.80);

INSERT INTO Horarios (h_inicio, h_fin, fecha) VALUES 
('09:00', '17:00', '15/10/2024'), 
('10:00', '16:00', '16/10/2024'), 
('11:00', '19:00', '17/10/2024'), 
('08:00', '16:00', '18/10/2024'), 
('14:00', '20:00', '19/10/2024'), 
('10:00', '14:00', '20/10/2024'), 
('09:00', '15:00', '21/10/2024'), 
('12:00', '18:00', '22/10/2024'), 
('08:00', '12:00', '23/10/2024'), 
('10:00', '18:00', '24/10/2024'), 
('08:00', '14:00', '25/10/2024'), 
('10:00', '16:00', '26/10/2024'), 
('11:00', '15:00', '27/10/2024'), 
('09:00', '17:00', '28/10/2024'), 
('14:00', '20:00', '29/10/2024'), 
('08:00', '16:00', '30/10/2024'); 

INSERT INTO Asignacion_Empleados (empleado_id, horario_id, tipo_reserva, tipo_horario) VALUES 
(1, 1, 'TRABAJO', 'SEMANAL'),
(2, 2, 'TRABAJO', 'DIARIO'),
(3, 3, 'TRABAJO', 'DIARIO'),
(4, 4, 'TRABAJO', 'SEMANAL'),
(5, 5, 'TRABAJO', 'DIARIO'),
(6, 6, 'TRABAJO', 'DIARIO'),
(7, 7, 'TRABAJO', 'SEMANAL'),
(8, 8, 'TRABAJO', 'DIARIO'),
(9, 9, 'TRABAJO', 'DIARIO'),
(10, 10, 'TRABAJO', 'SEMANAL'),
(11, 11, 'TRABAJO', 'DIARIO'),
(12, 12, 'TRABAJO', 'DIARIO'),
(13, 13, 'TRABAJO', 'SEMANAL'),
(2, 14, 'TRABAJO', 'DIARIO'),
(14, 15, 'TRABAJO', 'SEMANAL'),
(22, 1, 'TRABAJO', 'DIARIO'),
(23, 2, 'TRABAJO', 'DIARIO'),
(24, 3, 'TRABAJO', 'SEMANAL'),
(25, 4, 'TRABAJO', 'DIARIO'),
(26, 5, 'TRABAJO', 'DIARIO'),
(27, 6, 'TRABAJO', 'SEMANAL'),
(28, 7, 'TRABAJO', 'DIARIO'),
(29, 8, 'TRABAJO', 'DIARIO'),
(30, 9, 'TRABAJO', 'SEMANAL'),
(31, 10, 'TRABAJO', 'DIARIO'),
(32, 11, 'TRABAJO', 'DIARIO'),
(33, 12, 'TRABAJO', 'SEMANAL'),
(34, 13, 'TRABAJO', 'DIARIO'),
(35, 14, 'TRABAJO', 'DIARIO'),
(36, 15, 'TRABAJO', 'SEMANAL'),
(37, 1, 'TRABAJO', 'DIARIO');


INSERT INTO Horarios (h_inicio, h_fin, fecha) VALUES
('08:00', '09:00', '10/10/2024'),
('09:00', '10:00', '10/10/2024'),
('10:00', '11:00', '10/10/2024'),
('11:00', '12:00', '10/10/2024'),

('08:00', '09:00', '11/10/2024'),
('09:00', '10:00', '11/10/2024'),
('10:00', '11:00', '11/10/2024'),
('11:00', '12:00', '11/10/2024'),

('08:00', '09:00', '12/10/2024'),
('09:00', '10:00', '12/10/2024'),
('10:00', '11:00', '12/10/2024'),
('11:00', '12:00', '12/10/2024'),

('08:00', '09:00', '13/10/2024'),
('09:00', '10:00', '13/10/2024'),
('10:00', '11:00', '13/10/2024'),
('11:00', '12:00', '13/10/2024'),

('08:00', '09:00', '14/10/2024'),
('09:00', '10:00', '14/10/2024'),
('10:00', '11:00', '14/10/2024'),
('11:00', '12:00', '14/10/2024');


INSERT INTO Asignacion_Instalacion (instalacion_id, horario_id, equipo_id) VALUES
(1, 20, 'EQU001'),
(1, 21, 'EQU001'),
(1, 22, 'EQU001'),
(1, 23, 'EQU002'),
(1, 24, 'EQU002'),
(1, 25, 'EQU003'),
(1, 26, 'EQU003'),
(1, 27, 'EQU004'),
(2, 28, 'EQU002'),
(2, 29, 'EQU003'),
(2, 30, 'EQU005'),
(2, 31, 'EQU004'),
(3, 32, 'EQU001'),
(3, 33, 'EQU002'),
(3, 34, 'EQU005'),
(3, 35, 'EQU003'),
(4, 36, 'EQU001'),
(4, 37, 'EQU004'),
(4, 38, 'EQU005'),
(4, 39, 'EQU002');


INSERT INTO Equipos (id_equipo, nombre, es_profesional, es_primer_equipo, categoria, id_primer_entrenador, id_segundo_entrenador) VALUES
('EQU001', 'Real Sporting Gijon', 1, 1, NULL, '11223344C', '33445566H'),
('EQU002', 'Sporting Atletico', 1, 0, NULL, '23456789J', '22334455G'),
('EQU003', 'Sporting C', 0, NULL, 'Juvenil', 'ENT001', 'ENT002'),
('EQU004', 'Sporting Cadete', 0, NULL, 'Cadete', 'ENT003', 'ENT004'),
('EQU005', 'Sporting Infantil', 0, NULL, 'Infantil', 'ENT005', 'ENT006');


INSERT INTO Instalaciones ( nombre_instalacion) VALUES
( 'Campo principal'),
( 'Campo filial'),
( 'Campo de entrenamiento 1'),
( 'Campo de entrenamiento 2');

INSERT INTO Facturas (id, importe, fecha_venta, concepto)
VALUES
    (1, 50.00, '01/10/2024', 'ENTRADA'),
    (2, 120.00, '02/10/2024', 'INSTALACION'),
    (3, 35.00, '03/10/2024', 'ENTRADA'),
    (4, 200.00, '04/10/2024', 'INSTALACION'),
    (5, 60.00, '05/10/2024', 'ENTRADA'),
    (6, 150.00, '06/10/2024', 'INSTALACION'),
    (7, 45.00, '07/10/2024', 'ENTRADA');

INSERT INTO Horarios (h_inicio, h_fin, fecha) VALUES 
('09:00', '17:00', '15/10/2024'), 
('10:00', '16:00', '16/10/2024'), 
('11:00', '19:00', '17/10/2024'), 
('08:00', '16:00', '18/10/2024'), 
('14:00', '20:00', '19/10/2024'), 
('10:00', '14:00', '20/10/2024'), 
('09:00', '15:00', '21/10/2024'), 
('12:00', '18:00', '22/10/2024'), 
('08:00', '12:00', '23/10/2024'), 
('10:00', '18:00', '24/10/2024'), 
('08:00', '14:00', '25/10/2024'), 
('10:00', '16:00', '26/10/2024'), 
('11:00', '15:00', '27/10/2024'), 
('09:00', '17:00', '28/10/2024'), 
('14:00', '20:00', '29/10/2024'), 
('08:00', '16:00', '30/10/2024'); 

INSERT INTO Asignacion_Empleados (empleado_id, horario_id, tipo_reserva, tipo_horario) VALUES 
(1, 1, 'TRABAJO', 'SEMANAL'),
(2, 2, 'TRABAJO', 'DIARIO'),
(3, 3, 'TRABAJO', 'DIARIO'),
(4, 4, 'TRABAJO', 'SEMANAL'),
(5, 5, 'TRABAJO', 'DIARIO'),
(6, 6, 'TRABAJO', 'DIARIO'),
(7, 7, 'TRABAJO', 'SEMANAL'),
(8, 8, 'TRABAJO', 'DIARIO'),
(9, 9, 'TRABAJO', 'DIARIO'),
(10, 10, 'TRABAJO', 'SEMANAL'),
(11, 11, 'TRABAJO', 'DIARIO'),
(12, 12, 'TRABAJO', 'DIARIO'),
(13, 13, 'TRABAJO', 'SEMANAL'),
(2, 14, 'TRABAJO', 'DIARIO'),
(14, 15, 'TRABAJO', 'SEMANAL'),
(22, 1, 'TRABAJO', 'DIARIO'),
(23, 2, 'TRABAJO', 'DIARIO'),
(24, 3, 'TRABAJO', 'SEMANAL'),
(25, 4, 'TRABAJO', 'DIARIO'),
(26, 5, 'TRABAJO', 'DIARIO'),
(27, 6, 'TRABAJO', 'SEMANAL'),
(28, 7, 'TRABAJO', 'DIARIO'),
(29, 8, 'TRABAJO', 'DIARIO'),
(30, 9, 'TRABAJO', 'SEMANAL'),
(31, 10, 'TRABAJO', 'DIARIO'),
(32, 11, 'TRABAJO', 'DIARIO'),
(33, 12, 'TRABAJO', 'SEMANAL'),
(34, 13, 'TRABAJO', 'DIARIO'),
(35, 14, 'TRABAJO', 'DIARIO'),
(36, 15, 'TRABAJO', 'SEMANAL'),
(37, 1, 'TRABAJO', 'DIARIO');


INSERT INTO Horarios (h_inicio, h_fin, fecha) VALUES
('08:00', '09:00', '10/10/2024'),
('09:00', '10:00', '10/10/2024'),
('10:00', '11:00', '10/10/2024'),
('11:00', '12:00', '10/10/2024'),

('08:00', '09:00', '11/10/2024'),
('09:00', '10:00', '11/10/2024'),
('10:00', '11:00', '11/10/2024'),
('11:00', '12:00', '11/10/2024'),

('08:00', '09:00', '12/10/2024'),
('09:00', '10:00', '12/10/2024'),
('10:00', '11:00', '12/10/2024'),
('11:00', '12:00', '12/10/2024'),

('08:00', '09:00', '13/10/2024'),
('09:00', '10:00', '13/10/2024'),
('10:00', '11:00', '13/10/2024'),
('11:00', '12:00', '13/10/2024'),

('08:00', '09:00', '14/10/2024'),
('09:00', '10:00', '14/10/2024'),
('10:00', '11:00', '14/10/2024'),
('11:00', '12:00', '14/10/2024');


INSERT INTO Asignacion_Instalacion (instalacion_id, horario_id, equipo_id) VALUES
(1, 20, 'EQU001'),
(1, 21, 'EQU001'),
(1, 22, 'EQU001'),
(1, 23, 'EQU002'),
(1, 24, 'EQU002'),
(1, 25, 'EQU003'),
(1, 26, 'EQU003'),
(1, 27, 'EQU004'),
(2, 28, 'EQU002'),
(2, 29, 'EQU003'),
(2, 30, 'EQU005'),
(2, 31, 'EQU004'),
(3, 32, 'EQU001'),
(3, 33, 'EQU002'),
(3, 34, 'EQU005'),
(3, 35, 'EQU003'),
(4, 36, 'EQU001'),
(4, 37, 'EQU004'),
(4, 38, 'EQU005'),
(4, 39, 'EQU002');


INSERT INTO Equipos (id_equipo, nombre, es_profesional, es_primer_equipo, categoria, id_primer_entrenador, id_segundo_entrenador) VALUES
('EQU001', 'Real Sporting Gijon', 1, 1, NULL, '11223344C', '33445566H'),
('EQU002', 'Sporting Atletico', 1, 0, NULL, '23456789J', '22334455G'),
('EQU003', 'Sporting C', 0, NULL, 'Juvenil', 'ENT001', 'ENT002'),
('EQU004', 'Sporting Cadete', 0, NULL, 'Cadete', 'ENT003', 'ENT004'),
('EQU005', 'Sporting Infantil', 0, NULL, 'Infantil', 'ENT005', 'ENT006');


INSERT INTO Instalaciones ( nombre_instalacion) VALUES
( 'Campo principal'),
( 'Campo filial'),
( 'Campo de entrenamiento 1'),
( 'Campo de entrenamiento 2');

INSERT INTO Facturas (id, importe, fecha_venta, concepto)
VALUES
    (1, 50.00, '01/10/2024', 'ENTRADA'),
    (2, 120.00, '02/10/2024', 'INSTALACION'),
    (3, 35.00, '03/10/2024', 'ENTRADA'),
    (4, 200.00, '04/10/2024', 'INSTALACION'),
    (5, 60.00, '05/10/2024', 'ENTRADA'),
    (6, 150.00, '06/10/2024', 'INSTALACION'),
    (7, 45.00, '07/10/2024', 'ENTRADA');

