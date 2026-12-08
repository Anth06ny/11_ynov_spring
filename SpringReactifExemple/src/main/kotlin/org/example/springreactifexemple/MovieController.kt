package org.example.springreactifexemple

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import reactor.core.publisher.Flux

//KOTLIN
@RestController
@RequestMapping("/api/movies")
class MovieController(var movieService: MovieService) {

    //http://localhost:8080/api/movies
    @GetMapping
    fun getAllMovies() : Flux<Movie> = movieService.getAllMovies()
}