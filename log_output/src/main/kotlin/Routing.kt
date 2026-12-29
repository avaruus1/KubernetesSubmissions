package io._0551.logoutput

import io.ktor.server.application.*
import io.ktor.server.html.*
import io.ktor.server.routing.*
import kotlinx.html.body
import kotlinx.html.h1
import java.time.ZonedDateTime
import java.util.*

fun Application.configureRouting() {
    val str = UUID.randomUUID().toString()

    routing {
        get("/") {
            call.respondHtml {
                body {
                    h1 { +"${ZonedDateTime.now()}: $str" }
                }
            }
        }
    }
}
