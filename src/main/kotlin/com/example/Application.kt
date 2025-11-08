package com.example

import io.ktor.server.application.*
import io.ktor.server.engine.*
import io.ktor.server.netty.*
import io.ktor.server.response.*
import io.ktor.server.request.*
import io.ktor.server.routing.*
import io.ktor.server.plugins.contentnegotiation.*
import io.ktor.serialization.kotlinx.json.*

val users = mutableListOf(
    User(1, "Alice"),
    User(2, "Bob")
)

fun main() {
    embeddedServer(Netty, port = 8080, host = "0.0.0.0") {
        install(ContentNegotiation) { json() }

        routing {

            get("/") {
                call.respondText("Ktor API is running")
            }

            // GET /users -> JSON
            get("/users") {
                call.respond(users)
            }

            // POST /users -> JSON body
            post("/users") {
                val newUser = call.receive<User>()
                users.add(newUser)
                call.respond(users)
            }
        }
    }.start(wait = true)
}
