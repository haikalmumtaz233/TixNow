package com.tixnow.clientApp.controller;

// ===== Controller (User/Home)

import com.tixnow.clientApp.dto.MovieDto;
import com.tixnow.clientApp.services.MoviesApiService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.*;
import java.util.stream.Collectors;

@Controller
@RequiredArgsConstructor
public class HomeController {

        private final MoviesApiService movieApiService;

        @GetMapping({ "/", "/home" })
        public String home(@RequestParam(name = "genre", required = false, defaultValue = "ALL") String genre,
                        Model model) {
                List<MovieDto> all = movieApiService.findAll();

                Set<String> genreSet = all.stream()
                                .map(MovieDto::getMovieGenre)
                                .filter(Objects::nonNull)
                                .filter(s -> !s.isBlank())
                                .collect(Collectors.toCollection(TreeSet::new));
                List<String> genres = new ArrayList<>();
                genres.add("ALL");
                genres.addAll(genreSet);

                List<MovieDto> filtered = "ALL".equalsIgnoreCase(genre)
                                ? all
                                : all.stream().filter(m -> genre.equalsIgnoreCase(m.getMovieGenre()))
                                                .collect(Collectors.toList());

                List<MovieDto> nowPlaying = filtered.subList(0, Math.min(4, filtered.size()));
                List<MovieDto> comingSoon = filtered.size() > 4 ? filtered.subList(4, filtered.size())
                                : Collections.emptyList();

                model.addAttribute("heroItems", List.of());
                model.addAttribute("genres", genres);
                model.addAttribute("activeGenre", genre);
                model.addAttribute("nowPlaying", nowPlaying);
                model.addAttribute("comingSoon", comingSoon);
                return "views/home";
        }
}
