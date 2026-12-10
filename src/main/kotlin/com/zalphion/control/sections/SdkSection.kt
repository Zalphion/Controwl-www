package com.zalphion.control.sections

import com.zalphion.control.Availability
import com.zalphion.control.lib.cssStyle
import com.zalphion.control.templates.statusTile
import kotlinx.html.*

fun FlowContent.sdkSection() {
    div {
        style = cssStyle(
            "display" to "grid",
            "grid-template-columns" to "repeat(auto-fit, minmax(250px, 1fr))",
            "gap" to "1rem"
        )

        a(href = "https://github.com/Zalphion/Controwl-sdk-jvm") {
            target = "_blank"
            statusTile(
                title = "Kotlin / Java (JVM)",
                iconUrl = "/static/img/icon-kotlin.svg",
                badge = null
            )
        }
        a(href = "https://github.com/Zalphion/Controwl-sdk-python") {
            target = "_blank"
            statusTile(
                title = "Python",
                iconUrl = "/static/img/icon-python.svg",
                badge = Availability.InDevelopment.asBadge()
            )
        }
        a(href = "https://github.com/Zalphion/Controwl-sdk-go") {
            target = "_blank"
            statusTile(
                title = "Go",
                iconUrl = "/static/img/icon-go.svg",
                badge = Availability.Planned.asBadge()
            )
        }
        statusTile(
            title = "TypeScript / JavaScript (Node)",
            iconUrl = "/static/img/icon-ts.svg",
            badge = Availability.Planned.asBadge()
        )
        a(href = "https://github.com/Zalphion/Controwl-Server/issues/12") {
            target = "_blank"
            statusTile(
                title = "Rust",
                iconUrl = "/static/img/icon-rust.svg",
                badge = Availability.Vote.asBadge()
            )
        }
        a(href = "https://github.com/Zalphion/Controwl-Server/issues/14") {
            target = "_blank"
            statusTile(
                title = "F# (.NET)",
                iconUrl = "/static/img/icon-dotnet.svg",
                badge = Availability.Vote.asBadge()
            )
        }
        a(href = "https://github.com/Zalphion/Controwl-Server/issues/13") {
            target = "_blank"
            statusTile(
                title = "Dart",
                iconUrl = "/static/img/icon-dart.svg",
                badge = Availability.Vote.asBadge()
            )
        }
    }
}