--Datos para carga inicial de la base de datos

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

