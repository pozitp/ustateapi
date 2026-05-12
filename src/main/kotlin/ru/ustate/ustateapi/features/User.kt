package ru.ustate.ustateapi.features

import com.auth0.jwt.JWT
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import org.ktorm.dsl.from
import org.ktorm.dsl.insert
import org.ktorm.schema.Table
import org.ktorm.schema.int
import org.ktorm.schema.varchar
import ru.ustate.ustateapi.database.DB
import ru.ustate.ustateapi.database.User

import ru.ustate.ustateapi.utils.makeError


fun Application.configureUsers() {
    routing {

        get("/users/discord") {
            call.respondRedirect(DiscordApi.getUrl())
        }
        get("/users/discord/redirect") {
            if (call.request.queryParameters.get("code") == null) {
                call.respond(status = HttpStatusCode.BadRequest, makeError("Bad Request", HttpStatusCode.BadRequest.value))
            }else {
                val discordUserInfoData = DiscordApi.getUserData(call.request.queryParameters["code"]!!);
                DB.instance.insert(User) {
                    set(it.discordId, discordUserInfoData.user.id)
                    set(it.discordName, discordUserInfoData.user.globalName)
                    set(it.discordAvatar, discordUserInfoData.user.avatar)
                }

                call.respond(mapOf("userId" to ""))

            }
        }
    }
}