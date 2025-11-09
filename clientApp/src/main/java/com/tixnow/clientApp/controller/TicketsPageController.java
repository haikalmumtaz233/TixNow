package com.tixnow.clientApp.controller;

import com.tixnow.clientApp.dto.TicketView;
import com.tixnow.clientApp.services.BookingApiService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;

@Controller
public class TicketsPageController {

    private final BookingApiService bookingApiService;

    public TicketsPageController(BookingApiService bookingApiService) {
        this.bookingApiService = bookingApiService;
    }

    @GetMapping("/tickets")
    public String page(Model model, HttpSession session) {
        List<Map<String, Object>> rows = bookingApiService.listMine(session);
        List<TicketView> upcoming = new ArrayList<>();
        List<TicketView> history = new ArrayList<>();
        Locale id = Locale.forLanguageTag("id-ID");
        DateTimeFormatter iso = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");
        DateTimeFormatter label = DateTimeFormatter.ofPattern("dd MMM yyyy, HH.mm", id);
        for (Map<String, Object> r : rows) {
            String date = String.valueOf(r.get("scheduleDate"));
            String time = String.valueOf(r.get("scheduleTime"));
            LocalDateTime start = LocalDateTime.of(LocalDate.parse(date), LocalTime.parse(time));
            String poster = r.get("poster") != null ? String.valueOf(r.get("poster")) : "/img/poster-boss.png";
            String seats = r.get("seatCodes") != null ? String.valueOf(r.get("seatCodes")) : "-";
            int seatCount = seats.equals("-") ? 0 : seats.split(",").length;
            String priceStr = "Rp "
                    + String.format(id, "%,.0f", Double.parseDouble(String.valueOf(r.get("total")))).replace(',', '.')
                    + ",-";
            TicketView tv = TicketView.builder()
                    .bookingId(Long.valueOf(String.valueOf(r.get("bookingId"))))
                    .code(String.valueOf(r.get("code")))
                    .movieId(Long.valueOf(String.valueOf(r.get("movieId"))))
                    .title(String.valueOf(r.get("title")))
                    .poster(poster)
                    .studioName(String.valueOf(r.get("studioName")))
                    .startIso(start.format(iso))
                    .datetimeLabel(start.format(label) + " WIB")
                    .seatCount(seatCount)
                    .seats(seats)
                    .priceStr(priceStr)
                    .status(start.isAfter(LocalDateTime.now()) ? "active" : "used")
                    .cinema(String.valueOf(r.get("studioName")))
                    .age("SU")
                    .build();
            if ("active".equals(tv.getStatus()))
                upcoming.add(tv);
            else
                history.add(tv);
        }
        model.addAttribute("upcoming", upcoming);
        model.addAttribute("history", history);
        return "views/tickets";
    }
}
