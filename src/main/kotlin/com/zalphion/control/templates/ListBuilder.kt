package com.zalphion.control.templates

import kotlinx.html.*

fun FlowContent.listBuilder(defaultIcon: String? = "bi bi-check", block: ListBuilder.() -> Unit) = ListBuilder(defaultIcon)
    .apply(block)
    .build(this)

@HtmlTagMarker
class ListBuilder(
    private var defaultIcon: String?,
    private var attrs: MutableList<UL.() -> Unit> = mutableListOf(),
    private val bullets: MutableList<LI.() -> Unit> = mutableListOf()
) {
    fun item(iconClass: String? = defaultIcon, content: LI.() -> Unit) {
        bullets += {
            iconClass?.also {
                i(classes = it)
            }
            content()
        }
    }
    fun item(text: String) = item { +text }

    fun with(block: UL.() -> Unit) = attrs.plusAssign(block)

    fun build(flow: FlowContent) = flow.ul("check-list list-unstyled") {
        for (bullet in this@ListBuilder.bullets) {
            li(block = bullet)
        }
    }
}