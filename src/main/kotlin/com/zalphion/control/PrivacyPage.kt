package com.zalphion.control

import com.zalphion.control.templates.markdownDocument
import com.zalphion.control.templates.page
import kotlinx.html.div
import kotlinx.html.html
import kotlinx.html.section
import kotlinx.html.stream.createHTML

fun privacyPage() = createHTML().html {
    page("Privacy Policy", emptyList()) {
        section("section") {
            div("container") {
                markdownDocument("com/zalphion/controwl/privacy.md")
            }
        }
    }
}