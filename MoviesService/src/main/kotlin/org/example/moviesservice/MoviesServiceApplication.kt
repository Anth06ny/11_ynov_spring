package org.example.moviesservice

import org.springframework.boot.CommandLineRunner
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class MoviesServiceApplication : CommandLineRunner {
    override fun run(vararg args: String) {

    }

}

fun main(args: Array<String>) {
    runApplication<MoviesServiceApplication>(*args)
}
