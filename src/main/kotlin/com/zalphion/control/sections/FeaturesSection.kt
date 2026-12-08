package com.zalphion.control.sections

import com.zalphion.control.model.SectionId
import com.zalphion.control.templates.featureDetails
import com.zalphion.control.templates.featureHeader
import kotlinx.html.*

fun FlowContent.featuresSection() {
    val sectionFlags = SectionId("flags")
    val sectionProperties = SectionId("properties")
    val sectionHosted = SectionId("hosted")

    div("row g-4") {
        div("col-lg-3") {
            div("sidebar-nav") {
                ul("nav nav-pills flex-column") {
                    role = "tablist"

                    li("nav-item") {
                        role = "presentation"
                        featureHeader(
                            detailsId = sectionFlags,
                            title = "Feature Flags",
                            subtitle = "Make Releases Intentional",
                            active = true
                        )
                    }
                    li("nav-item") {
                        role = "presentation"
                        featureHeader(
                            detailsId = sectionProperties,
                            title = "Application Properties",
                            subtitle = "Remote Config"
                        )
                    }
                    li("nav-item") {
                        role = "presentation"
                        featureHeader(
                            detailsId = sectionHosted,
                            title = "Self-Hosting",
                            subtitle = "Fully control access and availability"
                        )
                    }
                }
            }
        }

        div("col-lg-9") {
            div("tab-content") {

                featureDetails(
                    detailsId = sectionFlags,
                    title = "Feature Flags",
                    description = "Advanced Targeting Rules",
                    details = listOf(
                        "Audiences",
                        "Subject Overrides",
                        "Boolean Logic Subject Attributes"
                    ),
                    active = true
                )
                featureDetails(
                    detailsId = sectionProperties,
                    title = "Application Properties",
                    description = "Subscribe your application to configuration changes; make updates quickly and without interruption"
                )
                featureDetails(
                    detailsId = sectionHosted,
                    title = "Self-Hosting",
                    description = "Fully control access and availability"
                )
            }
        }
    }
}