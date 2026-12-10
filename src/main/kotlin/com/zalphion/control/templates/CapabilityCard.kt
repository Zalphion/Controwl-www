package com.zalphion.control.templates

import kotlinx.html.*

fun FlowContent.capabilityCard(
    header: (DIV.() -> Unit)? = null,
    title: (H3.() -> Unit)? = null,
    content: (DIV.() -> Unit)? = null,
    action: (DIV.() -> Unit)? = null,
) = div("capability-card") {
    if (header != null) {
        div("card-header-area") {
            header()
        }
    }

    if (title != null) {
        h3(block = title)
    }

    if (content != null) {
        div(block = content)
    }

    if (action != null) {
        div("card-action") {
            action()
        }
    }
}