package com.zalphion.control.templates


import com.zalphion.control.model.LinkData
import kotlinx.html.*

fun FlowContent.featureDetails(
    title: String,
    description: String? = null,
    details: List<String> = emptyList(),
    metrics: List<Pair<String, String>> = emptyList(),
    imageUri: String? = null,
    actionLink: LinkData? = null,
    attrs: DIV.() -> Unit = {}
) = div("panel-card") {
    attrs()
    div("row g-0") {
        if (imageUri != null) {
            div("panel-image") {
                img(classes = "img-fluid", src = imageUri)
            }
        }

        div("panel-body") {
            h3 { +title }
            if (description != null) {
                p { +description }
            }
            ul("check-list") {
                for (detail in details) {
                    li {
                        i("bi bi-check")
                        +detail
                    }
                }
            }
            if (metrics.isNotEmpty()) {
                div("metric-row") {
                    for ([label, value] in metrics) {
                        div("metric") {
                            strong { +label }
                            span { +value }
                        }
                    }
                }
            }
            if (actionLink != null) {
                a(classes = "action-btn", href = actionLink.uri) {
                    target = "_blank"
                    +actionLink.label
                    if (actionLink.iconClass != null) {
                        i(actionLink.iconClass)
                    }
                }
            }
        }
    }
}