
--Datos para carga inicial de la base de datos
-- Insertar empleados en la tabla Empleados
INSERT INTO Empleados (dni, nombre, apellido, telefono, fecha_nacimiento, posicion, salario, es_deportivo) VALUES
('12345678A', 'Tensi', 'García', '555-1234', '15/07/1985', 'Jugador', 45000.00, 0),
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
('Camiseta Verde', 'CAMISETAS', 19.99),
('Camiseta Negra', 'CAMISETAS', 17.50),
('Camiseta Azul', 'CAMISETAS', 18.75),
('Camiseta Amarilla', 'CAMISETAS', 20.00),
('Camiseta Gris', 'CAMISETAS', 16.80),
('Pantalon Deportivo', 'PANTALONES', 40.00),
('Pantalon Cargo', 'PANTALONES', 45.99),
('Pantalon de Vestir', 'PANTALONES', 55.50),
('Pantalon Corto', 'PANTALONES', 25.75),
('Pantalon Chino', 'PANTALONES', 48.99),
('Medias de Algodon', 'MEDIAS', 6.50),
('Medias Negras', 'MEDIAS', 8.00),
('Medias Deportivas', 'MEDIAS', 10.20),
('Medias de Rayas', 'MEDIAS', 7.75),
('Medias Termicas', 'MEDIAS', 9.50),
('Mochila Escolar', 'MOCHILAS', 35.00),
('Mochila de Cuero', 'MOCHILAS', 70.00),
('Mochila Urbana', 'MOCHILAS', 45.99),
('Mochila de Viaje', 'MOCHILAS', 55.75),
('Mochila Plegable', 'MOCHILAS', 30.50),
('Bufanda de Algodón', 'BUFANDAS', 18.00),
('Bufanda a Cuadros', 'BUFANDAS', 25.99),
('Bufanda de Lana', 'BUFANDAS', 27.50),
('Bufanda Negra', 'BUFANDAS', 20.75),
('Bufanda Estampada', 'BUFANDAS', 22.00),
('Camiseta Manga Larga', 'CAMISETAS', 21.50),
('Camiseta sin Mangas', 'CAMISETAS', 15.75),
('Pantalon Slim Fit', 'PANTALONES', 52.50),
('Pantalon de Mezclilla', 'PANTALONES', 47.99),
('Bufanda de Terciopelo', 'BUFANDAS', 30.00);

INSERT INTO Horarios (h_inicio, h_fin, fecha) VALUES
('09:00', '10:00', '2024-10-10'), 
('10:00', '11:00', '2024-10-11'),
('08:00', '10:00', '2024-10-12'), 
('11:00', '11:30', '2024-10-13'), 
('09:00', '10:00', 'Lunes'),     
('14:00', '14:15', 'Martes'),     
('08:00', '09:00', 'Miercoles'),  
('11:00', '12:00', 'Jueves'),     
('09:00', '11:00', 'Viernes'),    
('10:00', '12:00', 'Sabado'),    
('12:00', '13:00', 'Domingo'),
('09:00', '12:00', 'Lunes'), 
('10:00', '10:30', 'Martes'),  
('08:00', '09:00', 'Miercoles'),  
('11:00', '13:00', 'Jueves'),    
('09:00', '11:00', 'Viernes'),  
('10:00', '12:00', 'Sabado'),   
('12:00', '14:00', 'Domingo'),  
('07:00', '08:00', 'Lunes'),     
('13:00', '14:00', 'Martes'),    
('09:30', '10:30', 'Miercoles'), 
('14:00', '14:15', 'Jueves'),    
('10:00', '11:30', 'Viernes'),  
('08:30', '17:00', 'Sabado'),     
('11:00', '15:00', 'Domingo');  


