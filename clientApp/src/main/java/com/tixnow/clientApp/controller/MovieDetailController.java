package com.tixnow.clientApp.controller;

import com.tixnow.clientApp.dto.MovieDto;
import com.tixnow.clientApp.dto.ShowtimeSlotDto;
import com.tixnow.clientApp.dto.ShowtimesByDateDto;
import com.tixnow.clientApp.services.MoviesApiService;
import com.tixnow.clientApp.services.ShowtimesApiService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@Controller
@RequiredArgsConstructor
public class MovieDetailController {

        private final MoviesApiService moviesApi;
        private final ShowtimesApiService showtimesApi;

        @GetMapping("/movie/{id}")
        public String detail(@PathVariable Long id,
                        @RequestParam(value = "date", required = false) String dateStr,
                        Model model) {

                LocalDate today = LocalDate.now();
                LocalDate activeDate = (dateStr == null || dateStr.isBlank())
                                ? today
                                : LocalDate.parse(dateStr, DateTimeFormatter.ISO_DATE);

                MovieDto movie = moviesApi.detail(id);
                List<ShowtimesByDateDto> studios = showtimesApi.byMovieAndDate(id, activeDate);

                List<ShowtimeSlotDto> allSlots = studios.stream()
                                .flatMap(s -> Optional.ofNullable(s.getSlots()).orElse(Collections.emptyList())
                                                .stream())
                                .collect(Collectors.toList());

                // Display text
                String title = orDash(movie.getTitle());
                String genre = orDash(movie.getGenre());
                String director = orDash(movie.getDirector());
                String age = orDash(movie.getAgeRating());
                String synopsis = orDash(movie.getSynopsis());
                String durationText = formatDuration(movie.getDuration());

                // Poster
                String imgUrl;
                if (movie.getPosterUrl() == null || movie.getPosterUrl().isBlank()) {
                        imgUrl = "/img/poster-kny.png";
                } else if (movie.getPosterUrl().startsWith("http") || movie.getPosterUrl().startsWith("/img")) {
                        imgUrl = movie.getPosterUrl();
                } else {
                        imgUrl = "/img/" + movie.getPosterUrl();
                }

                // Date chips: SELALU mulai dari hari ini (7 hari)
                DateTimeFormatter dateFmt = DateTimeFormatter.ofPattern("dd MMM", new Locale("id", "ID"));
                List<Map<String, Object>> dateChips = IntStream.range(0, 7)
                                .mapToObj(i -> {
                                        LocalDate d = today.plusDays(i);
                                        Map<String, Object> m = new HashMap<>();
                                        m.put("labelDate", d.format(dateFmt));
                                        m.put("labelDay", i == 0 ? "HARI INI" : dayId(d.getDayOfWeek()));
                                        m.put("date", d.toString());
                                        m.put("active", d.equals(activeDate));
                                        return m;
                                })
                                .collect(Collectors.toList());

                model.addAttribute("movie", movie);
                model.addAttribute("activeDate", activeDate);
                model.addAttribute("showtimes", studios);
                model.addAttribute("title", title);
                model.addAttribute("genre", genre);
                model.addAttribute("director", director);
                model.addAttribute("age", age);
                model.addAttribute("synopsis", synopsis);
                model.addAttribute("durationText", durationText);
                model.addAttribute("imgUrl", imgUrl);
                model.addAttribute("dateChips", dateChips);

                return "views/movie-detail";
        }

        private String orDash(String v) {
                return (v == null || v.isBlank()) ? "-" : v;
        }

        private String formatDuration(Integer minutes) {
                if (minutes == null)
                        return "-";
                int h = minutes / 60;
                int m = minutes % 60;
                if (h <= 0)
                        return m + " Menit";
                if (m == 0)
                        return h + " Jam";
                return h + " Jam " + m + " Menit";
        }

        private String dayId(DayOfWeek d) {
                switch (d) {
                        case MONDAY:
                                return "SEN";
                        case TUESDAY:
                                return "SEL";
                        case WEDNESDAY:
                                return "RAB";
                        case THURSDAY:
                                return "KAM";
                        case FRIDAY:
                                return "JUM";
                        case SATURDAY:
                                return "SAB";
                        default:
                                return "MIN";
                }
        }
}
