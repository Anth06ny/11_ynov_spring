package org.example.moviesservice

import org.springframework.data.rest.core.annotation.HandleAfterCreate
import org.springframework.data.rest.core.annotation.HandleAfterDelete
import org.springframework.data.rest.core.annotation.HandleAfterSave
import org.springframework.data.rest.core.annotation.HandleBeforeCreate
import org.springframework.data.rest.core.annotation.HandleBeforeDelete
import org.springframework.data.rest.core.annotation.HandleBeforeSave
import org.springframework.data.rest.core.annotation.RepositoryEventHandler
import org.springframework.stereotype.Component

@Component
@RepositoryEventHandler(Movie::class)
class MovieEventHandler {

    // Intercepte les événements avant la création d'une nouvelle entité
    @HandleBeforeCreate
    fun handleBeforeCreate(Movie: Movie) {
        println("Before creating entity: $Movie")
    }

    // Intercepte les événements après la création d'une nouvelle entité
    @HandleAfterCreate
    fun handleAfterCreate(Movie: Movie) {
        println("After creating entity: $Movie")
    }

    // Intercepte les événements avant la mise à jour d'une entité existante
    @HandleBeforeSave
    fun handleBeforeSave(Movie: Movie) {
        println("Before saving entity: $Movie")
    }

    // Intercepte les événements après la mise à jour d'une entité existante
    @HandleAfterSave
    fun handleAfterSave(Movie: Movie) {
        println("After saving entity: $Movie")
    }

    // Intercepte les événements avant la suppression d'une entité
    @HandleBeforeDelete
    fun handleBeforeDelete(Movie: Movie) {
        println("Before deleting entity: $Movie")
    }

    // Intercepte les événements après la suppression d'une entité
    @HandleAfterDelete
    fun handleAfterDelete(Movie: Movie) {
        println("After deleting entity: $Movie")
    }
}