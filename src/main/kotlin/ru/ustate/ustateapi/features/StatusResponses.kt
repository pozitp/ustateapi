package ru.ustate.ustateapi.features

import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.plugins.statuspages.*
import io.ktor.server.response.*
import ru.ustate.ustateapi.utils.makeError

fun Application.configureStatusPages() {
    install(StatusPages) {
        exception<Throwable> { call: ApplicationCall, cause: Throwable ->
            call.respond(HttpStatusCode.InternalServerError, makeError("Internal Server Error", 500))
            throw cause
        }
        status(HttpStatusCode.NotFound) { call, status ->
            call.respond(status, makeError("Not Found", 404))
        }
    }
}