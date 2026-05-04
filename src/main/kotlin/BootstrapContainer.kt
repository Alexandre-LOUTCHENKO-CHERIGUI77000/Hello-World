package org.example

class BootstrapContainer {
    fun render(navbar: BootstrapNavbar, cards: List<BootstrapCard>, footer: BootstrapFooter): String = """
        <!DOCTYPE html>
        <html>
        <head>
            <meta charset="UTF-8">
            <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
        </head>
        <body>
            ${navbar.render()}
            <div class="container mt-4">
                <h1>Hello World!</h1>
                <div class="d-flex gap-3 flex-wrap">
                    ${cards.joinToString("\n") { it.render() }}
                </div>
            </div>
            ${footer.render()}
        </body>
        </html>
    """.trimIndent()
}