// ===== src/main/java/com/tixnow/clientApp/controller/BookingController.java
package com.tixnow.clientApp.controller;

import com.tixnow.clientApp.dto.BookingPendingDto;
import com.tixnow.clientApp.dto.CreateBookingRequest;
import com.tixnow.clientApp.services.BookingApiService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequiredArgsConstructor
public class BookingController {

        // ===== Fields
        private final BookingApiService bookingApiService;

        // ===== Helpers
        private static List<Long> parseSeatIds(String csv, List<Long> list) {
                if (list != null && !list.isEmpty())
                        return list;
                List<Long> out = new ArrayList<>();
                if (StringUtils.hasText(csv)) {
                        for (String s : csv.split(",")) {
                                String t = s.trim();
                                if (!t.isEmpty())
                                        out.add(Long.parseLong(t));
                        }
                }
                return out;
        }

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

        // ===== Checkout (POST)
        @PostMapping({ "/booking/checkout", "/movie/{movieId}/seats/checkout" })
        public String checkout(@RequestParam("scheduleId") String scheduleIdStr,
                        @RequestParam(value = "seatIds", required = false) List<Long> seatIds,
                        @RequestParam(value = "seatIdsCsv", required = false) String seatIdsCsv,
                        HttpSession session) {

                Long scheduleId = toLongOrNull(scheduleIdStr);
                if (scheduleId == null)
                        return "redirect:/";

                List<Long> finalSeatIds = parseSeatIds(seatIdsCsv, seatIds);
                if (finalSeatIds.isEmpty())
                        return "redirect:/";

                CreateBookingRequest req = new CreateBookingRequest();
                req.setScheduleId(scheduleId);
                req.setSeatIds(finalSeatIds);

                BookingPendingDto booking = bookingApiService.createBooking(req);
                session.setAttribute("LAST_BOOKING", booking);

                return "redirect:/receipt/" + booking.getBookingId();
        }

        // ===== Seat Page Finish Payment Fallback (GET/POST)
        @RequestMapping(value = "/booking/receipt", method = { RequestMethod.GET, RequestMethod.POST })
        public String finishFromSeat(@RequestParam(value = "scheduleId", required = false) String scheduleIdStr,
                        @RequestParam(value = "seatIds", required = false) List<Long> seatIds,
                        @RequestParam(value = "seatIdsCsv", required = false) String seatIdsCsv,
                        HttpSession session) {

                Long scheduleId = toLongOrNull(scheduleIdStr);
                if (scheduleId != null) {
                        List<Long> finalSeatIds = parseSeatIds(seatIdsCsv, seatIds);
                        if (finalSeatIds.isEmpty())
                                return "redirect:/";

                        CreateBookingRequest req = new CreateBookingRequest();
                        req.setScheduleId(scheduleId);
                        req.setSeatIds(finalSeatIds);

                        BookingPendingDto booking = bookingApiService.createBooking(req);
                        session.setAttribute("LAST_BOOKING", booking);
                        return "redirect:/receipt/" + booking.getBookingId();
                }

                BookingPendingDto last = (BookingPendingDto) session.getAttribute("LAST_BOOKING");
                if (last != null) {
                        return "redirect:/receipt/" + last.getBookingId();
                }

                return "redirect:/";
        }

        // ===== Receipt (GET)
        @GetMapping("/receipt/{bookingId}")
        public String receipt(@PathVariable Long bookingId, HttpSession session, Model model) {
                BookingPendingDto last = (BookingPendingDto) session.getAttribute("LAST_BOOKING");
                if (last != null && bookingId.equals(last.getBookingId())) {
                        model.addAttribute("bookingId", last.getBookingId());
                        model.addAttribute("code", last.getCode());
                        model.addAttribute("movieId", last.getMovieId());
                        model.addAttribute("scheduleId", last.getScheduleId());
                        model.addAttribute("seatCodes", last.getSeatCodes());
                        model.addAttribute("total", last.getTotal());
                } else {
                        model.addAttribute("bookingId", bookingId);
                        model.addAttribute("code", "");
                        model.addAttribute("movieId", null);
                        model.addAttribute("scheduleId", null);
                        model.addAttribute("seatCodes", List.of());
                        model.addAttribute("total", BigDecimal.ZERO);
                }
                return "views/receipt";
        }
}
