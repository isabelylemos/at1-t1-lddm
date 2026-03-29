package com.example.at1_t1_lddm

import com.example.at1_t1_lddm.routes.authorRouting
import com.example.at1_t1_lddm.routes.bookRouting
import io.ktor.serialization.kotlinx.json.*
import io.ktor.server.application.*
import io.ktor.server.netty.EngineMain
import io.ktor.server.plugins.contentnegotiation.*
import io.ktor.server.routing.*
import io.ktor.server.plugins.swagger.*
import io.ktor.server.engine.*
import io.ktor.server.netty.*
import io.ktor.server.response.respondText

fun main() {
    embeddedServer(Netty, port = 8080, host = "0.0.0.0", module = Application::module)
        .start(wait = true)
}
fun Application.module() {
    // 1. Inicializa o banco de dados
    DatabaseFactory.init()

    // 2. Cria o repositório que acessa o banco
    val repository = DatabaseRepository()

    // 3. Configura o JSON
    install(ContentNegotiation) {
        json()
    }

    // 4. Registra as rotas
    routing {
        get("/") {
            call.respondText("Servidor da Biblioteca Ativo! " +
                    "Para acessar as rotas, use /authors, /books ou /swagger")
        }

        authorRouting(repository)
        bookRouting(repository)

        // Configura o Swagger (caminho: http://localhost:8080/swagger)
        swaggerUI(path = "swagger", swaggerFile = "openapi/documentation.yaml")
    }
}