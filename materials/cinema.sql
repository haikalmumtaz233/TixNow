-- --------------------------------------------------------
-- Membuat dan Menggunakan Database
-- --------------------------------------------------------

DROP DATABASE IF EXISTS `cinema`;
CREATE DATABASE `cinema` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci;
USE `cinema`;

-- --------------------------------------------------------
-- Struktur Tabel: `user`
-- (Tabel induk, tidak memiliki foreign key)
-- --------------------------------------------------------

CREATE TABLE `user` (
  `user_id` bigint NOT NULL AUTO_INCREMENT,
  `user_name` varchar(100) COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `user_password` varchar(200) COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `user_email` varchar(150) COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `user_role` varchar(50) COLLATE utf8mb4_0900_ai_ci NOT NULL,
  PRIMARY KEY (`user_id`),
  UNIQUE KEY `user_email` (`user_email`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- --------------------------------------------------------
-- Struktur Tabel: `studio`
-- (Tabel induk, tidak memiliki foreign key)
-- --------------------------------------------------------

CREATE TABLE `studio` (
  `studio_id` bigint NOT NULL AUTO_INCREMENT,
  `studio_name` varchar(100) COLLATE utf8mb4_0900_ai_ci NOT NULL,
  PRIMARY KEY (`studio_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- --------------------------------------------------------
-- Struktur Tabel: `movie`
-- (Tabel induk, tidak memiliki foreign key)
-- --------------------------------------------------------

CREATE TABLE `movie` (
  `movie_id` bigint NOT NULL AUTO_INCREMENT,
  `movie_genre` varchar(100) COLLATE utf8mb4_0900_ai_ci DEFAULT NULL,
  `movie_duration` int DEFAULT NULL,
  `movie_name` varchar(200) COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `movie_description` text COLLATE utf8mb4_0900_ai_ci,
  `movie_poster` varchar(255) COLLATE utf8mb4_0900_ai_ci DEFAULT NULL,
  `movie_age_rating` varchar(12) COLLATE utf8mb4_0900_ai_ci NOT NULL DEFAULT 'PG-13',
  `movie_director` varchar(128) COLLATE utf8mb4_0900_ai_ci NOT NULL DEFAULT 'Unknown',
  PRIMARY KEY (`movie_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- --------------------------------------------------------
-- Struktur Tabel: `seats`
-- (Tergantung pada `studio`)
-- --------------------------------------------------------

CREATE TABLE `seats` (
  `seat_id` bigint NOT NULL AUTO_INCREMENT,
  `studio_id` bigint NOT NULL,
  `col_number` int NOT NULL,
  `seat_label` varchar(20) COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `is_disabled` tinyint(1) NOT NULL DEFAULT '0',
  PRIMARY KEY (`seat_id`),
  UNIQUE KEY `ux_seat_unique` (`studio_id`, `seat_label`, `col_number`),
  CONSTRAINT `fk_seats_studio` FOREIGN KEY (`studio_id`) REFERENCES `studio` (`studio_id`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- --------------------------------------------------------
-- Struktur Tabel: `showtimes`
-- (Tergantung pada `movie` dan `studio`)
-- (Catatan: Sesuai ERD, nama tabelnya `showtimes`, tapi PK-nya `schedule_id`)
-- --------------------------------------------------------

CREATE TABLE `showtimes` (
  `schedule_id` bigint NOT NULL AUTO_INCREMENT,
  `movie_id` bigint NOT NULL,
  `studio_id` bigint NOT NULL,
  `schedule_date` date NOT NULL,
  `schedule_time` time NOT NULL,
  `price` decimal(12,2) NOT NULL,
  PRIMARY KEY (`schedule_id`),
  UNIQUE KEY `ux_showtime_unique` (`studio_id`, `schedule_date`, `schedule_time`),
  KEY `ix_showtime_movie_date` (`movie_id`, `schedule_date`),
  CONSTRAINT `fk_showtimes_movie` FOREIGN KEY (`movie_id`) REFERENCES `movie` (`movie_id`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `fk_showtimes_studio` FOREIGN KEY (`studio_id`) REFERENCES `studio` (`studio_id`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- --------------------------------------------------------
-- Struktur Tabel: `booking`
-- (Tergantung pada `user` dan `showtimes`)
-- --------------------------------------------------------

CREATE TABLE `booking` (
  `booking_id` bigint NOT NULL AUTO_INCREMENT,
  `id_user` bigint NOT NULL,
  `schedule_id` bigint NOT NULL,
  `code` varchar(16) COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `total_amount` decimal(12,2) NOT NULL DEFAULT '0.00',
  PRIMARY KEY (`booking_id`),
  UNIQUE KEY `ticket_code` (`code`),
  KEY `ix_booking_user` (`id_user`),
  KEY `fk_booking_showtime` (`schedule_id`),
  CONSTRAINT `fk_booking_user` FOREIGN KEY (`id_user`) REFERENCES `user` (`user_id`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `fk_booking_showtime` FOREIGN KEY (`schedule_id`) REFERENCES `showtimes` (`schedule_id`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- --------------------------------------------------------
-- Struktur Tabel: `booking_seats`
-- (Tergantung pada `booking` dan `seats`)
-- --------------------------------------------------------

CREATE TABLE `booking_seats` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `booking_id` bigint NOT NULL,
  `seat_id` bigint NOT NULL,
  `price_paid` decimal(12,2) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `ux_bs_unique` (`booking_id`, `seat_id`),
  KEY `fk_bs_seat` (`seat_id`),
  CONSTRAINT `fk_bs_booking` FOREIGN KEY (`booking_id`) REFERENCES `booking` (`booking_id`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `fk_bs_seat` FOREIGN KEY (`seat_id`) REFERENCES `seats` (`seat_id`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;