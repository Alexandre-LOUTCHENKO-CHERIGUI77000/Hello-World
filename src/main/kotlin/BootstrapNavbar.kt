package org.example

class BootstrapNavbar(val brand: String) {
    fun render(): String = """
        <nav class="navbar navbar-dark bg-dark">
          <span class="navbar-brand mb-0 h1">$brand</span>
        </nav>
    """.trimIndent()
}