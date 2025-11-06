-- Charset & engine
SET NAMES utf8mb4;

SET FOREIGN_KEY_CHECKS = 0;

DROP TABLE IF EXISTS payments;

DROP TABLE IF EXISTS booking;

DROP TABLE IF EXISTS studio;

DROP TABLE IF EXISTS seats;

DROP TABLE IF EXISTS movie;

DROP TABLE IF EXISTS showtimes;

DROP TABLE IF EXISTS user;

CREATE TABLE user (
    user_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_name VARCHAR(100) NOT NULL,
    user_password VARCHAR(200) NOT NULL,
    user_email VARCHAR(150) NOT NULL UNIQUE,
    user_role VARCHAR(50) NOT NULL
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

CREATE TABLE showtimes (
    schedule_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    schedule_date DATE NOT NULL,
    schedule_time TIME NOT NULL,
    price DECIMAL(12, 2) NOT NULL
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

CREATE TABLE movie (
    movie_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    schedule_id BIGINT NOT NULL,
    movie_genre VARCHAR(100),
    movie_duration INT,
    movie_name VARCHAR(200) NOT NULL,
    movie_description TEXT,
    movie_poster VARCHAR(255),
    CONSTRAINT fk_movie_schedule FOREIGN KEY (schedule_id) REFERENCES showtimes (schedule_id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

CREATE TABLE seats (
    seat_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    col_number INT NOT NULL,
    seat_label VARCHAR(20) NOT NULL,
    seat_status VARCHAR(30) NOT NULL
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

CREATE TABLE studio (
    studio_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    seat_id BIGINT NOT NULL,
    studio_name VARCHAR(100) NOT NULL,
    CONSTRAINT fk_studio_seat FOREIGN KEY (seat_id) REFERENCES seats (seat_id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

CREATE TABLE booking (
    booking_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    id_user BIGINT NOT NULL,
    id_movie BIGINT NOT NULL,
    studio_id BIGINT NOT NULL,
    ticket_code VARCHAR(120) NOT NULL UNIQUE,
    book_count INT NOT NULL,
    CONSTRAINT fk_booking_user FOREIGN KEY (id_user) REFERENCES user (user_id),
    CONSTRAINT fk_booking_movie FOREIGN KEY (id_movie) REFERENCES movie (movie_id),
    CONSTRAINT fk_booking_studio FOREIGN KEY (studio_id) REFERENCES studio (studio_id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

CREATE TABLE payments (
    payment_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    booking_id BIGINT NOT NULL,
    payment_method VARCHAR(50) NOT NULL,
    payment_amount DECIMAL(12, 2) NOT NULL,
    payment_status VARCHAR(30) NOT NULL,
    paid_at TIMESTAMP NULL,
    CONSTRAINT fk_payment_booking FOREIGN KEY (booking_id) REFERENCES booking (booking_id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;