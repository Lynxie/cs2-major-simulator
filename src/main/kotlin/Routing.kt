package dev.xlynx

import dev.xlynx.controllers.MainController
import io.ktor.server.application.*
import io.ktor.server.routing.*

fun Application.configureRouting() {
    val mainController = MainController()
    routing {
        get("/") {
            mainController.homepage(call)
        }
    }
}