package ru.ustate.ustateapi

import io.ktor.server.application.*
import io.ktor.server.engine.*
import io.ktor.server.netty.*
import ru.ustate.ustateapi.features.configureStatusPages
import ru.ustate.ustateapi.features.configureUsers
import ru.ustate.ustateapi.plugins.*
import ru.ustate.ustateapi.plugins.configureHTTP
import ru.ustate.ustateapi.plugins.configureMonitoring
import ru.ustate.ustateapi.plugins.configureSecurity

fun main() {
    embeddedServer(Netty, port = 8080, host = "0.0.0.0", module = Application::module)
        .start(wait = true)
}

fun Application.module() {
    configureSerialization()
    configureStatusPages()
    configureSecurity()
    configureHTTP()

    configureUsers()

}
