package com.tixnow.clientApp.controller;

import com.tixnow.clientApp.dto.BookingPendingDto;
import com.tixnow.clientApp.dto.CreateBookingRequest;
import com.tixnow.clientApp.services.BookingApiService;
import com.tixnow.clientApp.services.MoviesApiService;
import com.tixnow.clientApp.services.ShowtimesApiService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

@Controller
@RequiredArgsConstructor
public class BookingController {

        private final BookingApiService bookingApiService;
        private final MoviesApiService moviesApi;
        private final ShowtimesApiService showtimesApi;

        private static Long toLongOrNull(String value) {
                if (!StringUtils.hasText(value))
                        return null;
                String v = value.trim();
                if ("null".equalsIgnoreCase(v) || "undefined".equalsIgnoreCase(v))
                        return null;
                try {
                        return Long.valueOf(v);
                } catch (NumberFormatException ex) {
                        return null;
                }
        }

        private static List<Long> parseCsvToLongs(String csv) {
                List<Long> out = new ArrayList<>();
                if (!StringUtils.hasText(csv))
                        return out;
                String[] parts = csv.split("[,;\\s]+");
                for (String p : parts) {
                        String t = p.trim();
                        if (t.isEmpty())
                                continue;
                        try {
                                out.add(Long.valueOf(t));
                        } catch (NumberFormatException ignored) {
                        }
                }
                return out;
        }

        private static List<Long> extractSeatIds(HttpServletRequest request, List<Long> seatIdsParam,
                        String seatIdsCsvParam) {
                if (seatIdsParam != null && !seatIdsParam.isEmpty())
                        return seatIdsParam;
                if (StringUtils.hasText(seatIdsCsvParam))
                        return parseCsvToLongs(seatIdsCsvParam);
                List<Long> out = new ArrayList<>();
                Map<String, String[]> map = request.getParameterMap();
                String[] candidates = new String[] { "seat_ids", "selectedSeatIds", "selected_ids", "selected", "seats",
                                "ids" };
                for (String key : candidates) {
                        if (map.containsKey(key)) {
                                for (String v : map.get(key))
                                        out.addAll(parseCsvToLongs(v));
                        }
                }
                return out;
        }

        private static String fmtMoney(BigDecimal v) {
                if (v == null)
                        return "-";
                NumberFormat nf = NumberFormat.getInstance(new Locale("id", "ID"));
                nf.setMaximumFractionDigits(0);
                return "Rp " + nf.format(v) + ",-";
        }

        private static String joinSeats(List<String> seats) {
                if (seats == null || seats.isEmpty())
                        return "-";
                String list = String.join(", ", seats);
                return list + " (" + seats.size() + " Kursi)";
        }

        private static String fmtDateTime(String dateIso, String timeStr) {
                try {
                        LocalDate d = LocalDate.parse(dateIso);
                        LocalTime t = LocalTime.parse(timeStr);
                        String dText = d.format(DateTimeFormatter.ofPattern("dd MMM yyyy", new Locale("id", "ID")));
                        String tText = t.format(DateTimeFormatter.ofPattern("HH.mm"));
                        return dText + ", " + tText + " WIB";
                } catch (Exception e) {
                        return "-";
                }
        }

        @PostMapping({ "/booking/checkout", "/movie/{movieId}/seats/checkout" })
        public String checkout(@RequestParam(value = "scheduleId", required = false) String scheduleIdStr,
                        @RequestParam(value = "seatIds", required = false) List<Long> seatIds,
                        @RequestParam(value = "seatIdsCsv", required = false) String seatIdsCsv,
                        HttpServletRequest request,
                        HttpSession session) {

                Long scheduleId = toLongOrNull(scheduleIdStr);
                if (scheduleId == null) {
                        Object s = session.getAttribute("ACTIVE_SCHEDULE");
                        if (s instanceof Long l)
                                scheduleId = l;
                }
                if (scheduleId == null)
                        return "redirect:/";

                List<Long> finalSeatIds = extractSeatIds(request, seatIds, seatIdsCsv);
                if (finalSeatIds.isEmpty())
                        return "redirect:/";

                CreateBookingRequest req = new CreateBookingRequest();
                req.setScheduleId(scheduleId);
                req.setSeatIds(finalSeatIds);

                BookingPendingDto booking = bookingApiService.createBooking(req, session);
                session.setAttribute("LAST_BOOKING", booking);

                return "redirect:/receipt/" + booking.getBookingId();
        }

        @RequestMapping(value = "/booking/receipt", method = { RequestMethod.GET, RequestMethod.POST })
        public String finishFromSeat(@RequestParam(value = "scheduleId", required = false) String scheduleIdStr,
                        @RequestParam(value = "seatIds", required = false) List<Long> seatIds,
                        @RequestParam(value = "seatIdsCsv", required = false) String seatIdsCsv,
                        HttpServletRequest request,
                        HttpSession session) {

                Long scheduleId = toLongOrNull(scheduleIdStr);
                if (scheduleId == null) {
                        Object s = session.getAttribute("ACTIVE_SCHEDULE");
                        if (s instanceof Long l)
                                scheduleId = l;
                }
                if (scheduleId == null)
                        return "redirect:/";

                List<Long> finalSeatIds = extractSeatIds(request, seatIds, seatIdsCsv);
                if (finalSeatIds.isEmpty())
                        return "redirect:/";

                CreateBookingRequest req = new CreateBookingRequest();
                req.setScheduleId(scheduleId);
                req.setSeatIds(finalSeatIds);

                BookingPendingDto booking = bookingApiService.createBooking(req, session);
                session.setAttribute("LAST_BOOKING", booking);
                return "redirect:/receipt/" + booking.getBookingId();
        }

