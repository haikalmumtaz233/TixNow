// ===== src/main/java/com/tixnow/clientApp/controller/BookingController.java
package com.tixnow.clientApp.controller;

import com.tixnow.clientApp.dto.BookingPendingDto;
import com.tixnow.clientApp.dto.CreateBookingRequest;
import com.tixnow.clientApp.services.BookingApiService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.*;

@Controller
@RequiredArgsConstructor
public class BookingController {

        private final BookingApiService bookingApiService;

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

        private static List<Long> extractSeatIds(HttpServletRequest request,
                        List<Long> seatIdsParam,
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
