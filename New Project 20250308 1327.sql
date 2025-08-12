-- MySQL Administrator dump 1.4
--
-- ------------------------------------------------------
-- Server version	5.0.17-nt


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8 */;

/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;


--
-- Create schema login
--

CREATE DATABASE /*!32312 IF NOT EXISTS*/ login;
USE login;

--
-- Table structure for table `login`.`addevent`
--

DROP TABLE IF EXISTS `addevent`;
CREATE TABLE `addevent` (
  `eventid` int(11) NOT NULL default '0',
  `eventname` varchar(45) default NULL,
  `eventcharges` int(11) default NULL,
  PRIMARY KEY  (`eventid`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `login`.`addevent`
--

/*!40000 ALTER TABLE `addevent` DISABLE KEYS */;
INSERT INTO `addevent` (`eventid`,`eventname`,`eventcharges`) VALUES 
 (1,'Birthday/Anniversary',15000),
 (2,'Festival Party',5000),
 (3,'Naming Ceremony',18000),
 (4,'Conference',5000);
/*!40000 ALTER TABLE `addevent` ENABLE KEYS */;


--
-- Table structure for table `login`.`addservices`
--

DROP TABLE IF EXISTS `addservices`;
CREATE TABLE `addservices` (
  `serid` int(10) unsigned NOT NULL default '0',
  `service` varchar(45) default NULL,
  `amount` int(10) unsigned default NULL,
  PRIMARY KEY  (`serid`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `login`.`addservices`
--

/*!40000 ALTER TABLE `addservices` DISABLE KEYS */;
INSERT INTO `addservices` (`serid`,`service`,`amount`) VALUES 
 (1,'Smart Security',2500),
 (2,'Smart Core Cleaning Services',2000),
 (3,'Smart Plumbing and Water services',2500),
 (4,'Smart Core Electrical Services',2000),
 (5,'Super Subscription',7000),
 (6,'Super Subscription ',7000);
/*!40000 ALTER TABLE `addservices` ENABLE KEYS */;


--
-- Table structure for table `login`.`admlogin`
--

DROP TABLE IF EXISTS `admlogin`;
CREATE TABLE `admlogin` (
  `admname` varchar(45) default NULL,
  `password` varchar(45) default NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `login`.`admlogin`
--

/*!40000 ALTER TABLE `admlogin` DISABLE KEYS */;
INSERT INTO `admlogin` (`admname`,`password`) VALUES 
 ('shweta9072','shweta9072');
/*!40000 ALTER TABLE `admlogin` ENABLE KEYS */;


--
-- Table structure for table `login`.`bookingevent`
--

DROP TABLE IF EXISTS `bookingevent`;
CREATE TABLE `bookingevent` (
  `bid` int(10) unsigned NOT NULL default '0',
  `bdate` varchar(45) default NULL,
  `rname` varchar(45) default NULL,
  `mob` varchar(45) default NULL,
  `ename` varchar(45) default NULL,
  `echarges` int(10) unsigned default NULL,
  `edate` varchar(45) default NULL,
  `etime` varchar(45) default NULL,
  PRIMARY KEY  (`bid`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `login`.`bookingevent`
--

/*!40000 ALTER TABLE `bookingevent` DISABLE KEYS */;
INSERT INTO `bookingevent` (`bid`,`bdate`,`rname`,`mob`,`ename`,`echarges`,`edate`,`etime`) VALUES 
 (1,'2025-02-25','sanika ','8987654589','Birthday/Anniversary',15000,'2025-02-26','10am-2.00 pm'),
 (2,'2025-02-27','shweta sutar','7030169072 ','Conference',5000,'2025-03-06','12-4'),
 (3,'2025-02-27','Omkar sutar','9876789867','Birthday/Anniversary',15000,'2025-03-12','6-10'),
 (4,'2025-03-05','sanika ','8987654589','Naming Ceremony',18000,'2025-03-06','5-9 ');
/*!40000 ALTER TABLE `bookingevent` ENABLE KEYS */;


--
-- Table structure for table `login`.`commoncharges`
--

DROP TABLE IF EXISTS `commoncharges`;
CREATE TABLE `commoncharges` (
  `srno` int(10) unsigned NOT NULL default '0',
  `month` varchar(45) default NULL,
  `year` varchar(45) default NULL,
  `elecharges` int(10) unsigned default NULL,
  `maincharges` int(10) unsigned default NULL,
  PRIMARY KEY  (`srno`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `login`.`commoncharges`
--

/*!40000 ALTER TABLE `commoncharges` DISABLE KEYS */;
INSERT INTO `commoncharges` (`srno`,`month`,`year`,`elecharges`,`maincharges`) VALUES 
 (1,'january','2025',450,500),
 (2,'february','2025',600,500),
 (3,'march','2025',700,400);
/*!40000 ALTER TABLE `commoncharges` ENABLE KEYS */;


--
-- Table structure for table `login`.`guidance`
--

DROP TABLE IF EXISTS `guidance`;
CREATE TABLE `guidance` (
  `type` varchar(45) NOT NULL default '',
  `name` varchar(45) default NULL,
  `mobno` varchar(45) default NULL,
  `message` varchar(45) default NULL,
  PRIMARY KEY  (`type`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `login`.`guidance`
--

/*!40000 ALTER TABLE `guidance` DISABLE KEYS */;
INSERT INTO `guidance` (`type`,`name`,`mobno`,`message`) VALUES 
 ('Complaints','sanika ','8987654589','Provide 24/7 security'),
 ('Feedback','sanika ','8987654589','Clean Society garden properly.'),
 ('Suggestion','sanika ','8987654589','Adaptive learning systems.');
/*!40000 ALTER TABLE `guidance` ENABLE KEYS */;


--
-- Table structure for table `login`.`otherservices`
--

DROP TABLE IF EXISTS `otherservices`;
CREATE TABLE `otherservices` (
  `sno` int(10) unsigned NOT NULL default '0',
  `servicename` varchar(45) default NULL,
  `pro_name` varchar(45) default NULL,
  `address` varchar(45) default NULL,
  `mob_no` varchar(45) default NULL,
  PRIMARY KEY  (`sno`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `login`.`otherservices`
--

/*!40000 ALTER TABLE `otherservices` DISABLE KEYS */;
INSERT INTO `otherservices` (`sno`,`servicename`,`pro_name`,`address`,`mob_no`) VALUES 
 (1,'Smart Security','Prachi Chavan','Karad','7876565434'),
 (2,'Smart Core Cleaning Services','Manisha Patil','Karad','9876545678'),
 (3,'Smart Plumbing and Water services','Yadnyee Potdar','Karad','9876567875'),
 (4,'Smart Core Electrical Services','Siddhi Gurav','Karad','8987656783'),
 (5,'Smart Security','Sanika Sabale','Karad','7909876789'),
 (6,'Smart Core Cleaning Services','   Shweta Sutar','Karad','7898712346'),
 (7,'Smart Security','Dipak Sutar ','karad','08987654589');
/*!40000 ALTER TABLE `otherservices` ENABLE KEYS */;


--
-- Table structure for table `login`.`paycharges`
--

DROP TABLE IF EXISTS `paycharges`;
CREATE TABLE `paycharges` (
  `payid` int(10) unsigned NOT NULL default '0',
  `date` varchar(45) default NULL,
  `name` varchar(45) default NULL,
  `mobno` varchar(45) default NULL,
  `srno` int(10) unsigned default NULL,
  `month` varchar(45) default NULL,
  `year` varchar(45) default NULL,
  `elecharges` int(10) unsigned default NULL,
  `maincharges` int(10) unsigned default NULL,
  `total` int(10) unsigned default NULL,
  PRIMARY KEY  (`payid`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `login`.`paycharges`
--

/*!40000 ALTER TABLE `paycharges` DISABLE KEYS */;
INSERT INTO `paycharges` (`payid`,`date`,`name`,`mobno`,`srno`,`month`,`year`,`elecharges`,`maincharges`,`total`) VALUES 
 (1,'2025-01-09','sanika ','8987654589',1,'april','2024',550,1000,1550),
 (2,'2025-02-27','Omkar sutar','9876789867',3,'march','2025',700,400,1100);
/*!40000 ALTER TABLE `paycharges` ENABLE KEYS */;


--
-- Table structure for table `login`.`registration`
--

DROP TABLE IF EXISTS `registration`;
CREATE TABLE `registration` (
  `srno` int(10) unsigned NOT NULL default '0',
  `resi_name` varchar(45) default NULL,
  `address` varchar(45) default NULL,
  `mob_no` varchar(45) default NULL,
  `email_id` varchar(45) default NULL,
  `username` varchar(45) default NULL,
  `password` varchar(45) NOT NULL default '',
  PRIMARY KEY  (`srno`,`password`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `login`.`registration`
--

/*!40000 ALTER TABLE `registration` DISABLE KEYS */;
INSERT INTO `registration` (`srno`,`resi_name`,`address`,`mob_no`,`email_id`,`username`,`password`) VALUES 
 (1,'sanika ','karad','8987654589','sanikasable123@gmail.com','sanika123','sanika123'),
 (2,'shweta sutar','Pune ','7030169072 ','sutarshweta9072@gmail.com ','shweta123 ','shweta123 '),
 (3,'Omkar sutar','pune','9876789867','sutaromkar9072@gmail.com','omkar9072','omkar9072');
/*!40000 ALTER TABLE `registration` ENABLE KEYS */;


--
-- Table structure for table `login`.`subscription`
--

DROP TABLE IF EXISTS `subscription`;
CREATE TABLE `subscription` (
  `payno` int(10) unsigned NOT NULL default '0',
  `date` varchar(45) default NULL,
  `rnm` varchar(45) default NULL,
  `service` varchar(45) default NULL,
  `amount` int(10) unsigned default NULL,
  PRIMARY KEY  (`payno`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `login`.`subscription`
--

/*!40000 ALTER TABLE `subscription` DISABLE KEYS */;
INSERT INTO `subscription` (`payno`,`date`,`rnm`,`service`,`amount`) VALUES 
 (1,'2025-02-27','Omkar sutar','Smart Security',2500);
/*!40000 ALTER TABLE `subscription` ENABLE KEYS */;


--
-- Table structure for table `login`.`subscription2`
--

DROP TABLE IF EXISTS `subscription2`;
CREATE TABLE `subscription2` (
  `payno` int(10) unsigned NOT NULL default '0',
  `date` varchar(45) default NULL,
  `rnm` varchar(45) default NULL,
  `service` varchar(45) default NULL,
  `amount` int(10) unsigned default NULL,
  PRIMARY KEY  (`payno`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `login`.`subscription2`
--

/*!40000 ALTER TABLE `subscription2` DISABLE KEYS */;
INSERT INTO `subscription2` (`payno`,`date`,`rnm`,`service`,`amount`) VALUES 
 (2,'2025-02-20','Omkar sutar','Smart Core Cleaning Services',2000);
/*!40000 ALTER TABLE `subscription2` ENABLE KEYS */;


--
-- Table structure for table `login`.`subscription3`
--

DROP TABLE IF EXISTS `subscription3`;
CREATE TABLE `subscription3` (
  `payno` int(10) unsigned NOT NULL default '0',
  `date` varchar(45) default NULL,
  `rnm` varchar(45) default NULL,
  `service` varchar(45) default NULL,
  `amount` int(10) unsigned default NULL,
  PRIMARY KEY  (`payno`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `login`.`subscription3`
--

/*!40000 ALTER TABLE `subscription3` DISABLE KEYS */;
INSERT INTO `subscription3` (`payno`,`date`,`rnm`,`service`,`amount`) VALUES 
 (1,'2025-02-24','sanika ','Smart Plumbing and Water services',2500);
/*!40000 ALTER TABLE `subscription3` ENABLE KEYS */;


--
-- Table structure for table `login`.`subscription4`
--

DROP TABLE IF EXISTS `subscription4`;
CREATE TABLE `subscription4` (
  `payno` int(10) unsigned NOT NULL default '0',
  `date` varchar(45) default NULL,
  `rnm` varchar(45) default NULL,
  `service` varchar(45) default NULL,
  `amount` int(10) unsigned default NULL,
  PRIMARY KEY  (`payno`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `login`.`subscription4`
--

/*!40000 ALTER TABLE `subscription4` DISABLE KEYS */;
INSERT INTO `subscription4` (`payno`,`date`,`rnm`,`service`,`amount`) VALUES 
 (2,'2025-02-28','Omkar sutar','Smart Core Electrical Services',2000);
/*!40000 ALTER TABLE `subscription4` ENABLE KEYS */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
