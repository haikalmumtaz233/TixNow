package com.example.serverapp.repository;

import com.example.serverapp.models.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SeatsRepository extends JpaRepository<Seats, Long> {
}