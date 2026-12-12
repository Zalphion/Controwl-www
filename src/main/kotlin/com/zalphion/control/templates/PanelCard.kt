package com.zalphion.control.templates

import com.zalphion.control.lib.xShow
import kotlinx.html.*

fun FlowContent.panelCard(title: String, block: PanelCardBuilder.() -> Unit) {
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

        div("panel-body d-flex flex-column justify-content-start") {
            div("d-flex justify-content-between align-items-center mb-3") {
                classes += "flex-wrap" // wrap the whole badge onto a newline on narrow screens, rather than split the badge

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
