package com.example.at1_t1_lddm.routes

import com.example.at1_t1_lddm.*
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Route.authorRouting(repository: LibraryRepository) {
    route("/authors") {
        get {
            call.respond(repository.getAuthors())
        }
        post {
            val author = call.receive<Author>()
            val id = repository.addAuthor(author.name)
            call.respond(HttpStatusCode.Created, id)
        }
        put("/{id}") {
            val id = call.parameters["id"]?.toIntOrNull() ?: return@put call.respond(HttpStatusCode.BadRequest)
            val author = call.receive<Author>()
            if (repository.updateAuthor(id, author.name)) call.respond(HttpStatusCode.OK)
            else call.respond(HttpStatusCode.NotFound)
        }
        delete("/{id}") {
            val id = call.parameters["id"]?.toIntOrNull() ?: return@delete call.respond(HttpStatusCode.BadRequest)
            if (repository.deleteAuthor(id)) call.respond(HttpStatusCode.NoContent)
            else call.respond(HttpStatusCode.NotFound)
        }
    }
}