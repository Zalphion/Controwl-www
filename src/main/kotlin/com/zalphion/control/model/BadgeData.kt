package com.zalphion.control.model

import kotlinx.html.FlowContent
import kotlinx.html.span

data class BadgeData(
    val text: String,
    val background: Background
) {
    fun render(flow: FlowContent) {
        flow.span("badge ${background.cssClass}") {
            +text
        }
    }
}

enum class Background(val cssClass: String) {
    Primary("bg-primary"),
    Secondary("bg-secondary"),
    Success("bg-success"),
    Danger("bg-danger"),
    Warning("bg-warning text-dark"),
    Info("bg-info text-dark"),
    Light("bg-light text-dark"),
    Dark("bg-dark")
}