INSERT INTO Asignacion_Empleados (empleado_id, horario_id, tipo_reserva, tipo_horario) VALUES
(1, 2, 'TRABAJO', 'DIARIO'),
(1, 5, 'TRABAJO', 'SEMANAL'),
(1, 6, 'TRABAJO', 'SEMANAL'),
(1, 7, 'TRABAJO', 'SEMANAL'),
(1, 8, 'TRABAJO', 'SEMANAL'),
(1, 9, 'TRABAJO', 'SEMANAL'),
(2, 3, 'TRABAJO', 'DIARIO'),
(2, 9, 'TRABAJO', 'SEMANAL'),
(3, 5, 'TRABAJO', 'SEMANAL'),
(3, 6, 'TRABAJO', 'SEMANAL'),
(4, 7, 'TRABAJO', 'SEMANAL'),
(4, 8, 'TRABAJO', 'SEMANAL'),
(5, 4, 'TRABAJO', 'DIARIO'),
(5, 10, 'TRABAJO', 'SEMANAL'),
(6, 2, 'TRABAJO', 'DIARIO'),
(6, 5, 'TRABAJO', 'SEMANAL'),
(7, 4, 'TRABAJO', 'DIARIO'),
(7, 5, 'TRABAJO', 'SEMANAL'),
(8, 4, 'TRABAJO', 'DIARIO'),
(8, 7, 'TRABAJO', 'SEMANAL'),
(9, 1, 'TRABAJO', 'DIARIO'),
(10, 7, 'TRABAJO', 'SEMANAL'),
(11, 3, 'TRABAJO', 'DIARIO'),
(11, 8, 'TRABAJO', 'SEMANAL'),
(12, 2, 'TRABAJO', 'DIARIO'),
(12, 6, 'TRABAJO', 'SEMANAL'),
(13, 3, 'TRABAJO', 'DIARIO'),
(14, 3, 'TRABAJO', 'DIARIO'),
(15, 9, 'TRABAJO', 'SEMANAL'),
(16, 2, 'TRABAJO', 'DIARIO'),
(17, 1, 'TRABAJO', 'DIARIO'),
(18, 8, 'TRABAJO', 'SEMANAL'),
(19, 3, 'TRABAJO', 'DIARIO'),
(20, 8, 'TRABAJO', 'SEMANAL'),
(21, 2, 'TRABAJO', 'DIARIO'),
(22, 2, 'TRABAJO', 'DIARIO'),
(23, 3, 'TRABAJO', 'DIARIO'),
(24, 4, 'TRABAJO', 'DIARIO'),
(25, 1, 'TRABAJO', 'DIARIO'),
(26, 10, 'TRABAJO', 'SEMANAL'),
(27, 1, 'TRABAJO', 'DIARIO'),
(28, 8, 'TRABAJO', 'SEMANAL'),
(29, 3, 'TRABAJO', 'DIARIO'),
(30, 4, 'TRABAJO', 'DIARIO'),
(31, 2, 'TRABAJO', 'DIARIO'),
(32, 1, 'TRABAJO', 'DIARIO');

INSERT INTO Asignacion_Empleados (empleado_id, horario_id, tipo_reserva) VALUES
(1, 1, 'ENTREVISTA');

INSERT INTO Entrevistas (empleado_id, horario_id) VALUES
(1, 1);

INSERT INTO Es_jugador (id_jugador, id_equipo) VALUES
(1, 1);



INSERT INTO Asignacion_Instalacion (instalacion_id, horario_id, equipo_id) VALUES
(1, 1, 3),
(1, 4, 4),
(2, 2, 5),
(2, 5, 1),
(3, 6, 2),
(3, 7, 10),
(4, 8, 15),
(4, 9, 5),
(5, 10, 3),
(1, 11, 6),
(1, 12, 7),
(2, 13, 8),
(2, 14, 9),
(3, 15, 10),
(4, 16, 11),
(4, 17, 12),
(5, 18, 13),
(5, 19, 14),
(1, 2, 1),
(5, 6, 4);



INSERT INTO Equipos (nombre, es_profesional, es_primer_equipo, categoria, id_primer_entrenador, id_segundo_entrenador) VALUES
('Real Sporting Gijon', 1, 1, NULL, '11223344C', '33445566H'),
('Sporting Atletico', 1, 0, NULL, '23456789J', '22334455G'),
('Sporting C', 0, NULL, 'Juvenil', 'ENT001', 'ENT002'),
('Sporting Cadete', 0, NULL, 'Cadete', 'ENT003', 'ENT004'),
('Sporting Infantil', 0, NULL, 'Infantil', 'ENT005', 'ENT006'),
('Sporting Juvenil A', 0, NULL, 'Juvenil', 'ENT007', 'ENT008'),
('Sporting Juvenil B', 0, NULL, 'Juvenil', 'ENT009', 'ENT010'),
('Sporting Cadete B', 0, NULL, 'Cadete', 'ENT011', 'ENT012'),
('Sporting Infantil B', 0, NULL, 'Infantil', 'ENT013', 'ENT014'),
('Real Oviedo', 1, 1, NULL, '44556677M', '55667788N'),
('Oviedo Atletico', 1, 0, NULL, '66778899O', '77889900P'),
('Oviedo Juvenil', 0, NULL, 'Juvenil', 'ENT015', 'ENT016'),
('Oviedo Cadete', 0, NULL, 'Cadete', 'ENT017', 'ENT018'),
('Oviedo Infantil', 0, NULL, 'Infantil', 'ENT019', 'ENT020'),
('Deportivo La Coruña', 1, 1, NULL, '55667788Q', '66778899R'),
('Deportivo Juvenil', 0, NULL, 'Juvenil', 'ENT021', 'ENT022'),
('Deportivo Cadete', 0, NULL, 'Cadete', 'ENT023', 'ENT024'),
('Deportivo Infantil', 0, NULL, 'Infantil', 'ENT025', 'ENT026');


