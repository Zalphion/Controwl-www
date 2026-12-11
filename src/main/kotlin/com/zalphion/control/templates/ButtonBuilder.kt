package com.zalphion.control.templates

import kotlinx.html.*

fun FlowContent.buildButton(
    text: String,
    uri: String,
    target: String? = null,
    iconClass: String? = null,
    secondary: Boolean = false
) = a(href = uri) {
    classes += if (secondary) "btn-secondary" else "btn-primary"
    if (target != null) {
        this.target = target
    }

    if (iconClass != null) {
        i(classes = iconClass) {
            classes += "me-1"
        }
    }

    +text
}