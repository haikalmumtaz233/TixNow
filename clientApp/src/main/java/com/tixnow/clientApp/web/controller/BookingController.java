package com.tixnow.clientApp.web.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.Set;

@Controller
public class BookingController {

    // ===== Pilih Kursi =====
    @GetMapping("/movie/{id}/seats")
    public String seats(@PathVariable Long id, Model model) {
        model.addAttribute("movieId", id);
        model.addAttribute("title", "DEMON SLAYER — INFINITY CASTLE");
        model.addAttribute("brand", "XXI");
        model.addAttribute("studio", "Studio 1 Reguler");
        model.addAttribute("dateStr", "Rabu, 05 Nov");
        model.addAttribute("timeStr", "17:50");
        model.addAttribute("priceStr", "Rp 40.000,-");

        model.addAttribute("rows", List.of("A", "B", "C", "D", "E", "F", "G", "H", "J"));
        model.addAttribute("seatsPerRow", 12);

        model.addAttribute("reserved", Set.of("A3", "B9", "C6", "D11", "E5", "F2", "G8", "H4", "J12"));
        model.addAttribute("preselected", Set.of("A6", "A7"));

        model.addAttribute("payments", List.of("Gopay", "QRIS", "OVO", "DANA", "ShopeePay"));

        return "views/seat";
    }

    // ===== Receipt =====
    @GetMapping("/booking/receipt")
    public String receipt(Model model) {
        model.addAttribute("title", "DEMON SLAYER — INFINITY CASTLE");
        model.addAttribute("dateTime", "06 Nov 2025, 18:00");
        model.addAttribute("studio", "Studio 1 Reguler");
        model.addAttribute("seats", "B4, B7 (2 Kursi)");
        model.addAttribute("total", "Rp 82.000,-");
        model.addAttribute("ticketCode", "ABC-123456");
        return "views/receipt";
    }
}
