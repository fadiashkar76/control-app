package com.example.server

import io.ktor.server.application.*
import io.ktor.server.engine.*
import io.ktor.server.netty.*
import io.ktor.server.plugins.cors.routing.*
import io.ktor.server.plugins.contentnegotiation.*
import io.ktor.serialization.kotlinx.json.*
import io.ktor.server.response.*
import io.ktor.server.request.*
import io.ktor.server.routing.*
import kotlinx.serialization.Serializable
import java.util.concurrent.atomic.AtomicReference
import java.util.Base64

@Serializable
data class HealthResponse(val status: String = "ok")

@Serializable
data class ControlCommand(val left: Float, val right: Float)

@Serializable
data class TargetRequest(val query: String)

@Serializable
data class Target(val id: String, val name: String)

@Serializable
data class Stats(val batteryPercent: Int, val distanceMeters: Int, val operationSeconds: Int)

object AppState {
    val lastControl: AtomicReference<ControlCommand?> = AtomicReference(null)
    val stats: AtomicReference<Stats> = AtomicReference(Stats(63, 1200, 4980))
}

fun main() {
    embeddedServer(Netty, port = System.getenv("PORT")?.toIntOrNull() ?: 8080) {
        install(CORS) {
            anyHost()
            allowHeader("Content-Type")
        }
        install(ContentNegotiation) {
            json()
        }

        routing {
            get("/health") {
                call.respond(HealthResponse())
            }

            post("/controls") {
                val cmd = call.receive<ControlCommand>()
                AppState.lastControl.set(cmd)
                call.respond(mapOf("accepted" to true))
            }

            post("/targets/search") {
                val req = call.receive<TargetRequest>()
                val sample = listOf(
                    Target("1", "${'$'}{req.query} Alpha"),
                    Target("2", "${'$'}{req.query} Beta")
                )
                call.respond(sample)
            }

            get("/stats") {
                call.respond(AppState.stats.get())
            }

            get("/camera/frame") {
                // Placeholder endpoint returning a 1x1 PNG pixel
                val pngBytes = Base64.getDecoder().decode("iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAQAAAC1HAwCAAAAC0lEQVR42mP8/x8AAwMCAOq2qHkAAAAASUVORK5CYII=")
                call.respondBytes(pngBytes, contentType = io.ktor.http.ContentType.Image.PNG)
            }
        }
    }.start(wait = true)
}