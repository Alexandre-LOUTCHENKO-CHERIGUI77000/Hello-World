package org.example

import com.sun.net.httpserver.HttpServer
import java.net.InetSocketAddress

fun main() {
    val server = HttpServer.create(InetSocketAddress(8080), 0)
    server.createContext("/") { exchange ->
        val navbar = BootstrapNavbar("Mon Site Hello World")
        val cards = listOf(
            BootstrapCard("Carte 1", "Contenu de la première carte."),
            BootstrapCard("Carte 2", "Contenu de la deuxième carte."),
            BootstrapCard("Carte 3", "Contenu de la troisième carte.")
        )
        val footer = BootstrapFooter("© 2025 - Alexandre LOUTCHENKO-CHERIGUI")
        val response = BootstrapContainer().render(navbar, cards, footer)
        val bytes = response.toByteArray()
        exchange.sendResponseHeaders(200, bytes.size.toLong())
        exchange.responseBody.use { it.write(bytes) }
    }
    server.start()
    println("Serveur démarré sur http://localhost:8080")
    Runtime.getRuntime().exec(arrayOf("xdg-open", "http://localhost:8080"))
}