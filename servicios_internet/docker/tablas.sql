SET NAMES utf8mb4;

CREATE TABLE proveedores (
  codigo VARCHAR(20) NOT NULL,
  nombre VARCHAR(150) NOT NULL,
  telefono VARCHAR(20) NOT NULL,
  ciudad VARCHAR(20) NOT NULL,
  PRIMARY KEY (codigo)
);
INSERT INTO proveedores (codigo, nombre, telefono, ciudad) VALUES
  ('PRV01', 'CLARO', '1800-100-001', 'Quito'),
  ('PRV02', 'MOVISTAR', '1800-100-002', 'Quito'),
  ('PRV03', 'CNT', '1800-100-003', 'Quito'),
  ('PRV04', 'NETLIFE', '1800-100-004', 'Guayaquil'),
  ('PRV05', 'XTRIM', '1800-100-005', 'Guayaquil'),
  ('PRV06', 'ETAPA', '1800-100-006', 'Cuenca'),
  ('PRV07', 'EMPRESA ELÉCTRICA QUITO', '1800-100-007', 'Quito'),
  ('PRV08', 'EPMAPS', '1800-100-008', 'Quito');

CREATE TABLE categorias (
  codigo VARCHAR(20) NOT NULL,
  nombre VARCHAR(150) NOT NULL,
  descripcion VARCHAR(150) NOT NULL,
  PRIMARY KEY (codigo)
);
INSERT INTO categorias (codigo, nombre, descripcion) VALUES
  ('CAT01', 'Telefonía móvil', 'Recargas y planes de celular'),
  ('CAT02', 'Internet y televisión', 'Pagos de internet y televisión por cable'),
  ('CAT03', 'Servicios básicos', 'Agua, luz, gas y recolección de basura'),
  ('CAT04', 'Impuestos y trámites', 'Predial, vehicular, SRI y registro civil'),
  ('CAT05', 'Financiero', 'Tarjetas, préstamos y créditos');

CREATE TABLE clientes (
  cedula VARCHAR(20) NOT NULL,
  nombre VARCHAR(150) NOT NULL,
  apellido VARCHAR(20) NOT NULL,
  telefono VARCHAR(20) NOT NULL,
  correo VARCHAR(150) NOT NULL,
  PRIMARY KEY (cedula)
);
INSERT INTO clientes (cedula, nombre, apellido, telefono, correo) VALUES
  ('1700000001', 'Juan', 'Pérez', '0990000001', 'juan.perez@example.com'),
  ('1700000002', 'María', 'Gómez', '0990000002', 'maria.gomez@example.com'),
  ('1700000003', 'Carlos', 'Andrade', '0990000003', 'carlos.andrade@example.com'),
  ('1700000004', 'Lucía', 'Torres', '0990000004', 'lucia.torres@example.com'),
  ('1700000005', 'Pedro', 'Vega', '0990000005', 'pedro.vega@example.com');

CREATE TABLE metodos_pago (
  codigo VARCHAR(20) NOT NULL,
  nombre VARCHAR(150) NOT NULL,
  descripcion VARCHAR(150) NOT NULL,
  PRIMARY KEY (codigo)
);
INSERT INTO metodos_pago (codigo, nombre, descripcion) VALUES
  ('MET01', 'Efectivo', 'Pago en ventanilla con dinero en efectivo'),
  ('MET02', 'Tarjeta de crédito', 'Pago con tarjeta de crédito'),
  ('MET03', 'Tarjeta de débito', 'Pago con tarjeta de débito'),
  ('MET04', 'Transferencia bancaria', 'Pago por transferencia desde el banco');

