package com.zalphion.control.lib

import kotlinx.html.FlowContent
import kotlinx.html.HTMLTag
import kotlinx.html.HtmlBlockTag
import kotlinx.html.HtmlTagMarker
import kotlinx.html.LI
import kotlinx.html.OPTION
import kotlinx.html.TR
import kotlinx.html.TagConsumer
import kotlinx.html.attributesMapOf
import kotlinx.html.p
import kotlinx.html.visit
import kotlin.collections.joinToString
import kotlin.collections.set

fun FlowContent.alpineOnClick(js: String) {
    attributes["@click"] = js
}

var HTMLTag.xModel by stringAttribute("x-model")
var HTMLTag.xData by stringAttribute("x-data")
var HTMLTag.xText by stringAttribute("x-text")
var HTMLTag.xShow by stringAttribute("x-show")
var HTMLTag.xInit by stringAttribute("x-init")

class TEMPLATE(
    initialAttributes : Map<String, String>,
    override val consumer: TagConsumer<*>
) : HtmlBlockTag, HTMLTag(
    tagName = "template",
    consumer = consumer,
    initialAttributes = initialAttributes,
    inlineTag = false,
    emptyTag = false
)

fun HTMLTag.template(classes: String? = null, block: TEMPLATE.() -> Unit = {}) {
    TEMPLATE(attributesMapOf("class", classes), consumer).visit(block)
}

fun FlowContent.flowTemplate(classes: String? = null, block: TEMPLATE.() -> Unit = {}) {
    TEMPLATE(attributesMapOf("class", classes), consumer).visit(block)
}

fun TEMPLATE.option(classes : String? = null, block : OPTION.() -> Unit = {}) {
    OPTION(attributesMapOf("class", classes), consumer).visit(block)
}

fun TEMPLATE.tr(classes : String? = null, block : TR.() -> Unit = {}) {
    TR(attributesMapOf("class", classes), consumer).visit(block)
}

fun TEMPLATE.li(classes : String? = null, block : LI.() -> Unit = {}) {
    LI(attributesMapOf("class", classes), consumer).visit(block)
}

@HtmlTagMarker
class AlpineIfBuilder(private val expression: String, private val flow: FlowContent) {
    infix fun orElse(block: FlowContent.() -> Unit) {
        flow.xIf("!($expression)", block)
    }
}

@HtmlTagMarker
class AlpineIfTagBuilder(private val expression: String, private val flow: HTMLTag) {
    fun orElse(block: HTMLTag.() -> Unit) {
        flow.xIfTag("!($expression)", block)
    }
}

fun FlowContent.xIf(ifExpression: String, block: TEMPLATE.() -> Unit): AlpineIfBuilder {
    flowTemplate {
        attributes["x-if"] = ifExpression
        block(this)
    }
    return AlpineIfBuilder(ifExpression, this)
}

fun HTMLTag.xIfTag(ifExpression: String, block: TEMPLATE.() -> Unit): AlpineIfTagBuilder {
    template {
        attributes["x-if"] = ifExpression
        block(this)
    }
    return AlpineIfTagBuilder(ifExpression, this)
}

fun FlowContent.alpineDebugXData(debug: Boolean = true) {
    if (debug) {
        p {
            xText = $$"JSON.stringify($data, null, 2)"
        }
    }
}

fun HTMLTag.alpineClasses(vararg entries: Pair<String, String>) {
    attributes[":class"] = "{ ${entries.joinToString(", ") { "'${it.first}': ${it.second}" }} }"
}