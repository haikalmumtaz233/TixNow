// package com.tixnow.clientApp.controller.admin;

// import com.tixnow.clientApp.dto.MovieDto;
// import com.tixnow.clientApp.dto.StudioDto;
// import com.tixnow.clientApp.services.*;
// import jakarta.servlet.http.HttpSession;
// import lombok.RequiredArgsConstructor;
// import org.springframework.stereotype.Controller;
// import org.springframework.ui.Model;
// import org.springframework.web.bind.annotation.*;

// import java.util.Collections;
// import java.util.List;
// import java.util.Map;

// @Controller
// @RequiredArgsConstructor
// @RequestMapping("/dashboard")
// public class AdminPageController {

// private final BookingApiService bookingApi;
// private final MoviesApiService moviesApi;
// private final StudioApiService studioApi;
// private final SeatsApiService seatsApi;
// private final ShowtimesApiService showtimesApi;
// private final UsersApiService usersApi;

// @GetMapping
// public String index(Model model) {
// model.addAttribute("title", "TixNow — Admin");
// return "index-dashboard :: layout";
// }

// @GetMapping("/{section}/content")
// public String content(@PathVariable String section, Model model, HttpSession
// session) {
// model.addAttribute("section", section);
// switch (section) {
// case "bookings" -> {
// List<Map<String, Object>> rows = Collections.emptyList();
// boolean err = false;
// try {
// rows = bookingApi.listAllAdmin(session);
// } catch (Exception e) {
// err = true;
// }
// model.addAttribute("rows", rows);
// model.addAttribute("loadError", err);
// return "dashboard/bookings :: content";
// }
// case "users" -> {
// List<Map<String, Object>> rows = Collections.emptyList();
// boolean err = false;
// try {
// rows = usersApi.listAll();
// } catch (Exception e) {
// err = true;
// }
// model.addAttribute("rows", rows);
// model.addAttribute("loadError", err);
// return "dashboard/users :: content";
// }
// case "movies" -> {
// List<MovieDto> rows = Collections.emptyList();
// boolean err = false;
// try {
// rows = moviesApi.list();
// } catch (Exception e) {
// err = true;
// }
// model.addAttribute("rows", rows);
// model.addAttribute("loadError", err);
// return "dashboard/movies :: content";
// }
// case "studios" -> {
// List<StudioDto> rows = Collections.emptyList();
// boolean err = false;
// try {
// rows = studioApi.list();
// } catch (Exception e) {
// err = true;
// }
// model.addAttribute("rows", rows);
// model.addAttribute("loadError", err);
// return "dashboard/studios :: content";
// }
// // case "seats" -> {
// List<Map<String, Object>> rows = Collections.emptyList();
// boolean err = false;
// try {
// rows = seatsApi.list();
// } catch (Exception e) {
// err = true;
// }
// model.addAttribute("rows", rows);
// model.addAttribute("loadError", err);
// return "dashboard/seats :: content";
// }
// case "showtimes" -> {
// List<Map<String, Object>> rows = Collections.emptyList();
// boolean err = false;
// try {
// rows = showtimesApi.adminListAllFlat();
// } catch (Exception e) {
// err = true;
// }
// model.addAttribute("rows", rows);
// model.addAttribute("loadError", err);
// return "dashboard/showtimes :: content";
// }
// default -> {
// model.addAttribute("rows", Collections.emptyList());
// model.addAttribute("loadError", false);
// return "dashboard/bookings :: content";
// }
// }
// }
// }
