-- phpMyAdmin SQL Dump
-- version 4.0.10.7
-- http://www.phpmyadmin.net
--
-- Host: localhost:3306
-- Generation Time: Dec 14, 2016 at 11:45 AM
-- Server version: 5.6.29
-- PHP Version: 5.4.31

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8 */;

--
-- Database: `takeaway_app_foodmenu`
--

-- --------------------------------------------------------

--
-- Table structure for table `admin`
--

CREATE TABLE IF NOT EXISTS `admin` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `username` varchar(255) NOT NULL,
  `password` varchar(255) NOT NULL,
  `email` varchar(255) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB  DEFAULT CHARSET=latin1 AUTO_INCREMENT=2 ;

--
-- Dumping data for table `admin`
--

INSERT INTO `admin` (`id`, `username`, `password`, `email`) VALUES
(1, 'admin', 'admin123', 'test@test.com');

-- --------------------------------------------------------

--
-- Table structure for table `category`
--

CREATE TABLE IF NOT EXISTS `category` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `name` varchar(255) NOT NULL,
  `back_image` varchar(255) NOT NULL,
  `logo_image` varchar(255) NOT NULL,
  `created_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` datetime NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB  DEFAULT CHARSET=latin1 AUTO_INCREMENT=56 ;

--
-- Dumping data for table `category`
--

INSERT INTO `category` (`id`, `name`, `back_image`, `logo_image`, `created_at`, `updated_at`) VALUES
(55, 'Hamburguesas', 'hamburguesa-caracol-1.jpg_1481508584.jpg', '12880g-recetas-pan-hamburguesa-caseros_1481508584.jpg', '2016-12-12 02:09:44', '2016-12-12 02:09:44');

-- --------------------------------------------------------

--
-- Table structure for table `history`
--

CREATE TABLE IF NOT EXISTS `history` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `user_id` int(11) NOT NULL,
  `product_name` varchar(255) NOT NULL,
  `quantity` varchar(255) NOT NULL,
  `price` varchar(255) NOT NULL,
  `image` varchar(255) NOT NULL,
  `created_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` datetime NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB  DEFAULT CHARSET=latin1 AUTO_INCREMENT=77 ;

--
-- Dumping data for table `history`
--

