-- Charset & engine
SET NAMES utf8mb4;

SET FOREIGN_KEY_CHECKS = 0;

-- Drop in dependency order (tambahkan tabel baru juga)
DROP TABLE IF EXISTS payments;
DROP TABLE IF EXISTS booking_seats;
DROP TABLE IF EXISTS showtime_seats;
DROP TABLE IF EXISTS booking;
DROP TABLE IF EXISTS studio;
DROP TABLE IF EXISTS seats;
DROP TABLE IF EXISTS movie;
DROP TABLE IF EXISTS showtimes;
DROP TABLE IF EXISTS `user`;

-- =========================
-- USERS (session-based auth)
-- =========================
CREATE TABLE `user` (
    user_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_name VARCHAR(100) NOT NULL,
    user_password VARCHAR(200) NOT NULL, -- simpan hash (BCrypt)
    user_email VARCHAR(150) NOT NULL UNIQUE,
    user_role VARCHAR(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- =========================
-- STUDIO (master)
-- =========================
CREATE TABLE studio (
    studio_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    studio_name VARCHAR(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- =========================
-- SEATS (layout per-studio)
-- =========================
CREATE TABLE seats (
    seat_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    studio_id BIGINT NOT NULL,
    col_number INT NOT NULL,          -- nomor kolom/seat number (1..N)
    seat_label VARCHAR(20) NOT NULL,  -- label baris (A..J)
    is_disabled TINYINT(1) NOT NULL DEFAULT 0,
    CONSTRAINT fk_seat_studio
        FOREIGN KEY (studio_id) REFERENCES studio (studio_id),
    CONSTRAINT ux_seat_unique
        UNIQUE (studio_id, seat_label, col_number)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- =========================
-- MOVIE (master)
-- =========================
CREATE TABLE movie (
    movie_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    movie_genre VARCHAR(100),
    movie_duration INT,
    movie_name VARCHAR(200) NOT NULL,
    movie_description TEXT,
    movie_poster VARCHAR(255)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- =========================
-- SHOWTIMES (jadwal tayang)
-- =========================
CREATE TABLE showtimes (
    schedule_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    movie_id BIGINT NOT NULL,
    studio_id BIGINT NOT NULL,
    schedule_date DATE NOT NULL,
    schedule_time TIME NOT NULL,
    price DECIMAL(12, 2) NOT NULL,
    CONSTRAINT fk_showtime_movie
        FOREIGN KEY (movie_id) REFERENCES movie (movie_id),
    CONSTRAINT fk_showtime_studio
        FOREIGN KEY (studio_id) REFERENCES studio (studio_id),
    -- Cegah dua showtime pada jam yang sama di studio yang sama
    CONSTRAINT ux_showtime_unique
        UNIQUE (studio_id, schedule_date, schedule_time)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ===================================================
-- SHOWTIME_SEATS (status kursi per showtime → anti race)
-- ===================================================
CREATE TABLE showtime_seats (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    schedule_id BIGINT NOT NULL,
    seat_id BIGINT NOT NULL,
    status ENUM('AVAILABLE','HOLD','BOOKED','PAID') NOT NULL DEFAULT 'AVAILABLE',
    hold_until DATETIME NULL,
    CONSTRAINT fk_ss_showtime
        FOREIGN KEY (schedule_id) REFERENCES showtimes (schedule_id) ON DELETE CASCADE,
    CONSTRAINT fk_ss_seat
        FOREIGN KEY (seat_id) REFERENCES seats (seat_id),
    CONSTRAINT ux_ss_unique
        UNIQUE (schedule_id, seat_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- =========================
-- BOOKING (header)
-- =========================
CREATE TABLE booking (
    booking_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    id_user BIGINT NOT NULL,
    schedule_id BIGINT NOT NULL,       -- referensi ke showtime (wajib)
    ticket_code VARCHAR(120) NOT NULL UNIQUE,
    book_count INT NOT NULL,
    CONSTRAINT fk_booking_user
        FOREIGN KEY (id_user) REFERENCES `user` (user_id),
    CONSTRAINT fk_booking_showtime
        FOREIGN KEY (schedule_id) REFERENCES showtimes (schedule_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ======================================
-- BOOKING_SEATS (detail kursi per booking)
-- ======================================
CREATE TABLE booking_seats (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    booking_id BIGINT NOT NULL,
    seat_id BIGINT NOT NULL,
    ticket_code VARCHAR(120) NOT NULL UNIQUE,
    price_paid DECIMAL(12,2) NOT NULL,
    CONSTRAINT fk_bs_booking
        FOREIGN KEY (booking_id) REFERENCES booking (booking_id) ON DELETE CASCADE,
    CONSTRAINT fk_bs_seat
        FOREIGN KEY (seat_id) REFERENCES seats (seat_id),
    CONSTRAINT ux_bs_unique
        UNIQUE (booking_id, seat_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- =========================
-- PAYMENTS (1:1 dengan booking)
-- =========================
CREATE TABLE payments (
    payment_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    booking_id BIGINT NOT NULL,
    payment_method VARCHAR(50) NOT NULL,
    payment_amount DECIMAL(12, 2) NOT NULL,
    payment_status VARCHAR(30) NOT NULL, -- PENDING/PAID/FAILED/REFUNDED (mock OK)
    paid_at TIMESTAMP NULL,
    CONSTRAINT fk_payment_booking
        FOREIGN KEY (booking_id) REFERENCES booking (booking_id),
    CONSTRAINT ux_payment_booking UNIQUE (booking_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Indeks tambahan untuk performa
CREATE INDEX ix_showtime_movie_date ON showtimes (movie_id, schedule_date);
CREATE INDEX ix_ss_status ON showtime_seats (schedule_id, status, hold_until);
CREATE INDEX ix_booking_user ON booking (id_user, schedule_id);

SET FOREIGN_KEY_CHECKS = 1;
