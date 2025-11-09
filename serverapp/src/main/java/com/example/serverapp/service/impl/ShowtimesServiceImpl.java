package com.example.serverapp.service.impl;

import com.example.serverapp.common.exception.NotFoundException;
import com.example.serverapp.models.Movie;
import com.example.serverapp.models.ShowtimeSeat;
import com.example.serverapp.models.Showtimes;
import com.example.serverapp.models.Seats;
import com.example.serverapp.models.Studio;
import com.example.serverapp.repository.MovieRepository;
import com.example.serverapp.repository.SeatsRepository;
import com.example.serverapp.repository.ShowtimeSeatRepository;
import com.example.serverapp.repository.ShowtimesRepository;
import com.example.serverapp.repository.StudioRepository;
import com.example.serverapp.service.ShowtimesService;
import com.example.serverapp.service.dto.SeatDto;
import com.example.serverapp.service.dto.SeatMapDto;
import com.example.serverapp.service.dto.ShowtimeSlotDto;
import com.example.serverapp.service.dto.ShowtimesByDateDto;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ShowtimesServiceImpl implements ShowtimesService {

    private final ShowtimesRepository showtimesRepository;
    private final MovieRepository movieRepository;
    private final StudioRepository studioRepository;
    private final SeatsRepository seatsRepository;
    private final ShowtimeSeatRepository showtimeSeatRepository;

    @Override
    @Transactional(readOnly = true)
    public List<ShowtimesByDateDto> listByMovieAndDate(Long movieId, LocalDate date) {
        List<Showtimes> list = showtimesRepository
                .findShowtimesByMovieAndDateOrderByStudioAndTime(movieId, date);
        Map<Long, List<Showtimes>> byStudio = list.stream().collect(
                Collectors.groupingBy(s -> s.getStudio().getStudio_id(), LinkedHashMap::new, Collectors.toList()));
        List<ShowtimesByDateDto> result = new ArrayList<>();
        for (Map.Entry<Long, List<Showtimes>> e : byStudio.entrySet()) {
            Long studioId = e.getKey();
            String studioName = e.getValue().get(0).getStudio().getStudio_name();
            List<ShowtimeSlotDto> times = e.getValue().stream()
                    .map(s -> new ShowtimeSlotDto(s.getSchedule_id(), s.getSchedule_time().toString(), s.getPrice()))
                    .collect(Collectors.toList());
            result.add(new ShowtimesByDateDto(studioId, studioName, times));
        }
        return result;
    }

    // ===== NEW: list all flat (aman untuk JSON)
    @Override
    @Transactional(readOnly = true)
    public List<Map<String, Object>> listAllFlat() {
        List<Showtimes> list = showtimesRepository.findAll();

        list.sort(Comparator
                .comparing(Showtimes::getSchedule_date)
                .thenComparing(Showtimes::getSchedule_time)
                .thenComparing(Showtimes::getSchedule_id));

        List<Map<String, Object>> out = new ArrayList<>(list.size());
        for (Showtimes s : list) {
            Map<String, Object> row = new LinkedHashMap<>();
            row.put("scheduleId", s.getSchedule_id());
            row.put("movieId", s.getMovie().getMovie_id());
            row.put("studioId", s.getStudio().getStudio_id());
            row.put("date", s.getSchedule_date().toString());
            row.put("time", s.getSchedule_time().toString());
            row.put("price", s.getPrice());
            out.add(row);
        }
        return out;
    }

    @Override
    public SeatMapDto seatMap(Long scheduleId) {
        Showtimes st = showtimesRepository.findById(scheduleId)
                .orElseThrow(() -> new NotFoundException("Showtime not found"));
        Long studioId = st.getStudio().getStudio_id();
        List<Seats> seats = seatsRepository.findByStudio_Studio_idOrderBySeat_labelAscCol_numberAsc(studioId);
        Map<Long, ShowtimeSeat> status = showtimeSeatRepository.findByShowtime_Schedule_id(scheduleId)
                .stream().collect(Collectors.toMap(x -> x.getSeat().getSeat_id(), x -> x));
        List<SeatDto> dto = new ArrayList<>();
        for (Seats s : seats) {
            String stt = "AVAILABLE";
            ShowtimeSeat ss = status.get(s.getSeat_id());
            if (ss != null) {
                if ("HOLD".equalsIgnoreCase(ss.getStatus()) || "BOOKED".equalsIgnoreCase(ss.getStatus())
                        || "PAID".equalsIgnoreCase(ss.getStatus())) {
                    stt = ss.getStatus();
                }
            }
            dto.add(new SeatDto(s.getSeat_id(), s.getSeat_label(), s.getCol_number(), stt));
        }
        return new SeatMapDto(studioId, scheduleId, dto);
    }

    @Override
    @Transactional
    public Showtimes create(Long movieId, Long studioId, LocalDate date, LocalTime time, BigDecimal price) {
        Movie m = movieRepository.findById(movieId).orElseThrow(() -> new NotFoundException("Movie not found"));
        Studio s = studioRepository.findById(studioId).orElseThrow(() -> new NotFoundException("Studio not found"));
        Showtimes st = new Showtimes();
        st.setMovie(m);
        st.setStudio(s);
        st.setSchedule_date(date);
        st.setSchedule_time(time);
        st.setPrice(price);
        return showtimesRepository.save(st);
    }

    @Override
    @Transactional
    public Showtimes update(Long scheduleId, Long movieId, Long studioId, LocalDate date, LocalTime time,
            BigDecimal price) {
        Showtimes st = findById(scheduleId);
        if (movieId != null)
            st.setMovie(movieRepository.findById(movieId).orElseThrow(() -> new NotFoundException("Movie not found")));
        if (studioId != null)
            st.setStudio(
                    studioRepository.findById(studioId).orElseThrow(() -> new NotFoundException("Studio not found")));
        if (date != null)
            st.setSchedule_date(date);
        if (time != null)
            st.setSchedule_time(time);
        if (price != null)
            st.setPrice(price);
        return showtimesRepository.save(st);
    }

    @Override
    @Transactional
    public void delete(Long scheduleId) {
        Showtimes st = findById(scheduleId);
        showtimesRepository.delete(st);
    }

    @Override
    public Showtimes findById(Long scheduleId) {
        return showtimesRepository.findById(scheduleId).orElseThrow(() -> new NotFoundException("Showtime not found"));
    }
}
