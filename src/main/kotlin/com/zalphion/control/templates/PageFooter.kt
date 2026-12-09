package com.zalphion.control.templates

import com.zalphion.control.CORPORATION_NAME
import com.zalphion.control.model.LinkData
import kotlinx.html.*

fun BODY.pageFooter(vararg links: LinkData) = footer("container") {
    div("row gy-3") {
        div("col-md-6 order-2 order-md-1") {
            strong("copyright") {
                +"© ${CORPORATION_NAME.trimEnd('.')}"
            }
        }

        div("col-md-6 order-1 order-md-2") {
            div("links") {
                for (link in links) {
                    a(href = link.uri) {
                        target = "_blank"

                        if (link.iconClass != null) {
                            i("me-2 ${link.iconClass}")
                        }
                        +link.label
                    }
                }
            }
        }
    }
}