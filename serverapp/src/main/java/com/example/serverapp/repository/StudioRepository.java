package com.example.serverapp.repository;

// ===== Repository

import com.example.serverapp.models.Studio;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudioRepository extends JpaRepository<Studio, Long> {
}