INSERT INTO Instalaciones (nombre_instalacion) VALUES
( 'Campo principal'),
( 'Campo filial'),
( 'Campo de entrenamiento 1'),
( 'Campo de entrenamiento 2'),
( 'Campo del barrio literalmente');

INSERT INTO Facturas (id, importe, fecha_venta, concepto)
VALUES
    (1, 50.00, '2024-10-01', 'ENTRADA'),
	(2, 120.00, '2024-10-02', 'INSTALACION'),
	(3, 35.00, '2024-10-03', 'ENTRADA'),
	(4, 200.00, '2024-10-04', 'INSTALACION'),
	(5, 60.00, '2024-10-05', 'ENTRADA'),
	(6, 150.00, '2024-10-06', 'INSTALACION'),
	(7, 45.00, '2024-10-07', 'ENTRADA');


INSERT INTO usuarios (dni, nombre, apellido)
VALUES 
	('12345678A', 'Admin', 'Del Sistema'),
	('1234578B', 'Yeray', 'Rodriguez'),
	('1234578E', 'Cristina', 'Granda'),
	('1234578D', 'Marta', 'Fernandez');

INSERT INTO abonos (id_usuario, tribuna, seccion,fila,asientoNumero,precio)
VALUES 
	(1, 'A', 'A',0,0,130.0),
	(2, 'A', 'B',3,0,130.0);
	
INSERT INTO accionistas (usuario_id) 
VALUES (1), (2), (3), (4);



INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);
INSERT INTO acciones (accionista_id) VALUES (1);


INSERT INTO acciones (accionista_id) VALUES 
	(2), (2);

INSERT INTO acciones (accionista_id) VALUES 
	(3), (3), (3);

INSERT INTO acciones (accionista_id) VALUES 
	(4), (4), (4);

-- Noticias

INSERT INTO Noticias (titulo, contenido, imagen) VALUES
('Nuevas medidas en educación', 'El gobierno ha propuesto una serie de reformas educativas que prometen mejorar el sistema de enseñanza a nivel nacional.', 'src/main/resources/img/imagen1.jpg'),
('Exposición de arte moderno', 'La galería de arte local albergará una exposición de arte moderno hasta el próximo mes.', 'src/main/resources/img/imagen2.jpg'),
('Avances en tecnología médica', 'Una nueva técnica permite mejorar la precisión de los diagnósticos a través de la inteligencia artificial.', 'src/main/resources/img/imagen3.jpg'),
('Clima extremo en el norte', 'Las condiciones meteorológicas en el norte del país han empeorado, provocando fuertes lluvias y vientos.', NULL),
('Festival de música anual', 'El festival de música anual ha comenzado y cuenta con artistas de todo el mundo en una celebración de la diversidad cultural.', 'src/main/resources/img/imagen3.jpg'),
('Nueva serie en plataforma de streaming', 'La plataforma ha lanzado una nueva serie que se ha vuelto popular en pocos días.', NULL),
('Conferencia sobre cambio climático', 'Expertos en cambio climático se reúnen para debatir sobre los efectos y soluciones a la crisis ambiental.', NULL),
('Torneo de ajedrez mundial', 'El campeonato mundial de ajedrez está en su fase final y los mejores jugadores se disputan el título.', 'src/main/resources/img/imagen1.jpg'),
('Novedades en el mundo del automovilismo', 'Las últimas novedades en automóviles eléctricos están revolucionando el mercado.', 'src/main/resources/img/imagen2.jpg'),
('Investigación sobre energías renovables', 'Se ha publicado un estudio detallado sobre la eficiencia de las energías renovables en el sector industrial.', NULL),
('Competición internacional de videojuegos', 'Gamers de todo el mundo se han reunido para la competición más esperada del año.', 'src/main/resources/img/imagen3.jpg'),
('Subida en el precio del petróleo', 'El precio del petróleo ha experimentado un aumento significativo debido a factores internacionales.', NULL),
('Campaña de reforestación', 'Una organización ha lanzado una campaña para plantar árboles en zonas afectadas por la deforestación.', 'src/main/resources/img/imagen3.jpg'),
('Descubrimientos en arqueología', 'Un equipo de arqueólogos ha hecho hallazgos que podrían cambiar la historia conocida de la región.', NULL),
('Incremento en el turismo local', 'Las cifras de turismo local han aumentado en el último año, fortaleciendo la economía de la región.', NULL),
('Nuevo programa de reciclaje', 'El municipio ha implementado un nuevo programa para incentivar el reciclaje en las comunidades.', NULL),
('Jornada de donación de sangre', 'Hospitales y centros de salud organizan una jornada para incentivar la donación de sangre y salvar vidas.', NULL),
('Desarrollo de una vacuna innovadora', 'Científicos anuncian avances en una nueva vacuna que podría mejorar la inmunización contra diversas enfermedades.', 'src/main/resources/img/imagen2.jpg'),
('Aumento de empleos en tecnología', 'La industria tecnológica experimenta un crecimiento que ha generado más empleos y nuevas oportunidades laborales.', NULL),
('Festival de cine internacional', 'El festival reúne a cineastas de todo el mundo y presenta estrenos exclusivos.', NULL);

