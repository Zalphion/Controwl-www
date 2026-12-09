package com.zalphion.control.templates


import kotlinx.html.*

fun FlowContent.featureDetails(
    title: String,
    description: String,
    details: List<String> = emptyList(),
    metrics: List<Pair<String, String>> = emptyList(),
    imageUri: String? = null,
    attrs: DIV.() -> Unit = {}
) = div("panel-card") {
    attrs()
    div("row g-0") {
        if (imageUri != null) {
            div("col-md-6") {
                div("panel-image") {
                    img(classes = "img-fluid", src = imageUri)
                }
            }
        }

        div("col-md-6") {
            div("panel-body") {
                h3 { +title }
                p { +description }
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
            }
        }
    }
}