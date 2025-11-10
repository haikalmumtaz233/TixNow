package com.example.serverapp.repository;

// ===== Repository

import com.example.serverapp.models.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRepository extends JpaRepository<Movie, Long> {
}