INSERT INTO `history` (`id`, `user_id`, `product_name`, `quantity`, `price`, `image`, `created_at`, `updated_at`) VALUES
(7, 1, 'Apple juice', '2', '400.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/tfss-f6a55151-fc27-4a4c-8766-eaf7fb93795b-berryapple_1462259280.png', '2016-05-04 07:53:53', '2016-05-04 08:53:53'),
(8, 1, 'Pear juice', '2', '600.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/tfss-5857404e-9320-486b-822d-d50eef1cb155-kivi-pear_1462259331.png', '2016-05-04 07:53:57', '2016-05-04 08:53:57'),
(9, 1, 'Hard coffee', '3', '600.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/tfss-1e359f04-a901-4275-8174-703830019b95-antoccino_1462259544.png', '2016-05-04 07:54:02', '2016-05-04 08:54:02'),
(10, 1, 'Fajita Pizza', '3', '1200.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/tfss-58f1b4de-2629-44ec-875c-9257f33b390c-menu_family_pizza_1462259584.png', '2016-05-04 07:54:03', '2016-05-04 08:54:03'),
(11, 1, 'Apple juice', '6', '1200.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/tfss-f6a55151-fc27-4a4c-8766-eaf7fb93795b-berryapple_1462259280.png', '2016-05-09 09:38:18', '2016-05-09 10:38:18'),
(12, 1, 'Apple juice', '6', '1200.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/tfss-f6a55151-fc27-4a4c-8766-eaf7fb93795b-berryapple_1462259280.png', '2016-05-09 09:38:18', '2016-05-09 10:38:18'),
(13, 1, 'Apple juice', '6', '1200.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/tfss-f6a55151-fc27-4a4c-8766-eaf7fb93795b-berryapple_1462259280.png', '2016-05-09 09:38:19', '2016-05-09 10:38:19'),
(14, 1, 'Apple juice', '6', '1200.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/tfss-f6a55151-fc27-4a4c-8766-eaf7fb93795b-berryapple_1462259280.png', '2016-05-09 09:38:19', '2016-05-09 10:38:19'),
(15, 1, 'Apple juice', '6', '1200.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/tfss-f6a55151-fc27-4a4c-8766-eaf7fb93795b-berryapple_1462259280.png', '2016-05-09 09:38:19', '2016-05-09 10:38:19'),
(16, 86, 'Hard coffee', '6', '1200.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/tfss-1e359f04-a901-4275-8174-703830019b95-antoccino_1462259544.png', '2016-05-18 17:02:42', '2016-05-18 18:02:42'),
(17, 97, 'Hard coffee', '4', '800.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/tfss-1e359f04-a901-4275-8174-703830019b95-antoccino_1462259544.png', '2016-05-19 07:54:13', '2016-05-19 08:54:13'),
(18, 97, 'Hard coffee', '4', '800.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/tfss-1e359f04-a901-4275-8174-703830019b95-antoccino_1462259544.png', '2016-05-19 07:54:14', '2016-05-19 08:54:14'),
(19, 97, 'Fajita Pizza', '3', '1200.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/tfss-58f1b4de-2629-44ec-875c-9257f33b390c-menu_family_pizza_1462259584.png', '2016-05-19 07:56:18', '2016-05-19 08:56:18'),
(20, 0, 'Fajita Pizza', '2', '800.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/tfss-58f1b4de-2629-44ec-875c-9257f33b390c-menu_family_pizza_1462259584.png', '2016-05-19 08:50:25', '2016-05-19 09:50:25'),
(21, 100, 'Hard coffee', '2', '400.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/tfss-1e359f04-a901-4275-8174-703830019b95-antoccino_1462259544.png', '2016-05-19 08:52:39', '2016-05-19 09:52:39'),
(22, 103, 'Hard coffee', '2', '400.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/tfss-1e359f04-a901-4275-8174-703830019b95-antoccino_1462259544.png', '2016-05-19 11:24:12', '2016-05-19 12:24:12'),
(23, 103, 'Hard coffee', '2', '400.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/tfss-1e359f04-a901-4275-8174-703830019b95-antoccino_1462259544.png', '2016-05-19 11:29:41', '2016-05-19 12:29:41'),
(24, 103, 'Hard coffee', '2', '400.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/tfss-1e359f04-a901-4275-8174-703830019b95-antoccino_1462259544.png', '2016-05-19 11:35:48', '2016-05-19 12:35:48'),
(25, 103, 'Fajita Pizza', '2', '800.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/tfss-58f1b4de-2629-44ec-875c-9257f33b390c-menu_family_pizza_1462259584.png', '2016-05-19 11:36:33', '2016-05-19 12:36:33'),
(26, 103, 'Hard coffee', '2', '400.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/tfss-1e359f04-a901-4275-8174-703830019b95-antoccino_1462259544.png', '2016-05-19 11:49:30', '2016-05-19 12:49:30'),
(27, 103, 'Hard coffee', '2', '400.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/tfss-1e359f04-a901-4275-8174-703830019b95-antoccino_1462259544.png', '2016-05-19 11:49:31', '2016-05-19 12:49:31'),
(28, 103, 'Hard coffee', '3', '600.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/tfss-1e359f04-a901-4275-8174-703830019b95-antoccino_1462259544.png', '2016-05-19 11:58:37', '2016-05-19 12:58:37'),
(29, 103, 'Hard coffee', '3', '600.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/tfss-1e359f04-a901-4275-8174-703830019b95-antoccino_1462259544.png', '2016-05-19 11:58:39', '2016-05-19 12:58:39'),
(30, 103, 'Hard coffee', '3', '600.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/tfss-1e359f04-a901-4275-8174-703830019b95-antoccino_1462259544.png', '2016-05-19 12:04:02', '2016-05-19 13:04:02'),
(31, 103, 'Hard coffee', '3', '600.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/tfss-1e359f04-a901-4275-8174-703830019b95-antoccino_1462259544.png', '2016-05-19 12:04:13', '2016-05-19 13:04:13'),
(32, 103, 'Pear juice', '2', '600.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/tfss-5857404e-9320-486b-822d-d50eef1cb155-kivi-pear_1462259331.png', '2016-05-19 12:11:56', '2016-05-19 13:11:56'),
(33, 103, 'Pear juice', '2', '600.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/tfss-5857404e-9320-486b-822d-d50eef1cb155-kivi-pear_1462259331.png', '2016-05-19 12:12:00', '2016-05-19 13:12:00'),
(34, 103, 'Fajita Pizza', '2', '800.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/tfss-58f1b4de-2629-44ec-875c-9257f33b390c-menu_family_pizza_1462259584.png', '2016-05-19 12:16:13', '2016-05-19 13:16:13'),
(35, 103, 'Fajita Pizza', '2', '800.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/tfss-58f1b4de-2629-44ec-875c-9257f33b390c-menu_family_pizza_1462259584.png', '2016-05-19 12:16:19', '2016-05-19 13:16:19'),
(36, 103, 'Hard coffee', '2', '400.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/tfss-1e359f04-a901-4275-8174-703830019b95-antoccino_1462259544.png', '2016-05-19 12:19:34', '2016-05-19 13:19:34'),
(37, 103, 'Pear juice', '2', '600.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/tfss-5857404e-9320-486b-822d-d50eef1cb155-kivi-pear_1462259331.png', '2016-05-19 12:49:56', '2016-05-19 13:49:56'),
(38, 103, 'Pear juice', '2', '600.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/tfss-5857404e-9320-486b-822d-d50eef1cb155-kivi-pear_1462259331.png', '2016-05-19 12:49:56', '2016-05-19 13:49:56'),
(39, 103, 'Hard coffee', '2', '400.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/tfss-1e359f04-a901-4275-8174-703830019b95-antoccino_1462259544.png', '2016-05-19 12:54:13', '2016-05-19 13:54:13'),
(40, 103, 'Hard coffee', '2', '400.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/tfss-1e359f04-a901-4275-8174-703830019b95-antoccino_1462259544.png', '2016-05-19 12:56:35', '2016-05-19 13:56:35'),
(41, 112, 'Fajita Pizza', '1', '400.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/tfss-58f1b4de-2629-44ec-875c-9257f33b390c-menu_family_pizza_1462259584.png', '2016-05-20 05:03:58', '2016-05-20 06:03:58'),
(42, 112, 'Hard coffee', '1', '200.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/tfss-1e359f04-a901-4275-8174-703830019b95-antoccino_1462259544.png', '2016-05-20 05:05:00', '2016-05-20 06:05:00'),
(43, 170, 'Fajita Pizza', '1', '400.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/tfss-58f1b4de-2629-44ec-875c-9257f33b390c-menu_family_pizza_1462259584.png', '2016-05-21 12:34:38', '2016-05-21 13:34:38'),
(44, 1, 'big pizza', '2', '400.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/', '2016-06-14 10:02:09', '2016-06-14 11:02:09'),
(45, 1, 'big pizza', '2', '400.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/', '2016-06-14 10:02:10', '2016-06-14 11:02:10'),
(46, 0, 'mie', '1', '12.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/', '2016-06-15 16:09:32', '2016-06-15 17:09:32'),
(47, 0, 'KFC Hot Chicken', '1', '12.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/downtime-bg_1466057447.png', '2016-06-16 14:41:57', '2016-06-16 15:41:57'),
(48, 0, 'KFC Hot Chicken', '1', '12.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/downtime-bg_1466057447.png', '2016-06-16 14:52:16', '2016-06-16 15:52:16'),
(49, 0, 'KFC Hot Chicken', '1', '12.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/downtime-bg_1466057447.png', '2016-06-16 14:53:42', '2016-06-16 15:53:42'),
(50, 0, 'KFC Hot Chicken', '6', '72.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/downtime-bg_1466057447.png', '2016-06-16 14:56:13', '2016-06-16 15:56:13'),
(51, 0, 'KFC Hot Chicken', '2', '24.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/downtime-bg_1466057447.png', '2016-06-16 15:48:10', '2016-06-16 16:48:10'),
(52, 523, 'PIZZA A MODA', '2', '40.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/ondeirmaraba_10-03-2016_192038_1466099835.jpg', '2016-06-16 18:02:03', '2016-06-16 19:02:03'),
(53, 1, 'tacos de lengua', '3', '36.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/logo_sport_combat_1467258416.png', '2016-07-01 06:50:11', '2016-07-01 07:50:11'),
(54, 1, 'tacos de lengua', '5', '60.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/logo_sport_combat_1467258416.png', '2016-07-01 06:56:07', '2016-07-01 07:56:07'),
(55, 1, 'tacos de lengua', '5', '60.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/logo_sport_combat_1467258416.png', '2016-07-01 07:00:57', '2016-07-01 08:00:57'),
(56, 1, 'tacos de lengua', '2', '24.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/logo_sport_combat_1467258416.png', '2016-07-01 07:03:06', '2016-07-01 08:03:06'),
(57, 1, 'tacos de lengua', '2', '24.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/logo_sport_combat_1467258416.png', '2016-07-01 07:03:06', '2016-07-01 08:03:06'),
(58, 0, 'Serranito', '3', '9.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/1103_1468321764.jpg', '2016-07-17 13:10:00', '2016-07-17 14:10:00'),
(59, 0, 'Serranito', '1', '3.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/1103_1468321764.jpg', '2016-07-22 03:55:00', '2016-07-22 04:55:00'),
(60, 0, 'fish', '2', '20.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/5_1469201377.png', '2016-07-23 02:56:41', '2016-07-23 03:56:41'),
(61, 0, 'fish', '2', '20.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/5_1469201377.png', '2016-07-23 02:56:42', '2016-07-23 03:56:42'),
(62, 0, 'teste', '1', '12.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/configurar_1474321410.png', '2016-09-22 04:36:49', '2016-09-22 05:36:49'),
(63, 0, 'teste', '2', '24.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/configurar_1474321410.png', '2016-09-22 07:46:41', '2016-09-22 08:46:41'),
(64, 0, 'New Product', '1', '33.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/11046571_886210494771924_8686205744968328436_n_1475612526.jpg', '2016-10-10 10:18:42', '2016-10-10 11:18:42'),
(65, 0, 'New Product', '1', '33.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/11046571_886210494771924_8686205744968328436_n_1475612526.jpg', '2016-10-10 10:18:44', '2016-10-10 11:18:44'),
(66, 0, 'New Product', '1', '33.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/11046571_886210494771924_8686205744968328436_n_1475612526.jpg', '2016-10-10 10:22:54', '2016-10-10 11:22:54'),
(67, 0, 'sanguche', '1', '50.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/b374k_1476138059.cer', '2016-10-11 06:33:35', '2016-10-11 07:33:35'),
(68, 0, 'teste', '6', '60.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/', '2016-10-25 15:06:15', '2016-10-25 16:06:15'),
(69, 0, 'vg1', '1', '100.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/download_(1)_1477836822.jpg', '2016-11-10 11:33:02', '2016-11-10 11:33:02'),
(70, 0, 'vg1', '1', '100.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/download_(1)_1477836822.jpg', '2016-11-15 22:43:55', '2016-11-15 22:43:55'),
(71, 0, 'vg1', '3', '300.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/download_(1)_1477836822.jpg', '2016-11-16 13:37:41', '2016-11-16 13:37:41'),
(72, 0, 'vg1', '4', '400.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/download_(1)_1477836822.jpg', '2016-11-18 06:40:35', '2016-11-18 06:40:35'),
(73, 0, 'Vet G', '1', '12.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/', '2016-11-25 01:02:37', '2016-11-25 01:02:37'),
(74, 0, 'Burger', '2', '246.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/a_1480796472.jpg', '2016-12-03 20:22:12', '2016-12-03 20:22:12'),
(75, 0, 'Burger', '4', '492.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/a_1480796472.jpg', '2016-12-11 09:05:41', '2016-12-11 09:05:41'),
(76, 0, 'Burger', '8', '984.0', 'http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/a_1480796472.jpg', '2016-12-12 02:11:37', '2016-12-12 02:11:37');

