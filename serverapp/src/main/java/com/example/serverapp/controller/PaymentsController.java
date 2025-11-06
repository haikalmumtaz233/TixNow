package com.example.serverapp.controller;

// import com.example.serverapp.models.Payments;
import com.example.serverapp.service.PaymentsService;
import com.example.serverapp.service.dto.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentsController {

    private final PaymentsService service;

    @GetMapping("/")
    public List<PaymentsDto> getAllPayments() {
        return service.getAll();
    }

    @GetMapping
    public Page<PaymentsDto> list(@RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) Long bookingId) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("payment_id").descending());
        return service.list(pageable, bookingId);
    }

    @GetMapping("/{id}")
    public PaymentsDto get(@PathVariable Long id) {
        return service.get(id);
    }

    @PostMapping
    public ResponseEntity<PaymentsDto> create(@Valid @RequestBody PaymentsCreateRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(req));
    }

    @PutMapping("/{id}")
    public PaymentsDto update(@PathVariable Long id, @Valid @RequestBody PaymentsUpdateRequest req) {
        return service.update(id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
