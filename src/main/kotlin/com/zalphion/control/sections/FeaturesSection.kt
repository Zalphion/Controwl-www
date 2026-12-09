package com.zalphion.control.sections

import com.zalphion.control.lib.HtmlAriaRole
import com.zalphion.control.lib.alpineOnClick
import com.zalphion.control.lib.ariaRole
import com.zalphion.control.lib.xData
import com.zalphion.control.lib.xShow
import com.zalphion.control.model.SectionId
import com.zalphion.control.templates.featureDetails
import com.zalphion.control.templates.featureHeader
import kotlinx.html.*

fun FlowContent.featuresSection() {
    div("row g-4") {
        xData = "{ selected: 'flags' }"

        div("col-lg-3") {
            div("sidebar-nav") {
                ul("nav nav-pills flex-column") {
                    ariaRole = HtmlAriaRole.TabList

                    li("nav-item") {
                        ariaRole = HtmlAriaRole.Presentation
                        featureHeader(
                            title = "Feature Flags",
                            subtitle = "Make Releases Intentional"
                        ) {
                            alpineOnClick("selected = 'flags'")
                        }
                    }
                    li("nav-item") {
                        ariaRole = HtmlAriaRole.Presentation
                        featureHeader(
                            title = "Application Properties",
                            subtitle = "Remote Config"
                        ) {
                            alpineOnClick("selected = 'properties'")
                        }
                    }
                    li("nav-item") {
                        ariaRole = HtmlAriaRole.Presentation
                        featureHeader(
                            title = "Self-Hosting",
                            subtitle = "Fully control access and availability"
                        ) {
                            alpineOnClick("selected = 'hosted'")
                        }
                    }
                }
            }
        }

        div("col-lg-9") {
            div("tab-content") {
                featureDetails(
                    title = "Feature Flags",
                    description = "Advanced Targeting Rules",
                    details = listOf(
                        "Audiences",
                        "Subject Overrides",
                        "Boolean Logic Subject Attributes"
                    )
                ) {
                    xShow = "selected == 'flags'"
                }
                featureDetails(
                    title = "Application Properties",
                    description = "Subscribe your application to configuration changes; make updates quickly and without interruption"
                ) {
                    xShow = "selected == 'properties'"
                }
                featureDetails(
                    title = "Self-Hosting",
                    description = "Fully control access and availability"
                ) {
                    xShow = "selected == 'hosted'"
                }
            }
        }
    }
}