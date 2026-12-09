package com.zalphion.control.sections

import com.zalphion.control.PolishLevel
import com.zalphion.control.model.Background
import com.zalphion.control.model.BadgeData
import com.zalphion.control.templates.statusTile
import kotlinx.html.*

fun FlowContent.sdkSection() {
    div("row g-3 mt-2") {
        sdkTile(
            name = "Java/Kotlin (JVM)",
            sdkUri = "https://github.com/Zalphion/Controwl-sdk-jvm",
            iconUri = "/assets/img/icon-kotlin.svg",
            polishLevel = PolishLevel.Elite
        )
    }
    div("row g-3 mt-2") {
        sdkTile(
            name = "Python",
            sdkUri = "https://github.com/Zalphion/Controwl-sdk-python",
            iconUri = "/assets/img/icon-python.svg",
            polishLevel = PolishLevel.Standard
        )
    }
    div("row g-3 mt-2") {
        sdkTile(
            name = "Go",
            sdkUri = "https://github.com/Zalphion/Controwl-sdk-go",
            iconUri = "/assets/img/icon-go.svg",
            polishLevel = PolishLevel.Essential
        )
    }

}

private fun FlowContent.sdkTile(
    name: String,
    sdkUri: String,
    iconUri: String,
    polishLevel: PolishLevel
) = a(href = sdkUri) {
    statusTile(
        title = name,
        iconUrl = iconUri,
        badge = BadgeData(
            text = polishLevel.toString(),
            background = when(polishLevel) {
                PolishLevel.Essential -> Background.Light
                PolishLevel.Standard -> Background.Info
                PolishLevel.Elite -> Background.Primary
            }
        )
    )
}

