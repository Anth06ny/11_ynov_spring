package org.example.messagerieservice.controller

import org.example.messagerieservice.model.HeterosResponseDTO
import org.example.messagerieservice.model.MovieEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.client.RestClient
import kotlin.jvm.java

@RestController
@RequestMapping("/mymovies")
class TestMoviesController(val restClient : RestClient, val restClientLB: RestClient) {

    //Accès classique par lien direct à un autre MicroService
    //Retourne 1 film
    //http://localhost:8080/mymovies/directAccess
    @GetMapping("/directAccess")
    fun directAccess() : MovieEntity? {
        println("/directAccess")

        return restClient.get().uri("http://localhost:8081/movies/1").retrieve().body(
            MovieEntity::class.java)
    }

    //Accès utilisant le lien de LoadBalancing
    //Retourne 1 film
    //http://localhost:8080/mymovies/lbAccess
    @GetMapping("/lbAccess")
    fun lbAccess() : MovieEntity? {
        println("/lbAccess")

        return restClientLB.get().uri("http://MoviesService/movies/1").retrieve().body(
            MovieEntity::class.java)
    }

    //Retourne tous les films en direct access
    //http://localhost:8080/mymovies/directAccessAllMovies
    @GetMapping("/directAccessAllMovies")
    fun directAccessAllMovies(): List<MovieEntity>? {
        println("/directAccessAllMovies")

        return restClient.get().uri("http://localhost:8081/movies").retrieve().body(
            HeterosResponseDTO::class.java)?._embedded?.movies
    }


    //Retourne tous les films en utilisant le load balancer
    //http://localhost:8080/mymovies/lbAccessAllMovies
    @GetMapping("/lbAccessAllMovies")
    fun lbAccessAllMovies(): List<MovieEntity>? {
        println("/lbAccessAllMovies")

        return restClientLB.get().uri("http://MoviesService/movies").retrieve().body(
            HeterosResponseDTO::class.java)?._embedded?.movies
    }
}