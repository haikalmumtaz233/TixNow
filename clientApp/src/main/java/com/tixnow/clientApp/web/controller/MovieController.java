package com.tixnow.clientApp.web.controller;

/* ===== Imports ===== */
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/* ===== Controller ===== */
@Controller
public class MovieController {

    /* ===== Routes ===== */
    @GetMapping("/movie/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("movieId", id);
        model.addAttribute("title", "DEMON SLAYER — KIMETSU NO YAIBA: INFINITY CASTLE");
        model.addAttribute("genre", "Animation, Action");
        model.addAttribute("duration", "2 Jam 35 Menit");
        model.addAttribute("director", "Haruo Sotozaki");
        model.addAttribute("age", "D17+");
        model.addAttribute("synopsis",
                "The Demon Slayer Corps are drawn into the Infinity Castle where the final battle against Muzan Kibutsuji begins. "
                        + "Tanjirō, Nezuko, and the Hashira face terrifying Upper Rank demons in a desperate fight.");
        return "views/movie-detail";
    }
}
