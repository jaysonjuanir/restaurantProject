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
-- Dumping data for table `metadata_card_issuer`
--

LOCK TABLES `metadata_card_issuer` WRITE;
/*!40000 ALTER TABLE `metadata_card_issuer` DISABLE KEYS */;
INSERT INTO `metadata_card_issuer` VALUES (1,'Banco De Oro Unibank','BDO'),(2,'Bank of the Philippine Islands','BPI'),(3,'Metrobank','Metrobank'),(4,'Unionbank','UB'),(7,'Security Bank','Security Bank'),(8,'Rizal Commercial Banking Corporation','RCBC');
/*!40000 ALTER TABLE `metadata_card_issuer` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping data for table `metadata_card_network`
--

LOCK TABLES `metadata_card_network` WRITE;
/*!40000 ALTER TABLE `metadata_card_network` DISABLE KEYS */;
INSERT INTO `metadata_card_network` VALUES (4,'American Express'),(5,'Diners Club'),(1,'JCB'),(2,'Mastercard'),(3,'Visa');
/*!40000 ALTER TABLE `metadata_card_network` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping data for table `metadata_card_type`
--

LOCK TABLES `metadata_card_type` WRITE;
/*!40000 ALTER TABLE `metadata_card_type` DISABLE KEYS */;
INSERT INTO `metadata_card_type` VALUES (1,'Gold',1,3),(2,'Classic',1,3),(3,'Platinum',1,3),(4,'Toyota',3,2),(5,'Blue',2,2),(10,'Gold',1,2),(11,'Gold',1,1),(12,'Gold',1,4),(13,'Gold',1,5),(14,'',1,3),(15,'',1,2),(16,'',1,4),(17,'',1,5);
/*!40000 ALTER TABLE `metadata_card_type` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping data for table `metadata_category`
--

LOCK TABLES `metadata_category` WRITE;
/*!40000 ALTER TABLE `metadata_category` DISABLE KEYS */;
INSERT INTO `metadata_category` VALUES (1,'Dining'),(4,'Others'),(2,'Shopping'),(3,'Travel');
/*!40000 ALTER TABLE `metadata_category` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping data for table `metadata_promo`
--

LOCK TABLES `metadata_promo` WRITE;
/*!40000 ALTER TABLE `metadata_promo` DISABLE KEYS */;
INSERT INTO `metadata_promo` VALUES (3,'Cashback'),(1,'Discount'),(2,'Freebie'),(6,'In-store'),(5,'Online'),(4,'Others');
/*!40000 ALTER TABLE `metadata_promo` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping data for table `promo`
--

LOCK TABLES `promo` WRITE;
/*!40000 ALTER TABLE `promo` DISABLE KEYS */;
INSERT INTO `promo` VALUES (5,1,'50% off','Pizza Hut','50% OFF on total dine-in bill at Pizza Hut','2024-08-15','2024-09-30','/path','2024-09-14 14:45:45','2024-09-14 14:45:45'),(6,1,'Buy 1 Get 1','Ikinari Steak','Buy 1 Get 1 Deals at Ikinari Steak','2024-07-02','2024-09-24','/path','2024-09-14 14:47:49','2024-09-14 14:47:49'),(7,3,'30% off','Movenpick Resort & Spa Boracay','30% OFF at Movenpick Resort & Spa Boracay','2024-08-08','2024-12-13','/path','2024-09-14 14:50:22','2024-09-14 14:50:22'),(8,2,'P500 OFF','Lazada','Up to P500 OFF on Lazada every Payday','2024-08-15','2024-08-30','/path','2024-09-14 14:52:02','2024-09-14 14:52:02'),(9,3,'30% off','Hotel Okura Manila','Up to 30% OFF at Hotel Okura Manila','2024-01-01','2024-12-30','/path','2024-09-14 14:53:15','2024-09-14 14:53:15'),(10,4,'Income Secure Plan','Pioneer','Income Secure Plan by Pioneer',NULL,NULL,'/path','2024-09-14 14:58:59','2024-09-14 14:58:59');
/*!40000 ALTER TABLE `promo` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping data for table `promo_card`
--

LOCK TABLES `promo_card` WRITE;
/*!40000 ALTER TABLE `promo_card` DISABLE KEYS */;
INSERT INTO `promo_card` VALUES (5,5,15,'2024-09-14 15:14:35','2024-09-14 15:14:35'),(6,5,14,'2024-09-14 15:14:35','2024-09-14 15:14:35'),(7,6,16,'2024-09-14 15:14:35','2024-09-14 15:14:35'),(8,6,17,'2024-09-14 15:14:35','2024-09-14 15:14:35'),(9,7,15,'2024-09-14 15:14:35','2024-09-14 15:14:35'),(10,7,14,'2024-09-14 15:14:35','2024-09-14 15:14:35'),(11,7,16,'2024-09-14 15:14:35','2024-09-14 15:14:35'),(12,7,17,'2024-09-14 15:14:35','2024-09-14 15:14:35'),(13,8,11,'2024-09-14 15:14:35','2024-09-14 15:14:35'),(14,8,1,'2024-09-14 15:14:35','2024-09-14 15:14:35'),(15,8,13,'2024-09-14 15:14:35','2024-09-14 15:14:35'),(16,8,12,'2024-09-14 15:14:35','2024-09-14 15:14:35'),(17,9,14,'2024-09-14 15:14:35','2024-09-18 12:32:27'),(18,10,13,'2024-09-14 15:14:35','2024-09-18 12:32:27'),(19,10,14,'2024-09-14 15:14:35','2024-09-18 12:32:27'),(20,10,15,'2024-09-14 15:14:35','2024-09-14 15:14:35');
/*!40000 ALTER TABLE `promo_card` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping data for table `promo_type`
--

LOCK TABLES `promo_type` WRITE;
/*!40000 ALTER TABLE `promo_type` DISABLE KEYS */;
INSERT INTO `promo_type` VALUES (1,5,1,'2024-09-14 18:28:36','2024-09-14 18:28:36'),(2,6,2,'2024-09-14 18:28:36','2024-09-14 18:28:36'),(3,7,1,'2024-09-14 18:28:36','2024-09-14 18:28:36'),(4,8,1,'2024-09-14 18:28:36','2024-09-14 18:28:36'),(5,9,1,'2024-09-14 18:28:36','2024-09-14 18:28:36'),(6,10,4,'2024-09-14 18:28:36','2024-09-14 18:28:36'),(7,5,6,'2024-09-14 18:28:36','2024-09-14 18:28:36'),(8,6,6,'2024-09-14 18:28:36','2024-09-14 18:28:36'),(9,7,6,'2024-09-14 18:28:36','2024-09-14 18:28:36'),(10,8,5,'2024-09-14 18:28:36','2024-09-14 18:28:36'),(11,9,6,'2024-09-14 18:28:36','2024-09-14 18:28:36'),(12,10,5,'2024-09-14 18:28:36','2024-09-14 18:28:36');
/*!40000 ALTER TABLE `promo_type` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping events for database 'wallet'
--

--
-- Dumping routines for database 'wallet'
--
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2024-09-18 12:34:06
