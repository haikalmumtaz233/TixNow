package com.tixnow.clientApp.services;

import com.tixnow.clientApp.dto.MovieCreateRequest;
import com.tixnow.clientApp.dto.SeatCreateRequest;
import com.tixnow.clientApp.dto.ShowtimesCreateRequest;
import com.tixnow.clientApp.dto.StudioCreateRequest;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.Collections;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AdminApiService {

    // ===== Dependencies
    private final RestClient backend;

    // ===== Cookie Helper
    private RestClient.RequestHeadersSpec<?> withCookie(RestClient.RequestHeadersSpec<?> spec, HttpSession s) {
        Object jsid = s.getAttribute("BE_JSESSIONID");
        if (jsid == null)
            jsid = s.getAttribute("JSESSIONID");
        if (jsid == null)
            return spec;
        String v = String.valueOf(jsid);
        String cookie = v.contains("JSESSIONID") ? v : "JSESSIONID=" + v;
        return spec.header(HttpHeaders.COOKIE, cookie);
    }

    // ===== Bookings
    public List<Map<String, Object>> listBookings(HttpSession s) {
        try {
            return withCookie(backend.get().uri("/admin/bookings"), s)
                    .retrieve().body(new ParameterizedTypeReference<>() {
                    });
        } catch (Exception e) {
            return Collections.emptyList();
        }
    }

    // ===== Users
    public List<Map<String, Object>> listUsers(HttpSession s) {
        try {
            return withCookie(backend.get().uri("/admin/users"), s)
                    .retrieve().body(new ParameterizedTypeReference<>() {
                    });
        } catch (Exception e) {
            return Collections.emptyList();
        }
    }

    // ===== Movies
    public List<Map<String, Object>> listMovies(HttpSession s) {
        try {
            return withCookie(backend.get().uri("/admin/movies"), s)
                    .retrieve().body(new ParameterizedTypeReference<>() {
                    });
        } catch (Exception e) {
            return Collections.emptyList();
        }
    }

    public Map<String, Object> createMovie(MovieCreateRequest req, HttpSession s) {
        return withCookie(backend.post().uri("/admin/movies").contentType(MediaType.APPLICATION_JSON).body(req), s)
                .retrieve().body(new ParameterizedTypeReference<>() {
                });
    }

    public Map<String, Object> updateMovie(Long id, MovieCreateRequest req, HttpSession s) {
        return withCookie(backend.put().uri("/admin/movies/{id}", id).contentType(MediaType.APPLICATION_JSON).body(req),
                s)
                .retrieve().body(new ParameterizedTypeReference<>() {
                });
    }

    public void deleteMovie(Long id, HttpSession s) {
        withCookie(backend.delete().uri("/admin/movies/{id}", id), s).retrieve().toBodilessEntity();
    }

    // ===== Studios
    public List<Map<String, Object>> listStudios(HttpSession s) {
        try {
            return withCookie(backend.get().uri("/admin/studios"), s)
                    .retrieve().body(new ParameterizedTypeReference<>() {
                    });
        } catch (Exception e) {
            return Collections.emptyList();
        }
    }

    public Map<String, Object> createStudio(StudioCreateRequest req, HttpSession s) {
        return withCookie(backend.post().uri("/admin/studios").contentType(MediaType.APPLICATION_JSON).body(req), s)
                .retrieve().body(new ParameterizedTypeReference<>() {
                });
    }

    public Map<String, Object> updateStudio(Long id, StudioCreateRequest req, HttpSession s) {
        return withCookie(
                backend.put().uri("/admin/studios/{id}", id).contentType(MediaType.APPLICATION_JSON).body(req), s)
                .retrieve().body(new ParameterizedTypeReference<>() {
                });
    }

    public void deleteStudio(Long id, HttpSession s) {
        withCookie(backend.delete().uri("/admin/studios/{id}", id), s).retrieve().toBodilessEntity();
    }

    // ===== Seats
    public List<Map<String, Object>> listSeats(HttpSession s) {
        try {
            return withCookie(backend.get().uri("/admin/seats"), s)
                    .retrieve().body(new ParameterizedTypeReference<>() {
                    });
        } catch (Exception e) {
            return Collections.emptyList();
        }
    }

    public Map<String, Object> createSeat(SeatCreateRequest req, HttpSession s) {
        return withCookie(backend.post().uri("/admin/seats").contentType(MediaType.APPLICATION_JSON).body(req), s)
                .retrieve().body(new ParameterizedTypeReference<>() {
                });
    }

    public Map<String, Object> updateSeat(Long id, SeatCreateRequest req, HttpSession s) {
        return withCookie(backend.put().uri("/admin/seats/{id}", id).contentType(MediaType.APPLICATION_JSON).body(req),
                s)
                .retrieve().body(new ParameterizedTypeReference<>() {
                });
    }

    public void deleteSeat(Long id, HttpSession s) {
        withCookie(backend.delete().uri("/admin/seats/{id}", id), s).retrieve().toBodilessEntity();
    }

    // ===== Showtimes
    public List<Map<String, Object>> listShowtimes(HttpSession s) {
        try {
            return withCookie(backend.get().uri("/admin/showtimes"), s)
                    .retrieve().body(new ParameterizedTypeReference<>() {
                    });
        } catch (Exception e) {
            return Collections.emptyList();
        }
    }

    public Map<String, Object> createShowtime(ShowtimesCreateRequest req, HttpSession s) {
        return withCookie(backend.post().uri("/admin/showtimes").contentType(MediaType.APPLICATION_JSON).body(req), s)
                .retrieve().body(new ParameterizedTypeReference<>() {
                });
    }

    public Map<String, Object> updateShowtime(Long scheduleId, ShowtimesCreateRequest req, HttpSession s) {
        return withCookie(backend.put().uri("/admin/showtimes/{id}", scheduleId).contentType(MediaType.APPLICATION_JSON)
                .body(req), s)
                .retrieve().body(new ParameterizedTypeReference<>() {
                });
    }

    public void deleteShowtime(Long scheduleId, HttpSession s) {
        withCookie(backend.delete().uri("/admin/showtimes/{id}", scheduleId), s).retrieve().toBodilessEntity();
    }
}
