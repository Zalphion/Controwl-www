package com.zalphion.control.templates

import com.zalphion.control.model.SectionId
import kotlinx.html.*

fun FlowContent.featureHeader(
    detailsId: SectionId,
    title: String,
    active: Boolean = false,
    subtitle: String? = null,
    iconClass: String? = null
) = a(classes = "nav-link") {
    if (active) {
        classes += "active show"
    }
    attributes["data-bs-toggle"] = "tab"
    attributes["data-bs-target"] = detailsId.toAnchor()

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