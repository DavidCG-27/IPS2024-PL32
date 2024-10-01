--Datos para carga inicial de la base de datos

<<<<<<< Upstream, based on origin/main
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


=======
-- Jugadores de categoría Juvenil
INSERT INTO Empleados (dni, nombre, apellido, telefono, fecha_nacimiento, posicion, salario, es_deportivo) VALUES 
('JUV001', 'Lucas', 'Martínez', '123456789', '2005-06-15', 'Delantero', 1500, 1),
('JUV002', 'Mía', 'González', '123456780', '2005-05-22', 'Centrocampista', 1500, 1),
('JUV003', 'Sofía', 'Pérez', '123456781', '2005-04-10', 'Defensa', 1500, 1),
('JUV004', 'Liam', 'Fernández', '123456782', '2005-03-05', 'Portero', 1500, 1),
('JUV005', 'Noah', 'Rodríguez', '123456783', '2005-02-25', 'Delantero', 1500, 1),
('JUV006', 'Emma', 'Hernández', '123456784', '2005-01-30', 'Centrocampista', 1500, 1),
('JUV007', 'Olivia', 'García', '123456785', '2005-07-18', 'Defensa', 1500, 1);

-- Jugadores de categoría Cadete
INSERT INTO Empleados (dni, nombre, apellido, telefono, fecha_nacimiento, posicion, salario, es_deportivo) VALUES 
('CAD001', 'Ethan', 'López', '123456786', '2007-06-15', 'Delantero', 1200, 1),
('CAD002', 'Isabella', 'Martín', '123456787', '2007-05-22', 'Centrocampista', 1200, 1),
('CAD003', 'Ava', 'Cruz', '123456788', '2007-04-10', 'Defensa', 1200, 1),
('CAD004', 'Mason', 'Torres', '123456789', '2007-03-05', 'Portero', 1200, 1),
('CAD005', 'Lily', 'Ramírez', '123456790', '2007-02-25', 'Delantero', 1200, 1),
('CAD006', 'James', 'Vásquez', '123456791', '2007-01-30', 'Centrocampista', 1200, 1),
('CAD007', 'Zoe', 'Soto', '123456792', '2007-07-18', 'Defensa', 1200, 1);
 
-- Jugadores de categoría Infantil
INSERT INTO Empleados (dni, nombre, apellido, telefono, fecha_nacimiento, posicion, salario, es_deportivo) VALUES 
('INF001', 'Alexander', 'Díaz', '123456793', '2009-06-15', 'Delantero', 1000, 1),
('INF002', 'Charlotte', 'Bermúdez', '123456794', '2009-05-22', 'Centrocampista', 1000, 1),
('INF003', 'Aiden', 'Reyes', '123456795', '2009-04-10', 'Defensa', 1000, 1),
('INF004', 'Harper', 'Ortega', '123456796', '2009-03-05', 'Portero', 1000, 1),
('INF005', 'Santiago', 'Castillo', '123456797', '2009-02-25', 'Delantero', 1000, 1),
('INF006', 'Ella', 'Maldonado', '123456798', '2009-01-30', 'Centrocampista', 1000, 1),
('INF007', 'Benjamin', 'Salazar', '123456799', '2009-07-18', 'Defensa', 1000, 1);

-- Jugadores de categoría Alevín
INSERT INTO Empleados (dni, nombre, apellido, telefono, fecha_nacimiento, posicion, salario, es_deportivo) VALUES 
('ALE001', 'David', 'Cano', '123456800', '2011-06-15', 'Delantero', 800, 1),
('ALE002', 'Grace', 'Paniagua', '123456801', '2011-05-22', 'Centrocampista', 800, 1),
('ALE003', 'Daniel', 'Mena', '123456802', '2011-04-10', 'Defensa', 800, 1),
('ALE004', 'Chloe', 'Rivas', '123456803', '2011-03-05', 'Portero', 800, 1),
('ALE005', 'Gabriel', 'Zambrano', '123456804', '2011-02-25', 'Delantero', 800, 1),
('ALE006', 'Madison', 'Guzmán', '123456805', '2011-01-30', 'Centrocampista', 800, 1),
('ALE007', 'Lucas', 'Flores', '123456806', '2011-07-18', 'Defensa', 800, 1);