-- Empleado jardinero con horario diario

INSERT INTO Empleados (id, dni, nombre, apellido, telefono, fecha_nacimiento, posicion, salario, es_deportivo) VALUES
(100000, '1', 'Paco', 'El Jardinero', '666', '04/12/1892', 'Jardinería', 168477, 0);

INSERT INTO Horarios (id, h_inicio, h_fin, fecha) VALUES
(222, '09:00', '10:00', '2024-11-30');

INSERT INTO Asignacion_Empleados (empleado_id, horario_id, tipo_reserva, tipo_horario) VALUES
(100000, 222, 'TRABAJO', 'DIARIO');

-- Empleado jardinero con horario semanal

INSERT INTO Empleados (id, dni, nombre, apellido, telefono, fecha_nacimiento, posicion, salario, es_deportivo) VALUES
(100001, '2', 'Carmen', 'La Jardinera', '667', '11/06/1900', 'Jardinería', 12529440, 0);

INSERT INTO Horarios (id, h_inicio, h_fin, fecha) VALUES
(111, '09:00', '10:00', 'Martes');

INSERT INTO Asignacion_Empleados (empleado_id, horario_id, tipo_reserva, tipo_horario) VALUES
(100001, 111, 'TRABAJO', 'SEMANAL');

-- Instalacion con horario de entrenamiento (prueba para Asignacion_jardineros)

INSERT INTO Instalaciones (id, nombre_instalacion) VALUES
(999, "Campo Central");

INSERT INTO Equipos (id_equipo, nombre, es_profesional, es_primer_equipo, categoria, id_primer_entrenador, id_segundo_entrenador) VALUES
(998, 'Ribadesella FC', 1, 1, NULL, '123456828', '123456829');

INSERT INTO Asignacion_entrenamiento(horario_id, equipo_id, instalacion_id) VALUES
(222, 998, 999);

INSERT INTO Credenciales (usuario, contrasena, rol) 
VALUES ('admin', '1', 'administrador');

INSERT INTO Credenciales (usuario, contrasena, rol) 
VALUES ('gerente', '1', 'gerente');

INSERT INTO Credenciales (usuario, contrasena, rol) 
VALUES ('director_deportivo', '1', 'director deportivo');

INSERT INTO Credenciales (usuario, contrasena, rol) 
VALUES ('medico', '1', 'medico');

INSERT INTO Credenciales (usuario, contrasena, rol) 
VALUES ('accionista', '1', 'accionista');

INSERT INTO Credenciales (usuario, contrasena, rol) 
VALUES ('vendedor', '1', 'vendedor');

INSERT INTO Credenciales (usuario, contrasena, rol) 
VALUES ('entrenador', '1', 'entrenador');

INSERT INTO Credenciales (usuario, contrasena, rol) 
VALUES ('director_comunicaciones', '1', 'director de comunicaciones');

INSERT INTO Credenciales (usuario, contrasena, rol) 
VALUES ('gestor_instalaciones', '1', 'gestor de instalaciones');