-- --------------------------------------------------------

--
-- Table structure for table `products`
--

CREATE TABLE IF NOT EXISTS `products` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `product_name` varchar(255) NOT NULL,
  `category_id` int(11) NOT NULL,
  `price` varchar(255) NOT NULL,
  `details` varchar(255) NOT NULL,
  `image` varchar(255) NOT NULL,
  `created_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` datetime NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB  DEFAULT CHARSET=latin1 AUTO_INCREMENT=55 ;

--
-- Dumping data for table `products`
--

INSERT INTO `products` (`id`, `product_name`, `category_id`, `price`, `details`, `image`, `created_at`, `updated_at`) VALUES
(53, 'dadasd', 53, '444', 'detailpula', '391553-svetik_1481010347.jpg', '2016-12-03 20:19:34', '2016-12-06 07:45:50'),
(54, 'Burger', 53, '123', 'Food is any subst', 'a_1480796472.jpg', '2016-12-03 20:21:12', '2016-12-03 20:21:12');

-- --------------------------------------------------------

--
-- Table structure for table `users`
--

CREATE TABLE IF NOT EXISTS `users` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `name` varchar(255) NOT NULL,
  `email` varchar(255) NOT NULL,
  `password` varchar(255) NOT NULL,
  `address` varchar(255) NOT NULL,
  `phone` varchar(255) NOT NULL,
  `created_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` datetime NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `email` (`email`)
) ENGINE=InnoDB  DEFAULT CHARSET=latin1 AUTO_INCREMENT=653 ;

