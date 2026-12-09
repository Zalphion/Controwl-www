package com.zalphion.control.templates

import com.zalphion.control.model.BadgeData
import kotlinx.html.*

fun FlowContent.statusTile(
    title: String,
    iconUrl: String,
    badge: BadgeData? = null
) = div("col-lg-3 col-md-6") {
    div("status-tile") {
        div("tile-icon") {
            img {
                src = iconUrl
                height = "32px"
            }
        }
        div("tile-content") {
            h4 { +title }
            badge?.render(this)
        }
    }
}