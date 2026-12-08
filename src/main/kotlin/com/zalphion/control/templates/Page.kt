package com.zalphion.control.templates

import kotlinx.html.*

fun BODY.page(title: String, subtitle: String?, block: FlowContent.() -> Unit) {
    div("title-wrapper") {
        h1 { +title }

        if (subtitle != null) {
            p { +subtitle }
        }
    }

    block()
}