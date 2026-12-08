package org.example.springreactifexemple

import org.springframework.data.annotation.Id
import org.springframework.data.relational.core.mapping.Table
import org.springframework.data.repository.reactive.ReactiveCrudRepository
import org.springframework.stereotype.Service
import reactor.core.publisher.Flux

//Kotlin
@Table("MOVIE")
data class Movie(
    @Id // Indique la clé primaire
    var id: Long? = null,
    var title: String? = null,
    var length: Int? = null
)

//Kotlin
interface MovieRepository : ReactiveCrudRepository<Movie, Long> {
    // Méthode personnalisée pour rechercher par titre
    fun findByTitle(title: String?): Flux<Movie>
}

//KOTLIN
@Service
class MovieService(val movieRepository: MovieRepository) {
    fun getAllMovies(): Flux<Movie> = movieRepository.findAll()
}

