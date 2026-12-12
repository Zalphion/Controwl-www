package com.zalphion.control.templates

import kotlinx.html.*

fun FlowContent.listBuilder(defaultIcon: String? = "bi bi-check", block: ListBuilder.() -> Unit) = ListBuilder(defaultIcon)
    .apply(block)
    .build(this)

@HtmlTagMarker
class ListBuilder(
    private var defaultIcon: String?,
    private var operations: MutableList<UL.() -> Unit> = mutableListOf(),
) {
    fun item(iconClass: String? = defaultIcon, content: LI.() -> Unit) = with {
        li {
            iconClass?.also {
                i(classes = it)
            }
            content()
        }
    }

    fun item(text: String) = item { +text }

    fun with(block: UL.() -> Unit) = operations.plusAssign(block)

    fun build(flow: FlowContent) = flow.ul("check-list list-unstyled") {
        for (op in this@ListBuilder.operations) {
            op()
        }
    }
}