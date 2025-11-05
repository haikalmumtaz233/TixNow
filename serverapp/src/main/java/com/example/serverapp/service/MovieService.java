package com.example.serverapp.service;

import com.example.serverapp.service.dto.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface MovieService {
    Page<MovieDto> list(Pageable pageable, String q);

    MovieDto get(Long id);

    MovieDto create(MovieCreateRequest req);

    MovieDto update(Long id, MovieUpdateRequest req);

    void delete(Long id);
}
