CREATE DATABASE  IF NOT EXISTS `wallet` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;
USE `wallet`;
-- MySQL dump 10.13  Distrib 8.0.36, for Win64 (x86_64)
--
-- Host: localhost    Database: wallet
-- ------------------------------------------------------
-- Server version	8.3.0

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
-- Temporary view structure for view `card_view`
--

DROP TABLE IF EXISTS `card_view`;
/*!50001 DROP VIEW IF EXISTS `card_view`*/;
SET @saved_cs_client     = @@character_set_client;
/*!50503 SET character_set_client = utf8mb4 */;
/*!50001 CREATE VIEW `card_view` AS SELECT 
 1 AS `card_issuer_id`,
 1 AS `card_network_id`,
 1 AS `card_type_id`,
 1 AS `card_issuer_name`,
 1 AS `card_network_name`,
 1 AS `card_type_name`*/;
SET character_set_client = @saved_cs_client;

--
-- Table structure for table `metadata_card_issuer`
--

DROP TABLE IF EXISTS `metadata_card_issuer`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `metadata_card_issuer` (
  `id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(100) NOT NULL,
  `short_name` varchar(45) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `name` (`name`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `metadata_card_network`
--

DROP TABLE IF EXISTS `metadata_card_network`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `metadata_card_network` (
  `id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(100) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `name` (`name`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `metadata_card_type`
--

DROP TABLE IF EXISTS `metadata_card_type`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `metadata_card_type` (
  `id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(100) NOT NULL,
  `card_issuer_id` int NOT NULL,
  `card_network_id` int NOT NULL,
  PRIMARY KEY (`id`),
  KEY `card_issuer_id` (`card_issuer_id`),
  KEY `card_network_id` (`card_network_id`),
  CONSTRAINT `metadata_card_type_ibfk_1` FOREIGN KEY (`card_issuer_id`) REFERENCES `metadata_card_issuer` (`id`),
  CONSTRAINT `metadata_card_type_ibfk_2` FOREIGN KEY (`card_network_id`) REFERENCES `metadata_card_network` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=18 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `metadata_category`
--

DROP TABLE IF EXISTS `metadata_category`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `metadata_category` (
  `id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(100) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `name` (`name`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `metadata_promo`
--

DROP TABLE IF EXISTS `metadata_promo`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `metadata_promo` (
  `id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(100) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `name` (`name`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `promo`
--

DROP TABLE IF EXISTS `promo`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `promo` (
  `id` int NOT NULL AUTO_INCREMENT,
  `category_id` int NOT NULL,
  `title` varchar(45) DEFAULT NULL,
  `location` varchar(45) DEFAULT NULL,
  `offer` mediumtext,
  `start_date` date DEFAULT NULL,
  `end_date` date DEFAULT NULL,
  `logo_path` varchar(255) DEFAULT NULL,
  `create_date` datetime DEFAULT CURRENT_TIMESTAMP,
  `update_date` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `category_id` (`category_id`),
  CONSTRAINT `promo_ibfk_1` FOREIGN KEY (`category_id`) REFERENCES `metadata_category` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=19 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `promo_card`
--

DROP TABLE IF EXISTS `promo_card`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `promo_card` (
  `id` int NOT NULL AUTO_INCREMENT,
  `promo_id` int NOT NULL,
  `card_type_id` int NOT NULL,
  `create_date` datetime DEFAULT CURRENT_TIMESTAMP,
  `update_date` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `promo_id` (`promo_id`),
  KEY `card_type_id` (`card_type_id`),
  CONSTRAINT `promo_card_ibfk_1` FOREIGN KEY (`promo_id`) REFERENCES `promo` (`id`),
  CONSTRAINT `promo_card_ibfk_2` FOREIGN KEY (`card_type_id`) REFERENCES `metadata_card_type` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=45 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Temporary view structure for view `promo_card_view`
--

DROP TABLE IF EXISTS `promo_card_view`;
/*!50001 DROP VIEW IF EXISTS `promo_card_view`*/;
SET @saved_cs_client     = @@character_set_client;
/*!50503 SET character_set_client = utf8mb4 */;
/*!50001 CREATE VIEW `promo_card_view` AS SELECT 
 1 AS `id`,
 1 AS `promo_id`,
 1 AS `card_type_id`,
 1 AS `card_type_name`,
 1 AS `card_issuer_id`,
 1 AS `card_issuer_name`,
 1 AS `card_network_id`,
 1 AS `card_network_name`*/;
SET character_set_client = @saved_cs_client;

--
-- Temporary view structure for view `promo_info_view`
--

DROP TABLE IF EXISTS `promo_info_view`;
/*!50001 DROP VIEW IF EXISTS `promo_info_view`*/;
SET @saved_cs_client     = @@character_set_client;
/*!50503 SET character_set_client = utf8mb4 */;
/*!50001 CREATE VIEW `promo_info_view` AS SELECT 
 1 AS `id`,
 1 AS `category_id`,
 1 AS `category_name`,
 1 AS `title`,
 1 AS `location`,
 1 AS `logo_path`,
 1 AS `offer`,
 1 AS `start_date`,
 1 AS `end_date`,
 1 AS `create_date`,
 1 AS `update_date`*/;
SET character_set_client = @saved_cs_client;

--
-- Table structure for table `promo_type`
--

DROP TABLE IF EXISTS `promo_type`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `promo_type` (
  `id` int NOT NULL AUTO_INCREMENT,
  `promo_id` int NOT NULL,
  `type_id` int NOT NULL,
  `create_date` datetime DEFAULT CURRENT_TIMESTAMP,
  `update_date` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `promo_id` (`promo_id`),
  KEY `type_id` (`type_id`),
  CONSTRAINT `promo_type_ibfk_1` FOREIGN KEY (`promo_id`) REFERENCES `promo` (`id`),
  CONSTRAINT `promo_type_ibfk_2` FOREIGN KEY (`type_id`) REFERENCES `metadata_promo` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=44 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Temporary view structure for view `promo_type_view`
--

DROP TABLE IF EXISTS `promo_type_view`;
/*!50001 DROP VIEW IF EXISTS `promo_type_view`*/;
SET @saved_cs_client     = @@character_set_client;
/*!50503 SET character_set_client = utf8mb4 */;
/*!50001 CREATE VIEW `promo_type_view` AS SELECT 
 1 AS `id`,
 1 AS `promo_id`,
 1 AS `promo_type_id`,
 1 AS `promo_type_name`*/;
SET character_set_client = @saved_cs_client;

--
-- Temporary view structure for view `promo_view`
--

DROP TABLE IF EXISTS `promo_view`;
/*!50001 DROP VIEW IF EXISTS `promo_view`*/;
SET @saved_cs_client     = @@character_set_client;
/*!50503 SET character_set_client = utf8mb4 */;
/*!50001 CREATE VIEW `promo_view` AS SELECT 
 1 AS `id`,
 1 AS `promo_id`,
 1 AS `promo_type_id`,
 1 AS `promo_type_name`,
 1 AS `category_id`,
 1 AS `category_name`,
 1 AS `card_issuer_id`,
 1 AS `card_issuer_name`,
 1 AS `card_network_id`,
 1 AS `card_network_name`,
 1 AS `card_type_id`,
 1 AS `card_type_name`,
 1 AS `title`,
 1 AS `location`,
 1 AS `logo_path`,
 1 AS `offer`,
 1 AS `start_date`,
 1 AS `end_date`,
 1 AS `create_date`,
 1 AS `update_date`*/;
SET character_set_client = @saved_cs_client;

--
-- Dumping events for database 'wallet'
--

--
-- Dumping routines for database 'wallet'
--

--
-- Final view structure for view `card_view`
--

/*!50001 DROP VIEW IF EXISTS `card_view`*/;
/*!50001 SET @saved_cs_client          = @@character_set_client */;
/*!50001 SET @saved_cs_results         = @@character_set_results */;
/*!50001 SET @saved_col_connection     = @@collation_connection */;
/*!50001 SET character_set_client      = utf8mb4 */;
/*!50001 SET character_set_results     = utf8mb4 */;
/*!50001 SET collation_connection      = utf8mb4_0900_ai_ci */;
/*!50001 CREATE ALGORITHM=UNDEFINED */
/*!50013 DEFINER=`root`@`localhost` SQL SECURITY DEFINER */
/*!50001 VIEW `card_view` AS select `ct`.`card_issuer_id` AS `card_issuer_id`,`ct`.`card_network_id` AS `card_network_id`,`ct`.`id` AS `card_type_id`,`ci`.`short_name` AS `card_issuer_name`,`cn`.`name` AS `card_network_name`,`ct`.`name` AS `card_type_name` from ((`metadata_card_type` `ct` join `metadata_card_issuer` `ci` on((`ct`.`card_issuer_id` = `ci`.`id`))) join `metadata_card_network` `cn` on((`ct`.`card_network_id` = `cn`.`id`))) order by `ct`.`card_issuer_id`,`ct`.`card_network_id` */;
/*!50001 SET character_set_client      = @saved_cs_client */;
/*!50001 SET character_set_results     = @saved_cs_results */;
/*!50001 SET collation_connection      = @saved_col_connection */;

--
-- Final view structure for view `promo_card_view`
--

/*!50001 DROP VIEW IF EXISTS `promo_card_view`*/;
/*!50001 SET @saved_cs_client          = @@character_set_client */;
/*!50001 SET @saved_cs_results         = @@character_set_results */;
/*!50001 SET @saved_col_connection     = @@collation_connection */;
/*!50001 SET character_set_client      = utf8mb4 */;
/*!50001 SET character_set_results     = utf8mb4 */;
/*!50001 SET collation_connection      = utf8mb4_0900_ai_ci */;
/*!50001 CREATE ALGORITHM=UNDEFINED */
/*!50013 DEFINER=`root`@`localhost` SQL SECURITY DEFINER */
/*!50001 VIEW `promo_card_view` AS select `pc`.`id` AS `id`,`pc`.`promo_id` AS `promo_id`,`cv`.`card_type_id` AS `card_type_id`,`cv`.`card_type_name` AS `card_type_name`,`cv`.`card_issuer_id` AS `card_issuer_id`,`cv`.`card_issuer_name` AS `card_issuer_name`,`cv`.`card_network_id` AS `card_network_id`,`cv`.`card_network_name` AS `card_network_name` from (`promo_card` `pc` join `card_view` `cv` on((`cv`.`card_type_id` = `pc`.`card_type_id`))) order by `pc`.`id` */;
/*!50001 SET character_set_client      = @saved_cs_client */;
/*!50001 SET character_set_results     = @saved_cs_results */;
/*!50001 SET collation_connection      = @saved_col_connection */;

--
-- Final view structure for view `promo_info_view`
--

/*!50001 DROP VIEW IF EXISTS `promo_info_view`*/;
/*!50001 SET @saved_cs_client          = @@character_set_client */;
/*!50001 SET @saved_cs_results         = @@character_set_results */;
/*!50001 SET @saved_col_connection     = @@collation_connection */;
/*!50001 SET character_set_client      = utf8mb4 */;
/*!50001 SET character_set_results     = utf8mb4 */;
/*!50001 SET collation_connection      = utf8mb4_0900_ai_ci */;
/*!50001 CREATE ALGORITHM=UNDEFINED */
/*!50013 DEFINER=`root`@`localhost` SQL SECURITY DEFINER */
/*!50001 VIEW `promo_info_view` AS select `p`.`id` AS `id`,`p`.`category_id` AS `category_id`,`c`.`name` AS `category_name`,`p`.`title` AS `title`,`p`.`location` AS `location`,`p`.`logo_path` AS `logo_path`,`p`.`offer` AS `offer`,`p`.`start_date` AS `start_date`,`p`.`end_date` AS `end_date`,`p`.`create_date` AS `create_date`,`p`.`update_date` AS `update_date` from (`promo` `p` join `metadata_category` `c` on((`p`.`category_id` = `c`.`id`))) */;
/*!50001 SET character_set_client      = @saved_cs_client */;
/*!50001 SET character_set_results     = @saved_cs_results */;
/*!50001 SET collation_connection      = @saved_col_connection */;

--
-- Final view structure for view `promo_type_view`
--

/*!50001 DROP VIEW IF EXISTS `promo_type_view`*/;
/*!50001 SET @saved_cs_client          = @@character_set_client */;
/*!50001 SET @saved_cs_results         = @@character_set_results */;
/*!50001 SET @saved_col_connection     = @@collation_connection */;
/*!50001 SET character_set_client      = utf8mb4 */;
/*!50001 SET character_set_results     = utf8mb4 */;
/*!50001 SET collation_connection      = utf8mb4_0900_ai_ci */;
/*!50001 CREATE ALGORITHM=UNDEFINED */
/*!50013 DEFINER=`root`@`localhost` SQL SECURITY DEFINER */
/*!50001 VIEW `promo_type_view` AS select `pt`.`id` AS `id`,`pt`.`promo_id` AS `promo_id`,`pt`.`type_id` AS `promo_type_id`,`mp`.`name` AS `promo_type_name` from (`promo_type` `pt` join `metadata_promo` `mp` on((`pt`.`type_id` = `mp`.`id`))) */;
/*!50001 SET character_set_client      = @saved_cs_client */;
/*!50001 SET character_set_results     = @saved_cs_results */;
/*!50001 SET collation_connection      = @saved_col_connection */;

--
-- Final view structure for view `promo_view`
--

/*!50001 DROP VIEW IF EXISTS `promo_view`*/;
/*!50001 SET @saved_cs_client          = @@character_set_client */;
/*!50001 SET @saved_cs_results         = @@character_set_results */;
/*!50001 SET @saved_col_connection     = @@collation_connection */;
/*!50001 SET character_set_client      = utf8mb4 */;
/*!50001 SET character_set_results     = utf8mb4 */;
/*!50001 SET collation_connection      = utf8mb4_0900_ai_ci */;
/*!50001 CREATE ALGORITHM=UNDEFINED */
/*!50013 DEFINER=`root`@`localhost` SQL SECURITY DEFINER */
/*!50001 VIEW `promo_view` AS select `p`.`id` AS `id`,`ptv`.`promo_id` AS `promo_id`,`ptv`.`promo_type_id` AS `promo_type_id`,`ptv`.`promo_type_name` AS `promo_type_name`,`p`.`category_id` AS `category_id`,`c`.`name` AS `category_name`,`cv`.`card_issuer_id` AS `card_issuer_id`,`cv`.`card_issuer_name` AS `card_issuer_name`,`cv`.`card_network_id` AS `card_network_id`,`cv`.`card_network_name` AS `card_network_name`,`pc`.`card_type_id` AS `card_type_id`,`cv`.`card_type_name` AS `card_type_name`,`p`.`title` AS `title`,`p`.`location` AS `location`,`p`.`logo_path` AS `logo_path`,`p`.`offer` AS `offer`,`p`.`start_date` AS `start_date`,`p`.`end_date` AS `end_date`,`p`.`create_date` AS `create_date`,`p`.`update_date` AS `update_date` from ((((`promo` `p` join `promo_card_view` `pc` on((`p`.`id` = `pc`.`promo_id`))) join `promo_type_view` `ptv` on((`p`.`id` = `ptv`.`promo_id`))) join `metadata_category` `c` on((`p`.`category_id` = `c`.`id`))) join `card_view` `cv` on((`pc`.`card_type_id` = `cv`.`card_type_id`))) */;
/*!50001 SET character_set_client      = @saved_cs_client */;
/*!50001 SET character_set_results     = @saved_cs_results */;
/*!50001 SET collation_connection      = @saved_col_connection */;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2024-09-18 12:33:20
