package com.zalphion.control.sections

import com.zalphion.control.lib.HtmlAriaRole
import com.zalphion.control.lib.alpineOnClick
import com.zalphion.control.lib.ariaRole
import com.zalphion.control.lib.xData
import com.zalphion.control.templates.buildButton
import com.zalphion.control.templates.panelCard
import com.zalphion.control.templates.listBuilder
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
            panelCard("Feature Flags") {
                showExpression("selected === 'flags'")
                body {
                    p {
                        +"Make releases safer and faster.  Control who gets new features, and when."
                    }
                    listBuilder {
                        item("Variant-Based")
                        item("Audiences")
                        item("Overrides")
                    }
                }
            }
            panelCard("Application Properties") {
                showExpression("selected === 'properties'")
                body {
                    p {
                        +"Subscribe your application to config changes.  Make updates quickly and without interruption"
                    }
                    listBuilder {
                        item("Define a schema per application, with values per environment")
                        item("Fully Typed")
                        item("Version history with rollback")
                    }
                }
            }
            panelCard("Self-Hosting") {
                showExpression("selected === 'hosted'")
                body {
                    p {
                        +"Take full control of access and availability for your server.  Available for all tiers."
                    }
                    listBuilder {
                        item("Multiple Teams per server")
                        item("Single Docker image")
                        item("Log in with Google, Microsoft, GitHub, or GitLab")
                        item("Optional SMTP Integration")
                        item("Use Postgres or SQLite")
                    }
                }
            }
            panelCard("Free Tier") {
                showExpression("selected === 'free'")
                body {
                    p {
                        +"Evaluate all features with no time limit."
                    }
                    listBuilder {
                        item("Limited to 4 flags and 2 properties")
                        item("No environment nor application limit")
                        item("No SDK limit")
                    }
                }
            }
            panelCard("Planned Features") {
                showExpression("selected === 'planned'")
                badge {
                    buildButton(
                        text = "Feature Requests",
                        target = "_blank",
                        uri = "https://github.com/Zalphion/Controwl-Server/issues/views/MDQ6VmlldzM5MjYw",
                        iconClass = "bi bi-github"
                    )
                }
                body {
                    listBuilder {
                        item("Public API & CLI")
                        item("SSO (Open ID Connect)")
                        item("Client-Side Flags")
                        item("And more...")
                    }
                }
            }
        }
    }
}