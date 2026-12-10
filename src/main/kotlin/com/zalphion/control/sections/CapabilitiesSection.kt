package com.zalphion.control.sections

import com.zalphion.control.lib.HtmlAriaRole
import com.zalphion.control.lib.alpineOnClick
import com.zalphion.control.lib.ariaRole
import com.zalphion.control.lib.xData
import com.zalphion.control.lib.xShow
import com.zalphion.control.model.LinkData
import com.zalphion.control.templates.featureDetails
import com.zalphion.control.templates.featureHeader
import kotlinx.html.*

fun FlowContent.capabilitiesSection() {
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
                            subtitle = "with Advanced Targeting Rules",
                            iconClass = "bi bi-flag"
                        ) {
                            alpineOnClick("selected = 'flags'")
                        }
                    }
                    li("nav-item") {
                        ariaRole = HtmlAriaRole.Presentation
                        featureHeader(
                            title = "Application Properties",
                            subtitle = "Remote Config for your Apps",
                            iconClass = "bi bi-wrench"
                        ) {
                            alpineOnClick("selected = 'properties'")
                        }
                    }
                    li("nav-item") {
                        ariaRole = HtmlAriaRole.Presentation
                        featureHeader(
                            title = "Self-Hosting",
                            subtitle = "Take Full Control",
                            iconClass = "bi bi-server"
                        ) {
                            alpineOnClick("selected = 'hosted'")
                        }
                    }
                    li("nav-item") {
                        ariaRole = HtmlAriaRole.Presentation
                        featureHeader(
                            title = "Free Tier",
                            subtitle = "Evaluate all features with no time limit",
                            iconClass = "bi bi-gift"
                        ) {
                            alpineOnClick("selected = 'free'")
                        }
                    }
                    li("nav-item") {
                        ariaRole = HtmlAriaRole.Presentation
                        featureHeader(
                            title = "Planned Features",
                            subtitle = "Help us Prioritize",
                            iconClass = "bi bi-lightbulb"
                        ) {
                            alpineOnClick("selected = 'planned'")
                        }
                    }
                }
            }
        }

        div("col-lg-9") {
            div("tab-content") {
                featureDetails(
                    title = "Feature Flags",
                    description = "Make releases safer and faster.  Control who gets new features, and when.",
                    details = listOf(
                        "Variants (e.g. legacy, new, alternate)",
                        "Audiences",
                        "Overrides",
                    )
                ) {
                    xShow = "selected == 'flags'"
                }
                featureDetails(
                    title = "Application Properties",
                    description = "Subscribe your application to config changes.  Make updates quickly and without interruption",
                    details = listOf(
                        "Define a schema per application, with values per environment",
                        "Fully Typed",
                        "Version history with rollback"
                    )
                ) {
                    xShow = "selected == 'properties'"
                }
                featureDetails(
                    title = "Self-Hosting",
                    description = "Take full control of access and availability for your server.  Available for all tiers.",
                    details = listOf(
                        "Multiple Teams per server",
                        "Single Docker image",
                        "Log in with Google, Microsoft, GitHub, or GitLab",
                        "Optional SMTP Integration",
                        "Use Postgres or SQLite"
                    )
                ) {
                    xShow = "selected == 'hosted'"
                }
                featureDetails(
                    title = "Free Tier",
                    description = "Evaluate all features with no time limit.",
                    details = listOf(
                        "Limited to 4 flags and 2 properties",
                        "No environment nor application limit",
                        "No SDK limit"
                    )
                ) {
                    xShow = "selected == 'free'"
                }
                featureDetails(
                    title = "Upcoming Features",
                    details = listOf(
                        "Public API & CLI",
                        "SSO (Open ID Connect)",
                        "Client-Side Flags",
                        "And more..."
                    ),
                    actionLink = LinkData(
                        label = "Vote on Features",
                        uri = "https://github.com/Zalphion/Controwl-Server/issues/views/MDQ6VmlldzM5MjYw",
                        iconClass = "bi bi-star"
                    )
                ) {
                    xShow = "selected == 'planned'"
                }
            }
        }
    }
}