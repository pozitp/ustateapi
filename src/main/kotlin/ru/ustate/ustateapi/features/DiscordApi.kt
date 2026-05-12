package ru.ustate.ustateapi.features

import com.google.gson.annotations.SerializedName
import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.request.*
import io.ktor.client.request.forms.*
import io.ktor.http.*
import io.ktor.serialization.gson.*
import io.ktor.server.netty.*
import io.ktor.util.*
import ru.ustate.ustateapi.utils.dotenv

data class DiscordOauth2TokenResponse(
    val token_type: String,
    val access_token: String,
    val expires_in: Long,
    val refresh_token: String,
    val scope: String
)

// Change to maybe DiscordKt?
data class DiscordOauth2User (
    @SerializedName("id"                     ) var id                   : String  ,
    @SerializedName("username"               ) var username             : String  ,
    @SerializedName("avatar"                 ) var avatar               : String  ,
    @SerializedName("discriminator"          ) var discriminator        : String  ,
    @SerializedName("public_flags"           ) var publicFlags          : Int   ,
    @SerializedName("flags"                  ) var flags                : Int     ,
    @SerializedName("banner"                 ) var banner               : String  ,
    @SerializedName("accent_color"           ) var accentColor          : Int     ,
    @SerializedName("global_name"            ) var globalName           : String  ,
    @SerializedName("avatar_decoration_data" ) var avatarDecorationData : String  ,
    @SerializedName("banner_color"           ) var bannerColor          : String  ,
    @SerializedName("mfa_enabled"            ) var mfaEnabled           : Boolean ,
    @SerializedName("locale"                 ) var locale               : String  ,
    @SerializedName("premium_type"           ) var premiumType          : Int     
)

data class DiscordLoginInfo(
    val token: DiscordOauth2TokenResponse,
    val user: DiscordOauth2User
)

object DiscordApi {
    private val client = HttpClient {
        Netty
        install(ContentNegotiation) {
            gson()
        }
    }
    fun getUrl(): String {
        return "https://discord.com/oauth2/authorize?response_type=code&client_id=${dotenv["DISCORD_CLIENT_ID"]}&scope=identify&redirect_uri=${dotenv["DISCORD_REDIRECT_URL"]}";
    }

    suspend fun getUserData(code: String): DiscordLoginInfo {
        val tokenHttpResponse = client.post("https://discord.com/api/v10/oauth2/token") {
            contentType(ContentType.Application.FormUrlEncoded)
            setBody(FormDataContent(Parameters.build {
                append("client_id", dotenv["DISCORD_CLIENT_ID"])
                append("client_secret", dotenv["DISCORD_CLIENT_SECRET"])
                append("grant_type", "authorization_code")
                append("code", code)
                append("redirect_uri", dotenv["DISCORD_REDIRECT_URL"])
            }))
        }

        val tokenResponse: DiscordOauth2TokenResponse = tokenHttpResponse.body()

        val userHttpResponse = client.get("https://discord.com/api/v10/users/@me") {
            header("Authorization", "Bearer ${tokenResponse.access_token}")
        }

        val userResponse: DiscordOauth2User = userHttpResponse.body();

        return DiscordLoginInfo(tokenResponse, userResponse)
    }
}