        @GetMapping("/receipt/{bookingId}")
        public String receipt(@PathVariable Long bookingId, HttpSession session, Model model) {

                // 1) Coba ambil langsung dari /api/bookings/me (skenario dibuka dari halaman
                // Tickets)
                try {
                        List<Map<String, Object>> rows = bookingApiService.listMine(session);
                        if (rows != null) {
                                for (Map<String, Object> r : rows) {
                                        if (String.valueOf(r.get("bookingId")).equals(String.valueOf(bookingId))) {
                                                String code = String.valueOf(r.getOrDefault("code", "-"));
                                                String title = String.valueOf(r.getOrDefault("title", "-"));
                                                String dateIso = String.valueOf(r.getOrDefault("scheduleDate", ""));
                                                String timeStr = String.valueOf(r.getOrDefault("scheduleTime", ""));
                                                String studio = String.valueOf(r.getOrDefault("studioName", "-"));

                                                String rawSeats = r.get("seatCodes") == null ? ""
                                                                : String.valueOf(r.get("seatCodes"));
                                                List<String> seatList = new ArrayList<>();
                                                if (!rawSeats.isBlank()) {
                                                        for (String s : rawSeats.split(",")) {
                                                                String t = s.trim();
                                                                if (!t.isEmpty())
                                                                        seatList.add(t);
                                                        }
                                                }
                                                String seats = joinSeats(seatList);

                                                BigDecimal total = BigDecimal.ZERO;
                                                try {
                                                        total = new BigDecimal(String.valueOf(r.get("total")));
                                                } catch (Exception ignored) {
                                                }

                                                model.addAttribute("bookingId", bookingId);
                                                model.addAttribute("ticketCode", code);
                                                model.addAttribute("code", code);
                                                model.addAttribute("title", title);
                                                model.addAttribute("datetime", fmtDateTime(dateIso, timeStr));
                                                model.addAttribute("studio", studio);
                                                model.addAttribute("seats", seats);
                                                model.addAttribute("total", fmtMoney(total));

                                                return "views/receipt";
                                        }
                                }
                        }
                } catch (Exception ignored) {
                        // fallback ke alur lama
                }

                // 2) Fallback: alur selesai checkout (pakai LAST_BOOKING + SELECTED_*)
                BookingPendingDto last = (BookingPendingDto) session.getAttribute("LAST_BOOKING");

                Long movieId = null;
                Long scheduleId = null;
                String code = "";
                List<String> seatCodes = List.of();
                BigDecimal total = BigDecimal.ZERO;

                if (last != null && bookingId.equals(last.getBookingId())) {
                        code = Optional.ofNullable(last.getCode()).orElse("");
                        movieId = last.getMovieId();
                        scheduleId = last.getScheduleId();
                        seatCodes = Optional.ofNullable(last.getSeatCodes()).orElse(List.of());
                        total = Optional.ofNullable(last.getTotal()).orElse(BigDecimal.ZERO);
                }

                if (movieId == null) {
                        Object mv = session.getAttribute("SELECTED_MOVIE_ID");
                        if (mv instanceof Long l)
                                movieId = l;
                }
                if (scheduleId == null) {
                        Object sc = session.getAttribute("SELECTED_SCHEDULE_ID");
                        if (sc instanceof Long l)
                                scheduleId = l;
                }

                String title = "-";
                try {
                        title = Optional.ofNullable(moviesApi.detail(movieId).getTitle()).orElse("-");
                } catch (Exception ignored) {
                }

                String dateIso = Optional.ofNullable((String) session.getAttribute("SELECTED_DATE")).orElse(null);
                String timeStr = Optional.ofNullable((String) session.getAttribute("SELECTED_TIME")).orElse(null);
                String studio = Optional.ofNullable((String) session.getAttribute("SELECTED_STUDIO")).orElse(null);

                if (dateIso == null || timeStr == null || studio == null) {
                        try {
                                List<Map<String, Object>> flat = showtimesApi.listAllFlat();
                                for (Map<String, Object> m : flat) {
                                        Number sid = (Number) m.get("scheduleId");
                                        if (sid != null && scheduleId != null && sid.longValue() == scheduleId) {
                                                if (dateIso == null)
                                                        dateIso = String.valueOf(m.get("date"));
                                                if (timeStr == null)
                                                        timeStr = String.valueOf(m.get("time"));
                                                if (studio == null) {
                                                        Object nm = m.get("studioName");
                                                        studio = nm != null ? String.valueOf(nm)
                                                                        : ("Studio " + String
                                                                                        .valueOf(m.get("studioId")));
                                                }
                                                break;
                                        }
                                }
                        } catch (Exception ignored) {
                        }
                }

                String datetime = fmtDateTime(dateIso, timeStr);
                String seats = joinSeats(seatCodes);
                String totalText = fmtMoney(total);

                model.addAttribute("bookingId", bookingId);
                model.addAttribute("ticketCode", code);
                model.addAttribute("code", code);
                model.addAttribute("title", title);
                model.addAttribute("datetime", datetime);
                model.addAttribute("studio", studio == null ? "-" : studio);
                model.addAttribute("seats", seats);
                model.addAttribute("total", totalText);

                return "views/receipt";
        }
}
