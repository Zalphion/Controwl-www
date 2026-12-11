package com.zalphion.control.templates

import kotlinx.html.FlowContent
import kotlinx.html.div
import kotlinx.html.unsafe
import org.commonmark.parser.Parser
import org.commonmark.renderer.html.HtmlRenderer

fun FlowContent.markdownDocument(resourceName: String) {
    val content = javaClass.classLoader.getResourceAsStream(resourceName)!!.reader().readText()

    val document = Parser.builder()
        .build()
        .parse(content)

    val html = HtmlRenderer.builder()
        .build()
        .render(document)

    div("prose") {
        unsafe {
            raw(html)
        }
    }
}