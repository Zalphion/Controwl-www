package com.zalphion.control.templates

import com.zalphion.control.model.SectionId
import kotlinx.html.*

fun FlowContent.pageSection(
    sectionId: SectionId,
    title: String,
    subtitle: String? = null,
    block: DIV.() -> Unit
) = section("section") {
    id = sectionId.value
    classes += sectionId.value

    div("container section-title") {

        h2 { +title }
        if (subtitle != null) {
            p { +subtitle }
        }
    }

    div("container", block = block)
}