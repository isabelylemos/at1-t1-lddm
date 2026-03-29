package com.example.at1_t1_lddm.routes

import com.example.at1_t1_lddm.*
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Route.bookRouting(repository: LibraryRepository) {
    route("/books") {
        get {
            call.respond(repository.getBooks())
        }
        post {
            val book = call.receive<Book>()
            val id = repository.addBook(book.title, book.authorId)
            call.respond(HttpStatusCode.Created, id)
        }
        put("/{id}") {
            val id = call.parameters["id"]?.toIntOrNull() ?: return@put call.respond(HttpStatusCode.BadRequest)
            val book = call.receive<Book>()
            if (repository.updateBook(id, book.title)) call.respond(HttpStatusCode.OK)
            else call.respond(HttpStatusCode.NotFound)
        }
        delete("/{id}") {
            val id = call.parameters["id"]?.toIntOrNull() ?: return@delete call.respond(HttpStatusCode.BadRequest)
            if (repository.deleteBook(id)) call.respond(HttpStatusCode.NoContent)
            else call.respond(HttpStatusCode.NotFound)
        }
    }
}