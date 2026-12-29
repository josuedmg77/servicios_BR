-- MySQL dump 10.13  Distrib 8.0.46, for Linux (x86_64)
--
-- Host: localhost    Database: serviciosdb
-- ------------------------------------------------------
-- Server version	8.0.46

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `categoria`
--

DROP TABLE IF EXISTS `categoria`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `categoria` (
  `codigo` varchar(10) NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `descripcion` varchar(200) DEFAULT NULL,
  PRIMARY KEY (`codigo`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `categoria`
--

LOCK TABLES `categoria` WRITE;
/*!40000 ALTER TABLE `categoria` DISABLE KEYS */;
INSERT INTO `categoria` VALUES ('CAT01','Telefonía móvil','Recargas y planes de celular'),('CAT02','Internet y televisión','Pagos de internet y televisión por cable'),('CAT03','Servicios básicos','Agua, luz, gas y recolección de basura'),('CAT04','Impuestos y trámites','Predial, vehicular, SRI y registro civil'),('CAT05','Financiero','Tarjetas, préstamos y créditos');
/*!40000 ALTER TABLE `categoria` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `cliente`
--

DROP TABLE IF EXISTS `cliente`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `cliente` (
  `cedula` varchar(10) NOT NULL,
  `nombre` varchar(50) NOT NULL,
  `apellido` varchar(50) NOT NULL,
  `telefono` varchar(15) DEFAULT NULL,
  `correo` varchar(100) DEFAULT NULL,
  PRIMARY KEY (`cedula`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `cliente`
--

LOCK TABLES `cliente` WRITE;
/*!40000 ALTER TABLE `cliente` DISABLE KEYS */;
INSERT INTO `cliente` VALUES ('1700000001','Juan','Pérez','0990000001','juan.perez@example.com'),('1700000002','María','Gómez','0990000002','maria.gomez@example.com'),('1700000003','Carlos','Andrade','0990000003','carlos.andrade@example.com'),('1700000004','Lucía','Torres','0990000004','lucia.torres@example.com'),('1700000005','Pedro','Vega','0990000005','pedro.vega@example.com');
/*!40000 ALTER TABLE `cliente` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `cuenta`
--

DROP TABLE IF EXISTS `cuenta`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `cuenta` (
  `numero` varchar(20) NOT NULL,
  `cedula` varchar(10) DEFAULT NULL,
  `saldo` decimal(10,2) DEFAULT NULL,
  PRIMARY KEY (`numero`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `cuenta`
--

LOCK TABLES `cuenta` WRITE;
/*!40000 ALTER TABLE `cuenta` DISABLE KEYS */;
INSERT INTO `cuenta` VALUES ('1001','1700000001',200.00),('1002','1700000002',50.00),('210100295','1727405696',20.00);
/*!40000 ALTER TABLE `cuenta` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `metodo_pago`
--

DROP TABLE IF EXISTS `metodo_pago`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `metodo_pago` (
  `codigo` varchar(10) NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `descripcion` varchar(200) DEFAULT NULL,
  PRIMARY KEY (`codigo`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `metodo_pago`
--

LOCK TABLES `metodo_pago` WRITE;
/*!40000 ALTER TABLE `metodo_pago` DISABLE KEYS */;
INSERT INTO `metodo_pago` VALUES ('MET01','Efectivo','Pago en ventanilla con dinero en efectivo'),('MET02','Tarjeta de crédito','Pago con tarjeta de crédito'),('MET03','Tarjeta de débito','Pago con tarjeta de débito'),('MET04','Transferencia bancaria','Pago por transferencia desde el banco');
/*!40000 ALTER TABLE `metodo_pago` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `pago`
--

DROP TABLE IF EXISTS `pago`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `pago` (
  `codigo` varchar(10) NOT NULL,
  `codigoCliente` varchar(10) NOT NULL,
  `codigoServicio` varchar(10) NOT NULL,
  `codigoMetodoPago` varchar(10) NOT NULL,
  `monto` decimal(10,2) NOT NULL,
  `fecha` date NOT NULL,
  `estado` varchar(20) NOT NULL,
  PRIMARY KEY (`codigo`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `pago`
--

LOCK TABLES `pago` WRITE;
/*!40000 ALTER TABLE `pago` DISABLE KEYS */;
INSERT INTO `pago` VALUES ('PAG01','1700000001','INT01','MET02',25.50,'2026-12-01','PAGADO'),('PAG02','1700000002','LUZ02','MET04',18.75,'2026-12-03','PAGADO'),('PAG03','1700000001','REC01','MET01',5.00,'2026-12-05','PAGADO'),('PAG04','1700000003','AGU02','MET03',12.40,'2026-12-10','PENDIENTE'),('PAG05','1700000004','PLN02','MET02',30.00,'2026-12-12','PAGADO'),('PAG06','1700000005','SRI02','MET04',46.80,'2026-12-15','PENDIENTE'),('PAG07','17221260','REC01','MET01',5.00,'2026-12-17','PAGADO');
/*!40000 ALTER TABLE `pago` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `planilla`
--

DROP TABLE IF EXISTS `planilla`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `planilla` (
  `referencia` varchar(20) NOT NULL,
  `empresa` varchar(50) NOT NULL,
  `cedula` varchar(10) DEFAULT NULL,
  `mes` varchar(7) NOT NULL,
  `valor` decimal(10,2) DEFAULT NULL,
  `estado` varchar(10) DEFAULT NULL,
  PRIMARY KEY (`referencia`,`empresa`,`mes`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `planilla`
--

LOCK TABLES `planilla` WRITE;
/*!40000 ALTER TABLE `planilla` DISABLE KEYS */;
INSERT INTO `planilla` VALUES ('AG-1001','EPMAPS','1700000001','2026-12',12.40,'PENDIENTE'),('CL-3002','CLARO','1700000004','2026-12',22.00,'PENDIENTE'),('LZ-2001','EMPRESA ELÉCTRICA QUITO','1700000002','2026-12',18.75,'PENDIENTE'),('NT-3001','NETLIFE','1700000003','2026-12',25.50,'PENDIENTE');
/*!40000 ALTER TABLE `planilla` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `proveedor`
--

DROP TABLE IF EXISTS `proveedor`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `proveedor` (
  `codigo` varchar(10) NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `telefono` varchar(20) DEFAULT NULL,
  `ciudad` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`codigo`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `proveedor`
--

LOCK TABLES `proveedor` WRITE;
/*!40000 ALTER TABLE `proveedor` DISABLE KEYS */;
INSERT INTO `proveedor` VALUES ('PRV01','CLARO','1800-100-001','Quito'),('PRV02','MOVISTAR','1800-100-002','Quito'),('PRV03','CNT','1800-100-003','Quito'),('PRV04','NETLIFE','1800-100-004','Guayaquil'),('PRV05','XTRIM','1800-100-005','Guayaquil'),('PRV06','ETAPA','1800-100-006','Cuenca'),('PRV07','EMPRESA ELÉCTRICA QUITO','1800-100-007','Quito'),('PRV08','EPMAPS','1800-100-008','Quito');
/*!40000 ALTER TABLE `proveedor` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `servicio`
--

DROP TABLE IF EXISTS `servicio`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `servicio` (
  `codigo` varchar(10) NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `proveedor` varchar(50) NOT NULL,
  PRIMARY KEY (`codigo`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `servicio`
--

LOCK TABLES `servicio` WRITE;
/*!40000 ALTER TABLE `servicio` DISABLE KEYS */;
INSERT INTO `servicio` VALUES ('AGU01','Pago de agua potable','EMPRESA DE AGUA'),('AGU02','Pago de agua potable','EPMAPS'),('AGU03','Pago de agua potable','INTERAGUA'),('AGU04','Pago de agua potable','ETAPA'),('BAS01','Recolección de basura','EMASEO'),('BAS02','Recolección de basura','EMAC'),('COO01','Pago de crédito','COOPERATIVA JEP'),('GAS01','Gas doméstico','DURAGAS'),('IES01','Aportes y planillas','IESS'),('IES02','Pago de préstamos','BIESS'),('INT01','Pago de internet','CLARO'),('INT02','Pago de internet','NETLIFE'),('INT03','Pago de internet','XTRIM'),('INT04','Pago de internet','CNT'),('INT05','Pago de internet','PUNTONET'),('INT06','Pago de internet','ETAPA'),('LUZ01','Pago de luz eléctrica','EMPRESA ELECTRICA'),('LUZ02','Pago de luz eléctrica','EMPRESA ELÉCTRICA QUITO'),('LUZ03','Pago de luz eléctrica','CNEL EP'),('LUZ04','Pago de luz eléctrica','CENTROSUR'),('LUZ05','Pago de luz eléctrica','EMPRESA ELÉCTRICA AMBATO'),('PLN01','Pago de plan celular','CLARO'),('PLN02','Pago de plan celular','MOVISTAR'),('PLN03','Pago de plan celular','CNT'),('PRE01','Impuesto predial','MUNICIPIO DE QUITO'),('PRE02','Impuesto predial','MUNICIPIO DE GUAYAQUIL'),('PRE03','Impuesto predial','MUNICIPIO DE CUENCA'),('REC01','Recargas','Free Fire'),('REC02','Recarga de saldo','MOVISTAR'),('REC03','Recarga de saldo','CNT'),('REC04','Recarga de saldo','TUENTI'),('REG01','Trámites de cédula y pasaporte','REGISTRO CIVIL'),('SRI01','Declaración de impuesto a la renta','SRI'),('SRI02','Declaración de IVA','SRI'),('SRI03','Pago de RIMPE','SRI'),('TAR01','Pago de tarjeta de crédito','BANCO PICHINCHA'),('TAR02','Pago de tarjeta de crédito','BANCO GUAYAQUIL'),('TAR03','Pago de tarjeta de crédito','PRODUBANCO'),('TEL01','Pago de telefonía fija','CNT'),('TEL02','Pago de telefonía fija','ETAPA'),('TVC01','Televisión por cable','DIRECTV'),('TVC02','Televisión por cable','CLARO TV'),('TVC03','Televisión por cable','XTRIM TV'),('VEH01','Matrícula vehicular','ANT'),('VEH02','Impuesto vehicular','SRI'),('VEH03','Multas de tránsito','ANT');
/*!40000 ALTER TABLE `servicio` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `transaccion`
--

DROP TABLE IF EXISTS `transaccion`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `transaccion` (
  `id` int NOT NULL AUTO_INCREMENT,
  `fecha` datetime DEFAULT CURRENT_TIMESTAMP,
  `operacion` varchar(20) DEFAULT NULL,
  `empresa` varchar(50) DEFAULT NULL,
  `cedula` varchar(10) DEFAULT NULL,
  `referencia` varchar(20) DEFAULT NULL,
  `valor` decimal(10,2) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `transaccion`
--

LOCK TABLES `transaccion` WRITE;
/*!40000 ALTER TABLE `transaccion` DISABLE KEYS */;
INSERT INTO `transaccion` VALUES (1,'2026-12-27 19:23:27','Recarga','MOVISTAR','1727405696','0992734466',1.05),(2,'2026-12-27 19:29:26','Depósito','BANCO PICHINCHA','1727405696','210100295',120.00),(3,'2026-12-27 19:29:51','Retiro','BANCO PICHINCHA','1727405696','210100295',100.00);
/*!40000 ALTER TABLE `transaccion` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-12-29  6:42:50
