package com.zalphion.control.templates

import com.zalphion.control.model.PaddleEnvironment
import kotlinx.html.BODY
import kotlinx.html.HEAD
import kotlinx.html.link
import kotlinx.html.meta
import kotlinx.html.script
import kotlinx.html.unsafe

fun HEAD.boilerPlate() {
    meta { charset = "utf-8" }
    meta(name = "viewport") {
        content = "width=device-width, initial-scale=1.0"
    }

    // Fonts
    link {
        href = "https://fonts.googleapis.com"
        rel="preconnect"
    }
    link {
        href = "https://fonts.gstatic.com"
        rel = "preconnect"
        attributes["crossorigin"] = "anonymous"
    }
    link {
        href = "https://fonts.googleapis.com/css2?family=Roboto:ital,wght@0,100;0,300;0,400;0,500;0,700;0,900;1,100;1,300;1,400;1,500;1,700;1,900&family=Montserrat:ital,wght@0,100;0,200;0,300;0,400;0,500;0,600;0,700;0,800;0,900;1,100;1,200;1,300;1,400;1,500;1,600;1,700;1,800;1,900&family=Rubik:ital,wght@0,300;0,400;0,500;0,600;0,700;0,800;0,900;1,300;1,400;1,500;1,600;1,700;1,800;1,900&display=swap"
        rel = "stylesheet"
    }

    // CSS
    link {
        href = "assets/bootstrap/css/bootstrap.min.css"
        rel = "stylesheet"
    }
    link {
        href = "assets/bootstrap-icons/font/bootstrap-icons.css"
        rel = "stylesheet"
    }
    link {
        href = "assets/glightbox/css/glightbox.min.css"
        rel = "stylesheet"
    }
    link {
        href = "assets/css/main.css"
        rel = "stylesheet"
    }
}

fun BODY.boilerPlate(paddleEnvironment: PaddleEnvironment) {
    script(src="assets/bootstrap/js/bootstrap.bundle.min.js") {}
    script(src="assets/glightbox/js/glightbox.min.js") {}
    script(src="assets/alpinejs/cdn.min.js") {
        defer = true
    }

    script(src="assets/js/main.js") {}
    script {
        unsafe {
            raw("""
                Paddle.Environment.set('${paddleEnvironment.name}');
                Paddle.Initialize({
                    token: '${paddleEnvironment.token}'
                });
            """.trimIndent())
        }
    }
}