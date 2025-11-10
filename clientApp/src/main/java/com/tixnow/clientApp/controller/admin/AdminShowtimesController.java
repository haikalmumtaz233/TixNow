package com.tixnow.clientApp.controller.admin;

import com.tixnow.clientApp.dto.ShowtimesCreateRequest;
import com.tixnow.clientApp.dto.ShowtimesGroupDto;
import com.tixnow.clientApp.services.ShowtimesApiService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/admin/ui/showtimes")
public class AdminShowtimesController {

    private final ShowtimesApiService showtimeApiService;

    // @ResponseBody
    // @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    // public List<ShowtimesGroupDto> list(@RequestParam Long movieId,
    // @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date)
    // {
    // return showtimeApiService.byMovieAndDate(movieId, date);
    // }

    // @ResponseBody
    // @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    // public void create(@RequestBody ShowtimesCreateRequest req) {
    // showtimeApiService.create(req);
    // }

    // @ResponseBody
    // @PostMapping(value = "/bulk", consumes = MediaType.APPLICATION_JSON_VALUE)
    // public void bulk(@RequestBody List<ShowtimesCreateRequest> reqs) {
    // showtimeApiService.bulkCreate(reqs);
    // }

    // @ResponseBody
    // @PutMapping(value = "/{scheduleId}", consumes =
    // MediaType.APPLICATION_JSON_VALUE)
    // public void update(@PathVariable Long scheduleId, @RequestBody
    // ShowtimesCreateRequest req) {
    // showtimeApiService.update(scheduleId, req);
    // }

    // @ResponseBody
    // @DeleteMapping("/{scheduleId}")
    // public void delete(@PathVariable Long scheduleId) {
    // showtimeApiService.delete(scheduleId);
    // }
}
