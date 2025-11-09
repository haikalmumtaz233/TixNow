package com.tixnow.clientApp.controller.admin;

// ===== Controller (Admin Movies)

import com.tixnow.clientApp.dto.MovieCreateRequest;
import com.tixnow.clientApp.dto.MovieDto;
import com.tixnow.clientApp.services.MoviesApiService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin/movies")
@RequiredArgsConstructor
public class AdminMovieController {

    private final MoviesApiService movieApiService;

    // @GetMapping
    // public String index(Model model) {
    // List<MovieDto> movies = movieApiService.findAll();
    // model.addAttribute("movies", movies);
    // return "admin/movies/index";
    // }

    // @GetMapping("/create")
    // public String createPage(Model model) {
    // model.addAttribute("form", new MovieCreateRequest());
    // return "admin/movies/create";
    // }

    // @PostMapping
    // public String create(@ModelAttribute("form") MovieCreateRequest form) {
    // movieApiService.create(form);
    // return "redirect:/admin/movies";
    // }

    // @GetMapping("/{id}/edit")
    // public String editPage(@PathVariable Long id, Model model) {
    // MovieDto movie = movieApiService.findById(id);
    // MovieCreateRequest form = new MovieCreateRequest();
    // form.setMovieName(movie.getMovieName());
    // form.setMovieGenre(movie.getMovieGenre());
    // form.setMovieDuration(movie.getMovieDuration());
    // form.setMovieDescription(movie.getMovieDescription());
    // form.setMoviePoster(movie.getMoviePoster());
    // model.addAttribute("form", form);
    // model.addAttribute("movieId", id);
    // return "admin/movies/edit";
    // }

    // @PostMapping("/{id}")
    // public String update(@PathVariable Long id, @ModelAttribute("form")
    // MovieCreateRequest form) {
    // movieApiService.update(id, form);
    // return "redirect:/admin/movies";
    // }

    // @PostMapping("/{id}/delete")
    // public String delete(@PathVariable Long id) {
    // movieApiService.delete(id);
    // return "redirect:/admin/movies";
    // }
}
