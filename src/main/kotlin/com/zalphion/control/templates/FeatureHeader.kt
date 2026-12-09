package com.zalphion.control.templates

import kotlinx.html.*

fun FlowContent.featureHeader(
    title: String,
    subtitle: String? = null,
    iconClass: String? = null,
    attrs: DIV.() -> Unit = {}
) = div("nav-link") {
    attrs()

    if (iconClass != null) {
        i(classes = iconClass)
    }

    div("link-text") {
        span("link-title") {
            +title
        }

        if (subtitle != null) {
            span("link-desc") {
                +subtitle
            }
        }
    }
}