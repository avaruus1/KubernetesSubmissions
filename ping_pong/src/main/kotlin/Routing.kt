package io._0551.pingpong

import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import io.ktor.server.html.*
import kotlinx.html.*

fun Application.configureRouting() {
    var counter: Int = 0

    routing {
        get("/pingpong") {
            call.respondHtml {
                body {
                    h1 { +"COUNT: ${counter++}" }
                }
            }
        }
    }
}