CREATE TABLE servicios (
  codigo VARCHAR(20) NOT NULL,
  nombre VARCHAR(150) NOT NULL,
  proveedor VARCHAR(150) NOT NULL,
  PRIMARY KEY (codigo)
);
INSERT INTO servicios (codigo, nombre, proveedor) VALUES
  ('REC01', 'Recarga de saldo', 'CLARO'),
  ('REC02', 'Recarga de saldo', 'MOVISTAR'),
  ('REC03', 'Recarga de saldo', 'CNT'),
  ('REC04', 'Recarga de saldo', 'TUENTI'),
  ('PLN01', 'Pago de plan celular', 'CLARO'),
  ('PLN02', 'Pago de plan celular', 'MOVISTAR'),
  ('PLN03', 'Pago de plan celular', 'CNT'),
  ('INT01', 'Pago de internet', 'CLARO'),
  ('INT02', 'Pago de internet', 'NETLIFE'),
  ('INT03', 'Pago de internet', 'XTRIM'),
  ('INT04', 'Pago de internet', 'CNT'),
  ('INT05', 'Pago de internet', 'PUNTONET'),
  ('INT06', 'Pago de internet', 'ETAPA'),
  ('TEL01', 'Pago de telefonía fija', 'CNT'),
  ('TEL02', 'Pago de telefonía fija', 'ETAPA'),
  ('TVC01', 'Televisión por cable', 'DIRECTV'),
  ('TVC02', 'Televisión por cable', 'CLARO TV'),
  ('TVC03', 'Televisión por cable', 'XTRIM TV'),
  ('AGU01', 'Pago de agua potable', 'EMPRESA DE AGUA'),
  ('AGU02', 'Pago de agua potable', 'EPMAPS'),
  ('AGU03', 'Pago de agua potable', 'INTERAGUA'),
  ('AGU04', 'Pago de agua potable', 'ETAPA'),
  ('LUZ01', 'Pago de luz eléctrica', 'EMPRESA ELECTRICA'),
  ('LUZ02', 'Pago de luz eléctrica', 'EMPRESA ELÉCTRICA QUITO'),
  ('LUZ03', 'Pago de luz eléctrica', 'CNEL EP'),
  ('LUZ04', 'Pago de luz eléctrica', 'CENTROSUR'),
  ('LUZ05', 'Pago de luz eléctrica', 'EMPRESA ELÉCTRICA AMBATO'),
  ('BAS01', 'Recolección de basura', 'EMASEO'),
  ('BAS02', 'Recolección de basura', 'EMAC'),
  ('GAS01', 'Gas doméstico', 'DURAGAS'),
  ('PRE01', 'Impuesto predial', 'MUNICIPIO DE QUITO'),
  ('PRE02', 'Impuesto predial', 'MUNICIPIO DE GUAYAQUIL'),
  ('PRE03', 'Impuesto predial', 'MUNICIPIO DE CUENCA'),
  ('VEH01', 'Matrícula vehicular', 'ANT'),
  ('VEH02', 'Impuesto vehicular', 'SRI'),
  ('VEH03', 'Multas de tránsito', 'ANT'),
  ('SRI01', 'Declaración de impuesto a la renta', 'SRI'),
  ('SRI02', 'Declaración de IVA', 'SRI'),
  ('SRI03', 'Pago de RIMPE', 'SRI'),
  ('IES01', 'Aportes y planillas', 'IESS'),
  ('IES02', 'Pago de préstamos', 'BIESS'),
  ('TAR01', 'Pago de tarjeta de crédito', 'BANCO PICHINCHA'),
  ('TAR02', 'Pago de tarjeta de crédito', 'BANCO GUAYAQUIL'),
  ('TAR03', 'Pago de tarjeta de crédito', 'PRODUBANCO'),
  ('COO01', 'Pago de crédito', 'COOPERATIVA JEP'),
  ('REG01', 'Trámites de cédula y pasaporte', 'REGISTRO CIVIL');

CREATE TABLE pagos (
  codigo VARCHAR(20) NOT NULL,
  codigo_cliente VARCHAR(20) NOT NULL,
  codigo_servicio VARCHAR(20) NOT NULL,
  codigo_metodo_pago VARCHAR(20) NOT NULL,
  monto DECIMAL(10,2) NOT NULL,
  fecha DATE NOT NULL,
  estado VARCHAR(20) NOT NULL,
  PRIMARY KEY (codigo),
  FOREIGN KEY (codigo_cliente) REFERENCES clientes(cedula),
  FOREIGN KEY (codigo_servicio) REFERENCES servicios(codigo),
  FOREIGN KEY (codigo_metodo_pago) REFERENCES metodos_pago(codigo)
);
INSERT INTO pagos (codigo, codigo_cliente, codigo_servicio, codigo_metodo_pago, monto, fecha, estado) VALUES
  ('PAG01', '1700000001', 'INT01', 'MET02', 25.5, '2026-12-01', 'PAGADO'),
  ('PAG02', '1700000002', 'LUZ02', 'MET04', 18.75, '2026-12-03', 'PAGADO'),
  ('PAG03', '1700000001', 'REC01', 'MET01', 5.0, '2026-12-05', 'PAGADO'),
  ('PAG04', '1700000003', 'AGU02', 'MET03', 12.4, '2026-12-10', 'PENDIENTE'),
  ('PAG05', '1700000004', 'PLN02', 'MET02', 30.0, '2026-12-12', 'PAGADO'),
  ('PAG06', '1700000005', 'SRI02', 'MET04', 46.8, '2026-12-15', 'PENDIENTE');
