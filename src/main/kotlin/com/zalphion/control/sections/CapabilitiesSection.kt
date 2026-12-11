package com.zalphion.control.sections

import com.zalphion.control.lib.HtmlAriaRole
import com.zalphion.control.lib.alpineOnClick
import com.zalphion.control.lib.ariaRole
import com.zalphion.control.lib.xData
import com.zalphion.control.model.LinkData
import com.zalphion.control.templates.panelCard
import com.zalphion.control.templates.navLink
import kotlinx.html.*

fun FlowContent.capabilitiesSection() = div("row g-4") {
    xData = "{ selected: 'flags' }"

    div("col-lg-3") {
        div("sidebar-nav") {
            ul("nav nav-pills flex-column") {
                ariaRole = HtmlAriaRole.TabList

                li("nav-item") {
                    ariaRole = HtmlAriaRole.Presentation
                    navLink(
                        title = "Feature Flags",
                        subtitle = "with Advanced Targeting Rules",
                        iconClass = "bi bi-flag"
                    ) {
                        alpineOnClick("selected = 'flags'")
                    }
                }
                li("nav-item") {
                    ariaRole = HtmlAriaRole.Presentation
                    navLink(
                        title = "Application Properties",
                        subtitle = "Remote Config for your Apps",
                        iconClass = "bi bi-wrench"
                    ) {
                        alpineOnClick("selected = 'properties'")
                    }
                }
                li("nav-item") {
                    ariaRole = HtmlAriaRole.Presentation
                    navLink(
                        title = "Self-Hosting",
                        subtitle = "Take Full Control",
                        iconClass = "bi bi-server"
                    ) {
                        alpineOnClick("selected = 'hosted'")
                    }
                }
                li("nav-item") {
                    ariaRole = HtmlAriaRole.Presentation
                    navLink(
                        title = "Free Tier",
                        subtitle = "Evaluate all features with no time limit",
                        iconClass = "bi bi-gift"
                    ) {
                        alpineOnClick("selected = 'free'")
                    }
                }
                li("nav-item") {
                    ariaRole = HtmlAriaRole.Presentation
                    navLink(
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
            panelCard(
                title = "Feature Flags",
                showExpression = "selected === 'flags'",
                bullets = listOf(
                    "Variant-Based",
                    "Audiences",
                    "Overrides",
                )
            ) {
                p {
                    +"Make releases safer and faster.  Control who gets new features, and when."
                }
            }
            panelCard(
                title = "Application Properties",
                showExpression = "selected === 'properties'",
                bullets = listOf(
                    "Define a schema per application, with values per environment",
                    "Fully Typed",
                    "Version history with rollback"
                )
            ) {
                p {
                    +"Subscribe your application to config changes.  Make updates quickly and without interruption"
                }
            }
            panelCard(
                title = "Self-Hosting",
                showExpression = "selected === 'hosted'",
                bullets = listOf(
                    "Multiple Teams per server",
                    "Single Docker image",
                    "Log in with Google, Microsoft, GitHub, or GitLab",
                    "Optional SMTP Integration",
                    "Use Postgres or SQLite"
                )
            ) {
                p {
                    +"Take full control of access and availability for your server.  Available for all tiers."
                }
            }
            panelCard(
                title = "Free Tier",
                showExpression = "selected === 'free'",
                bullets = listOf(
                    "Limited to 4 flags and 2 properties",
                    "No environment nor application limit",
                    "No SDK limit"
                )
            ) {
                p {
                    +"Evaluate all features with no time limit."
                }
            }
            panelCard(
                title = "Upcoming Features",
                showExpression = "selected === 'planned'",
                bullets = listOf(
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
            )
        }
    }
}