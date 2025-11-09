// ===== Controller
package com.tixnow.clientApp.controller;

import com.tixnow.clientApp.dto.MovieDto;
import com.tixnow.clientApp.services.MoviesApiService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.RestClient;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

@Controller
@RequiredArgsConstructor
public class SeatController {

    private final RestClient restClient;
    private final MoviesApiService moviesApi;

    private String fmtDate(String iso) {
        try {
            LocalDate d = LocalDate.parse(iso);
            return d.format(DateTimeFormatter.ofPattern("dd MMM", new Locale("id", "ID")));
        } catch (Exception e) {
            return "-";
        }
    }

    private String fmtRupiah(BigDecimal v) {
        if (v == null)
            return "-";
        NumberFormat nf = NumberFormat.getInstance(new Locale("id", "ID"));
        nf.setMaximumFractionDigits(0);
        return "Rp " + nf.format(v);
    }

    @GetMapping(value = "/movie/{movieId}/seats", params = "scheduleId")
    public String seatsPage(@PathVariable Long movieId,
            @RequestParam Long scheduleId,
            @RequestParam(required = false) String date,
            @RequestParam(required = false) String time,
            @RequestParam(required = false) String studio,
            @RequestParam(required = false) BigDecimal price,
            Model model,
            HttpSession session) {

        Map<?, ?> seatMap = restClient.get()
                .uri("/api/showtimes/{sid}/seats", scheduleId)
                .retrieve()
                .body(Map.class);

        Long studioId = ((Number) seatMap.get("studioId")).longValue();
        @SuppressWarnings("unchecked")
        List<Map<String, Object>> seats = (List<Map<String, Object>>) seatMap.get("seats");

        SortedSet<String> rows = new TreeSet<>();
        int maxCol = 0;
        Set<String> reserved = new HashSet<>();
        Map<String, Long> labelToId = new HashMap<>();

        for (Map<String, Object> s : seats) {
            String rowLbl = String.valueOf(s.get("seatLabel"));
            int col = ((Number) s.get("colNumber")).intValue();
            rows.add(rowLbl);
            if (col > maxCol)
                maxCol = col;

            String st = String.valueOf(s.get("status"));
            if (!"AVAILABLE".equalsIgnoreCase(st)) {
                reserved.add(rowLbl + col);
            }

            Number idNum = (Number) (s.get("seatId") != null ? s.get("seatId") : s.get("seat_id"));
            if (idNum != null) {
                labelToId.put(rowLbl + col, idNum.longValue());
            }
        }

        MovieDto movie = moviesApi.detail(movieId);

        if (date == null || time == null || price == null) {
            @SuppressWarnings("unchecked")
            List<Map<String, Object>> flat = restClient.get()
                    .uri("/admin/showtimes")
                    .retrieve()
                    .body(List.class);
            if (flat != null) {
                for (Map<String, Object> m : flat) {
                    Number sid = (Number) m.get("scheduleId");
                    if (sid != null && sid.longValue() == scheduleId) {
                        if (date == null)
                            date = String.valueOf(m.get("date"));
                        if (time == null)
                            time = String.valueOf(m.get("time"));
                        if (price == null && m.get("price") != null) {
                            price = new BigDecimal(String.valueOf(m.get("price")));
                        }
                        break;
                    }
                }
            }
        }

        String studioName = (studio != null && !studio.isBlank()) ? studio : ("Studio " + studioId);

        model.addAttribute("movieId", movieId);
        model.addAttribute("scheduleId", scheduleId);
        model.addAttribute("title", movie.getTitle() == null ? "-" : movie.getTitle());
        model.addAttribute("dateStr", date == null ? "-" : fmtDate(date));
        model.addAttribute("timeStr", time == null ? "-" : time);
        model.addAttribute("studio", studioName);
        model.addAttribute("price", price == null ? BigDecimal.ZERO : price);
        model.addAttribute("priceStr", fmtRupiah(price));

        model.addAttribute("rows", new ArrayList<>(rows));
        model.addAttribute("seatsPerRow", maxCol);
        model.addAttribute("reserved", reserved);
        model.addAttribute("labelToId", labelToId);

        model.addAttribute("payments", List.of("Gopay", "OVO", "DANA", "ShopeePay", "LinkAja"));

        session.setAttribute("SELECTED_MOVIE_ID", movieId);
        session.setAttribute("SELECTED_SCHEDULE_ID", scheduleId);
        session.setAttribute("SELECTED_DATE", date);
        session.setAttribute("SELECTED_TIME", time);
        session.setAttribute("SELECTED_STUDIO", studioName);
        session.setAttribute("SELECTED_PRICE", price);

        return "views/seat";
    }
}
