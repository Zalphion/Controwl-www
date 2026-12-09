package com.zalphion.control.templates

import kotlinx.html.*

fun FlowContent.capabilityCard(
    header: (DIV.() -> Unit)? = null,
    title: (H3.() -> Unit)? = null,
    content: (P.() -> Unit)? = null,
    features: List<LI.() -> Unit> = emptyList(),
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
        p(block = content)
    }

    if (features.isNotEmpty()) {
        ul("check-list") {
            for (feature in features) {
                li("bi bi-check2", block = feature)
            }
        }
    }

    if (action != null) {
        div("card-action") {
            action()
        }
    }
}