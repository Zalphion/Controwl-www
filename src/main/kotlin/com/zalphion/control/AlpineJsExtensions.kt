package com.zalphion.control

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
import kotlin.apply
import kotlin.collections.joinToString
import kotlin.collections.set
import kotlin.text.orEmpty
import kotlin.text.replace

fun FlowContent.alpineOnClick(js: String) {
    attributes["@click"] = js
}

var HTMLTag.xModel: String?
    get() = attributes["x-model"]
    set(value) { attributes["x-model"] = value.orEmpty() }

var HTMLTag.xModelNumber: String?
    get() = attributes["x-model.number"]
    set(value) { attributes["x-model.number"] = value.orEmpty() }

var HTMLTag.xData: String?
    get() = attributes["x-data"]
    set(value) { attributes["x-data"] = value.orEmpty() }

var HTMLTag.xText: String?
    get() = attributes["x-text"]
    set(value) { if (value != null) attributes["x-text"] = value else attributes.remove("x-text") }

var HTMLTag.xShow: String?
    get() = attributes["x-show"]
    set(value) { if (value != null) attributes["x-show"] = value else attributes.remove("x-show") }

var HTMLTag.xInit: String?
    get() = attributes["x-init"]
    set(value) { if (value != null) attributes["x-init"] = value else attributes.remove("x-init") }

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

fun FlowContent.xFor(forExpression: String, block: TEMPLATE.() -> Unit) {
    flowTemplate {
        attributes["x-for"] = forExpression
        block(this)
    }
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