-- MySQL dump 10.13  Distrib 8.0.23, for Win64 (x86_64)
--
-- Host: localhost    Database: franchise_management_db
-- ------------------------------------------------------
-- Server version	8.0.23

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
-- Table structure for table `branches`
--

DROP TABLE IF EXISTS `branches`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `branches` (
  `branch_id` bigint NOT NULL AUTO_INCREMENT,
  `name` varchar(100) NOT NULL,
  `franchise_id` bigint NOT NULL,
  PRIMARY KEY (`branch_id`),
  KEY `franchise_id_idx` (`franchise_id`),
  CONSTRAINT `fk_branches_franchises` FOREIGN KEY (`franchise_id`) REFERENCES `franchises` (`franchise_id`)
) ENGINE=InnoDB AUTO_INCREMENT=33 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `branches`
--

LOCK TABLES `branches` WRITE;
/*!40000 ALTER TABLE `branches` DISABLE KEYS */;
INSERT INTO `branches` VALUES (1,'Bogota North Branch',1),(2,'McDonalds Bogota Norte',1),(3,'Burger King Chapinero',2),(4,'Burger King Medellin',2),(5,'Subway Bogota',3),(6,'Subway Cali',3),(7,'KFC Bogota Norte',4),(8,'KFC Medellin Centro',4),(9,'Dominos Pizza Bogota',5),(10,'Dominos Pizza Barranquilla',5),(11,'Pizza Hut Bogota',6),(12,'Pizza Hut Cali',6),(13,'Starbucks Zona T',7),(14,'Starbucks Parque 93',7),(15,'Juan Valdez Bogota Centro',8),(16,'Juan Valdez Medellin',8),(17,'Dunkin Donuts Bogota',9),(18,'Dunkin Donuts Cali',9),(19,'Papa Johns Bogota',10),(20,'Papa Johns Medellin',10),(21,'El Corral Bogota Norte',11),(22,'El Corral Cartagena',11),(23,'Presto Bogota',12),(24,'Presto Bucaramanga',12),(25,'Crepes & Waffles Bogota',13),(26,'Crepes & Waffles Medellin',13),(27,'Frisby Pereira',14),(28,'Frisby Manizales',14),(29,'Kokoriko Bogota',15),(30,'Kokoriko Cali',15),(31,'Bogota Galán',1),(32,'Bogota Fontibón',1);
/*!40000 ALTER TABLE `branches` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `franchises`
--

DROP TABLE IF EXISTS `franchises`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `franchises` (
  `franchise_id` bigint NOT NULL AUTO_INCREMENT,
  `name` varchar(100) NOT NULL,
  PRIMARY KEY (`franchise_id`)
) ENGINE=InnoDB AUTO_INCREMENT=17 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `franchises`
--

LOCK TABLES `franchises` WRITE;
/*!40000 ALTER TABLE `franchises` DISABLE KEYS */;
INSERT INTO `franchises` VALUES (1,'McDonalds Colombia'),(2,'Burger King'),(3,'Subway'),(4,'KFC'),(5,'Dominos Pizza'),(6,'Pizza Hut'),(7,'Starbucks'),(8,'Juan Valdez'),(9,'Dunkin Donuts'),(10,'Papa Johns'),(11,'El Corral'),(12,'Presto'),(13,'Crepes & Waffles'),(14,'Frisby'),(15,'Kokoriko'),(16,'Cali Vea');
/*!40000 ALTER TABLE `franchises` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `products`
--

DROP TABLE IF EXISTS `products`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `products` (
  `product_id` bigint NOT NULL AUTO_INCREMENT,
  `name` varchar(100) NOT NULL,
  `stock` int NOT NULL,
  `branch_id` bigint NOT NULL,
  PRIMARY KEY (`product_id`),
  KEY `branch_id_idx` (`branch_id`),
  CONSTRAINT `fk_products_branches` FOREIGN KEY (`branch_id`) REFERENCES `branches` (`branch_id`),
  CONSTRAINT `chk_products_stock` CHECK ((`stock` >= 0))
) ENGINE=InnoDB AUTO_INCREMENT=91 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `products`
--

LOCK TABLES `products` WRITE;
/*!40000 ALTER TABLE `products` DISABLE KEYS */;
INSERT INTO `products` VALUES (1,'Big Mac',150,1),(2,'McChicken',90,1),(3,'French Fries',200,1),(4,'Quarter Pounder',120,2),(5,'Chicken Nuggets',180,2),(6,'Coca Cola',250,2),(7,'Whopper',180,3),(8,'Chicken Royale',95,3),(9,'Onion Rings',140,3),(10,'Double Whopper',160,4),(11,'French Fries',210,4),(12,'Sprite',300,4),(13,'Italian BMT',130,5),(14,'Turkey Sandwich',85,5),(15,'Cookies',220,5),(16,'Chicken Teriyaki',145,6),(17,'Tuna Sandwich',110,6),(18,'Bottled Water',280,6),(19,'Original Recipe Chicken',170,7),(20,'Hot Wings',240,7),(21,'Mashed Potatoes',115,7),(22,'Chicken Bucket',95,8),(23,'Popcorn Chicken',190,8),(24,'Coleslaw',135,8),(25,'Pepperoni Pizza',160,9),(26,'Hawaiian Pizza',110,9),(27,'Garlic Bread',200,9),(28,'BBQ Chicken Pizza',125,10),(29,'Cheese Pizza',180,10),(30,'Chocolate Lava Cake',90,10),(31,'Supreme Pizza',140,11),(32,'Meat Lovers Pizza',100,11),(33,'Breadsticks',210,11),(34,'Pepperoni Lovers Pizza',175,12),(35,'Chicken Wings',130,12),(36,'Pepsi',260,12),(37,'Caffe Latte',190,13),(38,'Cappuccino',160,13),(39,'Caramel Macchiato',120,13),(40,'Americano',230,14),(41,'Frappuccino',175,14),(42,'Blueberry Muffin',85,14),(43,'Colombian Coffee',250,15),(44,'Cappuccino',170,15),(45,'Chocolate Cake',95,15),(46,'Espresso',210,16),(47,'Cafe Latte',180,16),(48,'Cheese Croissant',120,16),(49,'Glazed Donut',280,17),(50,'Chocolate Donut',190,17),(51,'Coffee',230,17),(52,'Boston Cream Donut',175,18),(53,'Strawberry Donut',145,18),(54,'Iced Coffee',260,18),(55,'Pepperoni Pizza',170,19),(56,'Cheese Pizza',130,19),(57,'Garlic Knots',210,19),(58,'BBQ Chicken Pizza',155,20),(59,'Hawaiian Pizza',115,20),(60,'Cheesesticks',190,20),(61,'Corral Burger',180,21),(62,'Cheeseburger',145,21),(63,'French Fries',240,21),(64,'Double Burger',160,22),(65,'Chicken Burger',120,22),(66,'Milkshake',200,22),(67,'Classic Burger',190,23),(68,'Chicken Sandwich',140,23),(69,'French Fries',260,23),(70,'Double Cheeseburger',175,24),(71,'Hot Dog',130,24),(72,'Coca Cola',290,24),(73,'Chicken Crepe',150,25),(74,'Ham and Cheese Crepe',110,25),(75,'Chocolate Waffle',200,25),(76,'Mushroom Crepe',135,26),(77,'Strawberry Waffle',180,26),(78,'Vanilla Ice Cream',250,26),(79,'Fried Chicken',210,27),(80,'Chicken Wings',160,27),(81,'French Fries',280,27),(82,'Chicken Combo',190,28),(83,'Chicken Nuggets',145,28),(84,'Coleslaw',120,28),(85,'Roasted Chicken',230,29),(86,'Chicken Soup',140,29),(87,'French Fries',270,29),(88,'Grilled Chicken',200,30),(89,'Chicken Rice',175,30),(90,'Coca Cola',300,30);
/*!40000 ALTER TABLE `products` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-12-20  4:07:38
