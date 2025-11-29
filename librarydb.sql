-- phpMyAdmin SQL Dump
-- version 5.1.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Nov 29, 2025 at 12:30 PM
-- Server version: 10.4.22-MariaDB
-- PHP Version: 7.3.33

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `librarydb`
--

-- --------------------------------------------------------

--
-- Table structure for table `books`
--

CREATE TABLE `books` (
  `id` int(11) NOT NULL,
  `title` varchar(200) NOT NULL,
  `author` varchar(150) NOT NULL,
  `isbn` varchar(50) NOT NULL,
  `available` tinyint(1) DEFAULT 1,
  `quantity` int(11) NOT NULL DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Dumping data for table `books`
--

INSERT INTO `books` (`id`, `title`, `author`, `isbn`, `available`, `quantity`) VALUES
(1, ':et us c', 'abc', '1234344', 1, 11),
(4, 'kk', 'kk', '123', 1, 1);

-- --------------------------------------------------------

--
-- Table structure for table `borrow_transactions`
--

CREATE TABLE `borrow_transactions` (
  `id` int(11) NOT NULL,
  `user_id` int(11) NOT NULL,
  `book_id` int(11) NOT NULL,
  `issued_at` datetime NOT NULL,
  `returned_at` datetime DEFAULT NULL,
  `status` enum('ISSUED','RETURNED') NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Dumping data for table `borrow_transactions`
--

INSERT INTO `borrow_transactions` (`id`, `user_id`, `book_id`, `issued_at`, `returned_at`, `status`) VALUES
(1, 1, 1, '2025-11-28 22:33:23', NULL, 'ISSUED'),
(2, 2, 1, '2025-11-28 23:51:49', '2025-11-29 00:21:15', 'RETURNED'),
(3, 2, 1, '2025-11-28 23:52:14', '2025-11-29 00:21:15', 'RETURNED'),
(4, 2, 1, '2025-11-28 23:52:15', '2025-11-29 00:21:14', 'RETURNED'),
(5, 2, 1, '2025-11-28 23:52:16', '2025-11-29 00:21:13', 'RETURNED'),
(6, 2, 1, '2025-11-28 23:52:16', '2025-11-29 00:21:13', 'RETURNED'),
(7, 2, 1, '2025-11-28 23:52:17', '2025-11-29 00:21:12', 'RETURNED'),
(8, 2, 1, '2025-11-28 23:52:17', '2025-11-29 00:21:11', 'RETURNED'),
(9, 2, 1, '2025-11-28 23:52:18', '2025-11-29 00:21:10', 'RETURNED'),
(10, 2, 1, '2025-11-28 23:52:19', '2025-11-29 00:21:05', 'RETURNED'),
(11, 2, 1, '2025-11-28 23:52:19', '2025-11-29 00:21:09', 'RETURNED'),
(12, 2, 4, '2025-11-29 00:22:06', '2025-11-29 00:22:12', 'RETURNED'),
(13, 2, 4, '2025-11-29 16:53:33', '2025-11-29 16:55:23', 'RETURNED'),
(14, 2, 1, '2025-11-29 16:54:00', NULL, 'ISSUED');

-- --------------------------------------------------------

--
-- Table structure for table `users`
--

CREATE TABLE `users` (
  `id` int(11) NOT NULL,
  `full_name` varchar(100) NOT NULL,
  `email` varchar(100) NOT NULL,
  `username` varchar(50) NOT NULL,
  `password` varchar(100) NOT NULL,
  `role` enum('STUDENT','FACULTY','LIBRARIAN') NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Dumping data for table `users`
--

INSERT INTO `users` (`id`, `full_name`, `email`, `username`, `password`, `role`) VALUES
(1, 'Admin User', 'admin@gmail.com', 'admin', 'admin123', 'LIBRARIAN'),
(2, 'ABC', 'abc@gmail.com', 'komal', 'komal', 'STUDENT'),
(3, 'Monika', 'sangralmonika66@gmail.com', 'sangral', 'sangral', 'STUDENT');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `books`
--
ALTER TABLE `books`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `borrow_transactions`
--
ALTER TABLE `borrow_transactions`
  ADD PRIMARY KEY (`id`),
  ADD KEY `fk_user_id` (`user_id`),
  ADD KEY `fk_book_id` (`book_id`);

--
-- Indexes for table `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `username` (`username`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `books`
--
ALTER TABLE `books`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT for table `borrow_transactions`
--
ALTER TABLE `borrow_transactions`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=15;

--
-- AUTO_INCREMENT for table `users`
--
ALTER TABLE `users`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `borrow_transactions`
--
ALTER TABLE `borrow_transactions`
  ADD CONSTRAINT `fk_book_id` FOREIGN KEY (`book_id`) REFERENCES `books` (`id`),
  ADD CONSTRAINT `fk_user_id` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