-- Jugadores de categoría Benjamín
INSERT INTO Empleados (dni, nombre, apellido, telefono, fecha_nacimiento, posicion, salario, es_deportivo) VALUES 
('BEN001', 'Jackson', 'Lara', '123456807', '2013-06-15', 'Delantero', 600, 1),
('BEN002', 'Scarlett', 'Cervantes', '123456808', '2013-05-22', 'Centrocampista', 600, 1),
('BEN003', 'Henry', 'Vera', '123456809', '2013-04-10', 'Defensa', 600, 1),
('BEN004', 'Avery', 'Ceballos', '123456810', '2013-03-05', 'Portero', 600, 1),
('BEN005', 'Samuel', 'Ayala', '123456811', '2013-02-25', 'Delantero', 600, 1),
('BEN006', 'Mila', 'Sierra', '123456812', '2013-01-30', 'Centrocampista', 600, 1),
('BEN007', 'Carter', 'Rondón', '123456813', '2013-07-18', 'Defensa', 600, 1);
 
-- Jugadores de categoría Pre-Benjamín
INSERT INTO Empleados (dni, nombre, apellido, telefono, fecha_nacimiento, posicion, salario, es_deportivo) VALUES 
('PRE001', 'Owen', 'Salas', '123456814', '2015-06-15', 'Delantero', 500, 1),
('PRE002', 'Luna', 'Núñez', '123456815', '2015-05-22', 'Centrocampista', 500, 1),
('PRE003', 'Isaiah', 'Montero', '123456816', '2015-04-10', 'Defensa', 500, 1),
('PRE004', 'Ella', 'Pérez', '123456817', '2015-03-05', 'Portero', 500, 1),
('PRE005', 'Henry', 'Ibarra', '123456818', '2015-02-25', 'Delantero', 500, 1),
('PRE006', 'Layla', 'Gallegos', '123456819', '2015-01-30', 'Centrocampista', 500, 1),
('PRE007', 'Mason', 'Pérez', '123456820', '2015-07-18', 'Defensa', 500, 1);

INSERT INTO Empleados (dni, nombre, apellido, telefono, fecha_nacimiento, posicion, salario, es_deportivo) VALUES 
('ENT001', 'Fernando', 'Sánchez', '123456821', '1980-01-15', 'Entrenador', 3000, 1),
('ENT002', 'María', 'López', '123456822', '1985-02-20', 'Entrenador', 3200, 1),
('ENT003', 'Carlos', 'Martínez', '123456823', '1978-03-25', 'Entrenador', 3500, 1),
('ENT004', 'Ana', 'González', '123456824', '1990-04-30', 'Entrenador', 3100, 1),
('ENT005', 'Javier', 'Pérez', '123456825', '1982-05-05', 'Entrenador', 3000, 1),
('ENT006', 'Laura', 'Hernández', '123456826', '1988-06-10', 'Entrenador', 3400, 1),
('ENT007', 'José', 'Torres', '123456827', '1983-07-15', 'Entrenador', 3300, 1),
('ENT008', 'Patricia', 'Ramírez', '123456828', '1986-08-20', 'Entrenador', 3600, 1),
('ENT009', 'Diego', 'Vásquez', '123456829', '1975-09-25', 'Entrenador', 3700, 1),
('ENT010', 'Claudia', 'Salazar', '123456830', '1992-10-30', 'Entrenador', 3000, 1);
>>>>>>> branch 'rama_diego' of https://github.com/UO295168/IPS2024-PL32.git

