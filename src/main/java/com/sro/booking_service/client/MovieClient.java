package com.sro.booking_service.client;

import com.sro.movie_service.dto.MovieDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "movie-service", url = "http://localhost:8081") // or service name if using Eureka
public interface MovieClient {
    @GetMapping("/movies/{id}")
    MovieDTO getMovieById(@PathVariable("id") Long id);
}