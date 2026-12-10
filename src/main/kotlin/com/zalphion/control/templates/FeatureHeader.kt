package com.zalphion.control.templates

import com.zalphion.control.model.BadgeData
import kotlinx.html.*

fun FlowContent.featureHeader(
    title: String,
    subtitle: String? = null,
    iconClass: String? = null,
    badge: BadgeData? = null,
    attrs: DIV.() -> Unit = {}
) = div("nav-link") {
    attrs()

    if (iconClass != null) {
        i(classes = iconClass)
    }

    div("link-text") {
        span("link-title") {
            +title
            badge?.render(this)
        }

        if (subtitle != null) {
            span("link-desc") {
                +subtitle
            }
        }
    }
}