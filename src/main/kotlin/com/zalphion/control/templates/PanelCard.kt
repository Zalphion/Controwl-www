package com.zalphion.control.templates

import com.zalphion.control.lib.xShow
import com.zalphion.control.model.LinkData
import kotlinx.html.*

fun FlowContent.panelCard(
    title: String,
    showExpression: String? = null,
    bullets: List<String> = emptyList(),
    bulletsAboveContent: Boolean = false,
    metrics: List<Pair<String, String>> = emptyList(),
    imageUri: String? = null,
    actionLink: LinkData? = null,
    content: DIV.() -> Unit = {}
) = div("panel-card") {
    xShow = showExpression
    div("row gy-2") {

        if (imageUri != null) {
            div("panel-image") {
                img(classes = "img-fluid", src = imageUri)
            }
        }

        div("panel-body") {
            h3 { +title }

            if (!bulletsAboveContent) {
                content()
            }

            ul("check-list") {
                for (bullet in bullets) {
                    li {
                        i("bi bi-check")
                        +bullet
                    }
                }
            }

            if (bulletsAboveContent) {
                content()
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

fun FlowContent.buildPanelCard(title: String, block: PanelCardBuilder.() -> Unit) {
    PanelCardBuilder(title).apply(block).build(this)
}

@HtmlTagMarker
class PanelCardBuilder(
    val title: String,
    private var badge: (SPAN.() -> Unit)? = null,
    private val cardOperations: MutableList<DIV.() -> Unit> = mutableListOf(),
    private val bodyOperations: MutableList<DIV.() -> Unit> = mutableListOf()
) {
    fun card(block: DIV.() -> Unit) = cardOperations.plusAssign(block)
    fun body(block: DIV.() -> Unit) = bodyOperations.plusAssign(block)
    fun badge(block: SPAN.() -> Unit) {
        badge = block
    }

    fun showExpression(expression: String) = card { xShow = expression }

    fun build(flow: FlowContent) = flow.div("panel-card") {
        for (op in this@PanelCardBuilder.cardOperations) {
            op()
        }

        div("panel-body") {
            div("row gy-2") {
                div("d-flex justify-content-between align-items-center mb-3") {
                    h3 { +this@PanelCardBuilder.title }
                    this@PanelCardBuilder.badge?.also {
                        span(block = it)
                    }
                }

                for (op in this@PanelCardBuilder.bodyOperations) {
                    op()
                }
            }
        }
    }
}
