package com.example.serverapp.service;

import com.example.serverapp.service.dto.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface StudioService {

    List<StudioDto> getAll();

    Page<StudioDto> list(Pageable pageable);

    StudioDto get(Long id);

    StudioDto create(StudioCreateRequest req);

    StudioDto update(Long id, StudioUpdateRequest req);

    void delete(Long id);
}
