package com.tixnow.clientApp.web;

/* ===== Imports ===== */
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

/* ===== Controller ===== */
@Controller
public class HomeController {

    /* ===== View Models ===== */
    public record MovieVM(Long id, String posterUrl, String genre) {
    }

    public record HeroItem(String imageUrl) {
    }

    /* ===== Routes ===== */
    @GetMapping({ "/", "/home" })
    public String home(
            Model model,
            @RequestParam(name = "genre", required = false) String genreParam) {
        // Hero banners (static for slicing)
        List<HeroItem> heroItems = List.of(
                new HeroItem("/img/banner-1.png"),
                new HeroItem("/img/banner-2.png"));

        // Movies with genres (static for slicing)
        List<MovieVM> allMovies = List.of(
                new MovieVM(1L, "/img/poster-boss.png", "Comedy"),
                new MovieVM(2L, "/img/poster-jalanpulang.png", "Drama"),
                new MovieVM(3L, "/img/poster-kny.png", "Anime"),
                new MovieVM(4L, "/img/poster-lastchance.png", "Action"),
                new MovieVM(5L, "/img/poster-ranggacinta.png", "Romance"));

        // Genre chips
        List<String> genres = List.of("ALL", "Action", "Anime", "Comedy", "Drama", "Romance");
        String activeGenre = (genreParam == null || genreParam.isBlank()) ? "ALL" : genreParam;

        // Filter by genre when not ALL
        List<MovieVM> filtered = new ArrayList<>();
        if ("ALL".equalsIgnoreCase(activeGenre)) {
            filtered = new ArrayList<>(allMovies);
        } else {
            for (MovieVM m : allMovies) {
                if (m.genre().equalsIgnoreCase(activeGenre))
                    filtered.add(m);
            }
        }

        // For now both sections show the same filtered list
        model.addAttribute("heroItems", heroItems);
        model.addAttribute("genres", genres);
        model.addAttribute("activeGenre", activeGenre);
        model.addAttribute("nowPlaying", filtered);
        model.addAttribute("comingSoon", filtered);

        return "views/home";
    }

    @GetMapping("/tickets")
    public String tickets(Model model) {
        // aktifkan item navbar "Ticket"
        model.addAttribute("activeMenu", "ticket");
        return "views/tickets";
    }

}
