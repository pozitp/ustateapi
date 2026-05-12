package ru.ustate.ustateapi.utils

import java.io.Serializable

fun makeError(text: String, status: Number): Map<String, Serializable> {
    return mapOf("statusCode" to status, "message" to text)
}