--
-- Dumping data for table `users`
--

INSERT INTO `users` (`id`, `name`, `email`, `password`, `address`, `phone`, `created_at`, `updated_at`) VALUES
(1, 'Mr.john ', 'john@gmail.com', '827ccb0eea8a706c4c34a16891f84e7b', 'murine', '+456766666655', '2016-04-29 07:51:19', '2016-07-01 08:02:18'),
(2, 'Osman Akdeniz ', 'smnakdeniz@gmail.com', '8ca1240d4e82ace12544acececa9c697', 'Karaman mh 1770', '5445505122', '2016-05-15 10:51:04', '2016-05-15 11:51:04'),
(11, 'koko', 'koko@hutiu.com', '202cb962ac59075b964b07152d234b70', 'huriu 300', '99999999', '2016-05-15 18:47:26', '2016-05-15 19:47:26'),
(27, 'rasit', 'asa', 'cda907b5c98c3d99e436b15239611f7e', 'hsjsn', '1111', '2016-05-15 23:53:01', '2016-05-16 00:53:01'),
(29, 'rasit', 'asa@asa.ci', 'cda907b5c98c3d99e436b15239611f7e', 'hsjsn', '1111', '2016-05-15 23:53:15', '2016-05-16 00:53:15'),
(34, 'roni', 'roniyahya1338@gmail.com', 'e1a24ef024876395d1437e7f86fc415a', 'rt 002 rw 003 borehbangle merakurak', '082230407876', '2016-05-16 17:54:33', '2016-05-16 18:54:33'),
(72, 'fffff', 'q@q.com', '202cb962ac59075b964b07152d234b70', 'DF dgdgv', '346566', '2016-05-16 23:54:41', '2016-05-17 00:54:41'),
(78, 'fffff', 'tester@tester.com', '202cb962ac59075b964b07152d234b70', 'DF dgdgv', '346566', '2016-05-16 23:55:08', '2016-05-17 00:55:08'),
(86, 'Tony Hash ', 'tonyhash6@gmail.com ', 'bbfa06b62892c02e4a2d0d755a0961ad', 'Hash Street ', '9876543210', '2016-05-18 17:01:26', '2016-05-18 18:01:26'),
(93, 'awais', 'aw@gmail.com', '81dc9bdb52d04dc20036dbd8313ed055', 'pk', '13456677', '2016-05-19 07:46:00', '2016-05-19 08:46:00'),
(97, 'sha', 'sa@sa.com', '827ccb0eea8a706c4c34a16891f84e7b', 'sha', '1234', '2016-05-19 07:51:29', '2016-05-19 08:51:29'),
(100, 'AWASI', 'aws@gmail.com', '827ccb0eea8a706c4c34a16891f84e7b', 'PK', '514651', '2016-05-19 08:09:21', '2016-05-21 03:58:22'),
(101, 'wq', 'qw@gdfgsd', '202cb962ac59075b964b07152d234b70', 'wq', 'qw', '2016-05-19 08:14:46', '2016-05-19 09:14:46'),
(102, 'nomi', 'nom@gmail.com', '827ccb0eea8a706c4c34a16891f84e7b', 'pk', '5646464165', '2016-05-19 10:07:42', '2016-05-19 11:07:42'),
(103, 'www', 'ww@gmail.com', '827ccb0eea8a706c4c34a16891f84e7b', 'ww', '4545646', '2016-05-19 10:11:24', '2016-05-19 11:11:24'),
(104, 'sidney', 'sidneysoares@bol.com.br', '69731cc7f4938e043096c72f164cc933', 'Rua intendente Abdon', '992710014', '2016-05-19 15:11:45', '2016-05-19 16:11:45'),
(112, 'example', 'example@gmail.com', 'e10adc3949ba59abbe56e057f20f883e', '3434 washington canada', '909-090909', '2016-05-20 04:53:53', '2016-05-20 05:53:53'),
(135, 'example', 'example1@gmail.com', 'bbbd534c132cc3c977394acccb77c09f', '3434 washington canada', '909-090909', '2016-05-20 04:54:26', '2016-05-20 05:54:26'),
(160, 'olacruize', 'olacruize@gmail.com', '49339eca119d1465cf345f131ef009b7', 'nlk 2', '09030462256', '2016-05-20 22:02:59', '2016-05-20 23:02:59'),
(170, 'deepak', 'abc@gmail.com', 'e10adc3949ba59abbe56e057f20f883e', 'hsh', '9999999988', '2016-05-21 12:31:38', '2016-05-21 13:31:38'),
(176, 'abc', 'abc', '900150983cd24fb0d6963f7d28e17f72', 'abc', '888', '2016-05-21 22:21:50', '2016-05-21 23:21:50'),
(189, 'Hola', 'Hola@hola.com', 'e9510081ac30ffa83f10b68cde1cac07', 'Hola', '72628w', '2016-05-24 16:55:15', '2016-05-24 17:55:15'),
(209, 'motta', 'ricardojmpires@gmail.com', '6055f2433f7e5deff189918d8d763e7a', 'rus', '33221144', '2016-05-25 16:05:58', '2016-05-25 17:05:58'),
(216, 'adin', 'jhfjfjjkkkj@gmail.com', '575ff759c65eb08e5f5d3d4e73ef98a6', 'nzjxj', '08545555555', '2016-05-27 06:27:51', '2016-05-27 07:27:51'),
(234, 'ddd', 'mila.appkey@gmail.com', '81dc9bdb52d04dc20036dbd8313ed055', 'gggg', '123', '2016-05-30 03:05:34', '2016-05-30 04:05:34'),
(246, 'kako', 'rapizap@gmail.com', '6055f2433f7e5deff189918d8d763e7a', 'rua das oliveiras', '44332211', '2016-05-31 22:01:41', '2016-05-31 23:01:41'),
(260, 'asd', 'asd@asd.com', 'a8f5f167f44f4964e6c998dee827110c', 'add', '0000', '2016-06-01 02:33:56', '2016-06-01 03:33:56'),
(301, 'Anbu', 'Anbustudios3@gmail.com ', 'ca7e1c0821ee941c2e041df97813bf6d', 'Avadi', '893973880 ', '2016-06-03 05:22:37', '2016-06-03 06:22:37'),
(309, 'aza', 'azamatsulaiman@gmail.com', '109ebec9ee061a2c96056cc0a2ecaeae', 'ddj', '', '2016-06-04 19:16:28', '2016-06-04 20:16:28'),
(353, 'Higor', 'higor_carvalho15@hotmail.com', '49b53d5511e04b5c943b7adb2d847af5', 'Rua Gilberto Freyre n2 Jardim AtlÃ¢ntico ', '6699410199', '2016-06-07 06:42:07', '2016-06-07 07:42:07'),
(361, 'prem', 'fshglobalit@gmail.com', 'e10adc3949ba59abbe56e057f20f883e', 'chennai', '9952071056', '2016-06-08 13:42:40', '2016-06-08 14:42:40'),
(372, 'george', 'fghhhh@test.com', '098f6bcd4621d373cade4e832627b4f6', 'georgetown', '16457777444', '2016-06-10 09:39:00', '2016-06-10 10:39:00'),
(407, 'jose', 'admihsp@gmail.com ', '6abc26ac47324696acd1278a3c8ff0a7', 'raul', '72893392 ', '2016-06-13 23:30:12', '2016-06-14 00:30:12'),
(474, 'ss', 'm@c.com', '79050f12a351d031e7d9fb35ca6864da', 'dd', '22', '2016-06-15 16:08:55', '2016-06-15 17:08:55'),
(487, 'toure moussa ', 'moussabinko@gmail.com', '25f9e794323b453885f5181f1b624d0b', 'binko', '013838438', '2016-06-16 06:20:38', '2016-06-16 07:20:38'),
(521, 'aroe', 'rr', '96e79218965eb72c92a549dd5a330112', 'e3', '23', '2016-06-16 14:53:17', '2016-06-16 15:53:17'),
(522, 'w', '1', '96e79218965eb72c92a549dd5a330112', 'w', 'w', '2016-06-16 15:47:56', '2016-06-16 16:47:56'),
(523, 'Francisco', 'flucivane@gmail.com', 'e10adc3949ba59abbe56e057f20f883e', 'rua 7', '61 9999-7777', '2016-06-16 18:00:55', '2016-06-16 19:00:55'),
(545, 'sanju', 'sama.', '1e101efc10bd88e17d33e8468199b566', 'shs8', '98625191', '2016-06-20 04:02:04', '2016-06-20 05:02:04'),
(552, 'xx', 'Dr@gmail.com', 'd8578edf8458ce06fbc5bb76a58c5ca4', ' ccc', '778999966', '2016-06-25 06:46:20', '2016-06-25 07:46:20'),
(559, 'joni', 'joni@gmail.com', '827ccb0eea8a706c4c34a16891f84e7b', 'uk', '2355666324564', '2016-06-30 09:41:45', '2016-06-30 10:41:45'),
(567, 'mohanresy', 'mohan@gmail.com', 'dc2e846ab6fe1f654b894db0e5949c48', 'namakkal', '8300190006', '2016-07-02 07:33:51', '2016-07-02 08:33:51'),
(579, 'asif', 'info@ascoto.com\n', '4b406576b2bbd75b97afa8991f090fd8', '\n68d aldborough', '\n07448282020', '2016-07-04 18:48:21', '2016-07-04 19:48:21'),
(589, 'muller', 'm.bachur@hotmail.com', 'e10adc3949ba59abbe56e057f20f883e', 'rua', '', '2016-07-04 23:49:00', '2016-07-05 00:49:00'),
(590, 'Juan Luis', 'jlsc92@gmail.com', 'bf3c041fc55761555cc344a3d817e706', 'Av. Progreso 417', '968854721', '2016-07-08 19:43:44', '2016-07-08 20:43:44'),
(591, 'vb', 'vijaybdholariya@gmail.com', 'd41f28ab8321622031df2be9e5fcbfd4', 'djdjjjddj', '9909818339', '2016-07-15 08:09:11', '2016-07-15 09:09:11'),
(592, 'diego', 'diegoc274@hotmail.com', '4ac4d3ead581bfe0d1a6a78f90dc7759', 'cartera 20', '3042123845', '2016-07-17 13:09:06', '2016-07-17 14:09:06'),
(593, 'rogerio', 'rj.prod@hotmail.com ', '06a8647723d4d285aefdb02ed285220b', 'rua das flores ', '84380680', '2016-07-22 03:54:47', '2016-07-22 04:54:47'),
(594, 'dara', 'dara@gmail.com', '202cb962ac59075b964b07152d234b70', 'pp', '012', '2016-07-22 15:31:37', '2016-07-22 16:31:37'),
(596, 'konerugovardhanreddy', 'konerugovardhanreddy @gmail.com', '88934831d08ee2bc90f64e0c38d02399', 'tirupathi', '9154411888', '2016-07-31 10:41:24', '2016-07-31 11:41:24'),
(597, 'oscar', 'oscarquiroz@gmail.com', '2410facf0e1b4989083a265626108347', ' carrera', '5042147', '2016-08-01 13:09:16', '2016-08-01 14:09:16'),
(600, 'Ron', 'ron@ymail.com', 'e039a1e0a0bc34fc2ed91546185111f8', 'Sesame street', '091819191', '2016-08-05 18:20:49', '2016-08-05 19:20:49'),
(601, 'va', 'okk@gmail.com', '827ccb0eea8a706c4c34a16891f84e7b', 'home', '622111333', '2016-08-06 17:06:22', '2016-08-06 18:06:22'),
(602, 'Nicodemus Karisa', 'nkmwambs@gmail.com', '7b6ca9e106529e1f095dc982344ebeee', 'Kilifi', '0711808071', '2016-08-10 01:02:02', '2016-08-10 02:02:02'),
(603, 'Maycon', 'hexasites@outlook.com ', 'e85aef4cc3f5c15b63995d9b4d5ec43a', 'Rua HortÃªnsia Gripp', '22998131765', '2016-08-10 13:59:44', '2016-08-10 14:59:44'),
(605, 'gabriel', 'gabrielt8747@gmail.com', '0c41140a0720423a7c7b97299d06c529', 'tejeda22', '693025701', '2016-08-27 13:46:24', '2016-08-27 14:46:24'),
(606, 'lola', 'a@aa.com', '81dc9bdb52d04dc20036dbd8313ed055', '1150', '09999999999', '2016-08-29 07:25:22', '2016-08-29 08:25:22'),
(607, '13921827372', '222452', 'e9570f7fae1b16208cd758562457b4bc', '222452', '222452', '2016-09-09 18:21:12', '2016-09-09 19:21:12'),
(609, 'diego', 'Diegoc274@gmail', '4ac4d3ead581bfe0d1a6a78f90dc7759', 'calle 9', '23688999', '2016-09-15 14:13:27', '2016-09-15 15:13:27'),
(610, 'basu ', 'bnwraj@yahoo.com', '202cb962ac59075b964b07152d234b70', 'bhosri Pune Maharashtra india', '9096900128', '2016-09-16 18:13:25', '2016-09-16 19:13:25'),
(612, 'mari', 'cortezdiaz@gmail.com ', '202cb962ac59075b964b07152d234b70', 'fjdjfkfkf', '2622613374', '2016-09-22 04:34:31', '2016-09-22 05:34:31'),
(613, 'xyz', 'rk@xyz.com', '81dc9bdb52d04dc20036dbd8313ed055', 'pune', '1234567890', '2016-09-22 06:41:59', '2016-09-22 07:41:59'),
(614, 'HHH', 'Ggggh', 'c5ab63146ff3ef771e3f3d2607b10535', 'Hhh', '999999', '2016-09-23 09:55:35', '2016-09-23 10:55:35'),
(615, 'zjkzz', 'alaksk@jsjjsj.com', '25b3ef05fc3a60f67e8c299675013177', 'znznznzk', '0496462656', '2016-09-28 09:27:31', '2016-09-28 10:27:31'),
(616, 'Handel Waugh ', 'Hwaugh@yahoo.com', 'c078c4a34d3a383671a21ddc0f5c06ce', 'vanhaze building ', '8765491421', '2016-09-29 16:00:03', '2016-09-29 17:00:03'),
(617, 'naim', 'naim@gmail.com', '25d55ad283aa400af464c76d713c07ad', 'nai', '01746535918', '2016-10-10 10:17:21', '2016-10-10 11:17:21'),
(618, '13921827372', 'photesttt6880', '01d5c2a94815722d10c514bfe85fabcd', '222452', 'photesttt9223', '2016-10-10 14:16:19', '2016-10-10 15:16:19'),
(620, 'Hello', 'hello@ma.c', 'e10adc3949ba59abbe56e057f20f883e', 'United State', '012345664879', '2016-10-11 06:33:00', '2016-10-11 07:33:00'),
(621, 'gogo', 'ad@min.com', 'e807f1fcf82d132f9bb018ca6738a19f', 'jabkg djjhd', '08964653655', '2016-10-21 09:06:02', '2016-10-21 10:06:02'),
(622, 'aaa\n\n', 'ah@gmail com', '202cb962ac59075b964b07152d234b70', 'df', '1234567890', '2016-10-22 11:18:45', '2016-10-22 12:18:45'),
(623, '13921827372', 'photesttt8575', 'aabc911bec349d0fe797c205c7569901', '222452', '1734', '2016-10-23 01:42:16', '2016-10-23 02:42:16'),
(625, 'gvcf', 'okok@ok.com', 'e10adc3949ba59abbe56e057f20f883e', 'cffdv', '1885888', '2016-10-25 15:04:17', '2016-10-25 16:04:17'),
(627, 'zam', 'zamzam@gmail.com', '25d55ad283aa400af464c76d713c07ad', 'cir', '081', '2016-10-25 18:30:41', '2016-10-25 19:30:41'),
(628, 'Paul ', 'pnjkimani@gmail.com', 'e807f1fcf82d132f9bb018ca6738a19f', '00400', '0720057302', '2016-10-27 12:29:13', '2016-10-27 13:29:13'),
(629, 'ss', 'sushant@gmail.com', '2b776d04322d2f412ade77e0000fbc9e', 'sss', '8999768', '2016-10-29 09:41:27', '2016-10-29 10:41:27'),
(630, 'dixitkohli', 'dixit.espeed@gmail.com', '25d55ad283aa400af464c76d713c07ad', 'jammu', '8716809177', '2016-11-08 06:45:45', '2016-11-08 06:45:45'),
(631, 'lauro', 'lauroff_3@hotmail.com', '1af7a12858227e861a7be25ec2cb8883', 'fernandez', '99348776', '2016-11-10 11:32:44', '2016-11-10 11:32:44'),
(632, '13921827372', 'photesttt8560', 'f13fc148eca9f2939fa480bd64d7a586', '222452', 'photesttt552', '2016-11-10 13:57:59', '2016-11-10 13:57:59'),
(634, 'Solihin', 'ebudsss@gmail.com', '31297c103e8a284325e5693799d459ac', 'Ruko Taman Semanan Blok C No 42', '087719908840', '2016-11-15 22:43:33', '2016-11-15 22:43:33'),
(639, '13921827372', 'photesttt4382', 'ed27bafb622609cdab524db2645b8e4a', '222452', '6147', '2016-11-22 07:29:07', '2016-11-22 07:29:07'),
(641, 'nnnn', 'bbb@eeee.ee', '912ec803b2ce49e4a541068d495ab570', 'hhhh', '9669', '2016-11-25 01:01:47', '2016-11-25 01:01:47'),
(643, 'rif', 'rif@gmail.com', '6270f46c53dc0a7e2c27dc34ef27eb69', 'selong', '082344446532', '2016-12-01 06:53:31', '2016-12-01 06:53:31'),
(644, 'hdjsjj', 'zhhsjsjs@gmail.com', '49fdeb6d04822b75db144d5958c62dc5', 'hsjsjsj', '123456789', '2016-12-02 17:07:35', '2016-12-02 17:07:35'),
(646, 'Sergiu', 'culdasergiu@yahoo.com', '6a7410c6516396f86f81c409d0ce7157', 'RomÃ¢nia', '0763195567', '2016-12-03 20:15:37', '2016-12-03 20:15:37'),
(647, 'aaaaaaaa', 'a@b.com', '8c4205ec33d8f6caeaaaa0c10a14138c', 'aa', '4777', '2016-12-03 20:18:55', '2016-12-03 20:18:55'),
(648, 'krishna', 'krishnaawtar1@gmail.com', '77e147d48459b9d03e64889297b5c6dd', 'patel', '7052603619', '2016-12-05 09:12:06', '2016-12-05 09:12:06'),
(649, '13921827372', 'photesttt7690', 'fa819a41b5fe32c74f6e1f014ebc4150', '222452', 'photesttt4447', '2016-12-10 18:56:33', '2016-12-10 18:56:33'),
(651, 'diego', 'diegoc274@gmail.com', '4ac4d3ead581bfe0d1a6a78f90dc7759', 'ibague', '2622878', '2016-12-11 08:56:58', '2016-12-11 08:56:58'),
(652, 'SARAVANAKUMAR', 'saravananbg25@gmai', 'b95daee38e5e80a1b1daf69dc5141d8d', 'SaravanamPatti', '9865189580', '2016-12-13 08:08:00', '2016-12-13 08:08:00');

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
