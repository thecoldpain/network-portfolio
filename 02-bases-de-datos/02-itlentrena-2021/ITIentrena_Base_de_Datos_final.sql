CREATE DATABASE  IF NOT EXISTS `itientrena.uy` /*!40100 DEFAULT CHARACTER SET utf8 */;
USE `itientrena.uy`;
-- MySQL dump 10.13  Distrib 8.0.27, for Win64 (x86_64)
--
-- Host: 127.0.0.1    Database: itientrena.uy
-- ------------------------------------------------------
-- Server version	5.7.36-log

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `actividad deportiva`
--

DROP TABLE IF EXISTS `actividad deportiva`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `actividad deportiva` (
  `nombre` varchar(15) NOT NULL,
  `duracion en minutos` int(3) NOT NULL,
  `breve descripcion` varchar(50) DEFAULT NULL,
  `aforos` int(1) DEFAULT '8',
  PRIMARY KEY (`nombre`),
  UNIQUE KEY `nombre de actividad deportiva_UNIQUE` (`nombre`),
  UNIQUE KEY `aforos_UNIQUE` (`aforos`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `actividad deportiva`
--

LOCK TABLES `actividad deportiva` WRITE;
/*!40000 ALTER TABLE `actividad deportiva` DISABLE KEYS */;
/*!40000 ALTER TABLE `actividad deportiva` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `alumno`
--

DROP TABLE IF EXISTS `alumno`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `alumno` (
  `usuarios_alumno_Nickname` varchar(15) NOT NULL,
  `fecha de inscripcion` int(10) NOT NULL,
  PRIMARY KEY (`usuarios_alumno_Nickname`),
  CONSTRAINT `usuario_alumno_Nickname` FOREIGN KEY (`usuarios_alumno_Nickname`) REFERENCES `usuarios` (`Nickname`) ON DELETE NO ACTION ON UPDATE NO ACTION
) ENGINE=InnoDB DEFAULT CHARSET=utf8;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `alumno`
--

LOCK TABLES `alumno` WRITE;
/*!40000 ALTER TABLE `alumno` DISABLE KEYS */;
/*!40000 ALTER TABLE `alumno` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `clase`
--

DROP TABLE IF EXISTS `clase`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `clase` (
  `fecha de inicio` int(11) NOT NULL,
  `hora de inicio` int(11) NOT NULL,
  `actividad deportiva_nombre` varchar(15) NOT NULL,
  `alumno_usuarios_Nickname` varchar(15) NOT NULL,
  `profesor_usuarios_Nickname` varchar(15) NOT NULL,
  PRIMARY KEY (`fecha de inicio`,`hora de inicio`,`actividad deportiva_nombre`,`alumno_usuarios_Nickname`,`profesor_usuarios_Nickname`),
  KEY `fk_clase_actividad deportiva1_idx` (`actividad deportiva_nombre`),
  KEY `fk_clase_alumno1_idx` (`alumno_usuarios_Nickname`),
  KEY `fk_clase_profesor1_idx` (`profesor_usuarios_Nickname`),
  CONSTRAINT `fk_clase_actividad deportiva1` FOREIGN KEY (`actividad deportiva_nombre`) REFERENCES `actividad deportiva` (`nombre`) ON DELETE NO ACTION ON UPDATE NO ACTION,
  CONSTRAINT `fk_clase_alumno1` FOREIGN KEY (`alumno_usuarios_Nickname`) REFERENCES `alumno` (`usuarios_alumno_Nickname`) ON DELETE NO ACTION ON UPDATE NO ACTION,
  CONSTRAINT `fk_clase_profesor1` FOREIGN KEY (`profesor_usuarios_Nickname`) REFERENCES `profesor` (`usuarios_profesor_Nickname`) ON DELETE NO ACTION ON UPDATE NO ACTION
) ENGINE=InnoDB DEFAULT CHARSET=utf8;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `clase`
--

LOCK TABLES `clase` WRITE;
/*!40000 ALTER TABLE `clase` DISABLE KEYS */;
/*!40000 ALTER TABLE `clase` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `profesor`
--

DROP TABLE IF EXISTS `profesor`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `profesor` (
  `biografia y/o link` varchar(200) NOT NULL,
  `usuarios_profesor_Nickname` varchar(15) NOT NULL,
  PRIMARY KEY (`usuarios_profesor_Nickname`),
  KEY `fk_profesor_usuarios1_idx` (`usuarios_profesor_Nickname`),
  CONSTRAINT `usuario_profesor_Nickname` FOREIGN KEY (`usuarios_profesor_Nickname`) REFERENCES `usuarios` (`Nickname`) ON DELETE NO ACTION ON UPDATE NO ACTION
) ENGINE=InnoDB DEFAULT CHARSET=utf8;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `profesor`
--

LOCK TABLES `profesor` WRITE;
/*!40000 ALTER TABLE `profesor` DISABLE KEYS */;
/*!40000 ALTER TABLE `profesor` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `usuarios`
--

DROP TABLE IF EXISTS `usuarios`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `usuarios` (
  `Nickname` varchar(15) NOT NULL,
  `nombre` varchar(15) NOT NULL,
  `apellido` varchar(15) NOT NULL,
  `correo electronico` varchar(25) NOT NULL,
  `fecha de nacimiento` varchar(8) CHARACTER SET ascii NOT NULL,
  PRIMARY KEY (`Nickname`),
  UNIQUE KEY `Nickname_UNIQUE` (`Nickname`),
  UNIQUE KEY `correo electronico_UNIQUE` (`correo electronico`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `usuarios`
--

LOCK TABLES `usuarios` WRITE;
/*!40000 ALTER TABLE `usuarios` DISABLE KEYS */;
/*!40000 ALTER TABLE `usuarios` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2021-11-17 14:53:39
