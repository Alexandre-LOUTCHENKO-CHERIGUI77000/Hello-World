package org.example

class BootstrapFooter(val text: String) {
    fun render(): String = """
        <footer class="bg-dark text-white text-center p-3">$text</footer>
    """.trimIndent()
}