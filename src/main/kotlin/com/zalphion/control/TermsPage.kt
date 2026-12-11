package com.zalphion.control

import com.zalphion.control.templates.markdownDocument
import com.zalphion.control.templates.page
import kotlinx.html.div
import kotlinx.html.html
import kotlinx.html.section
import kotlinx.html.stream.createHTML

fun termsPage() = createHTML().html {
    page("Terms of Service", emptyList()) {
        section("section") {
            div("container") {
                markdownDocument("com/zalphion/controwl/terms.md")
            }
        }
    }
}