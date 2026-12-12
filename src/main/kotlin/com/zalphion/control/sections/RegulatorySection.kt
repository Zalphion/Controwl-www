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

fun FlowContent.regulatorySection() = div("row g-4") {
    xData = "{ selected: 'noslop' }"

    div("col-lg-3") {
        div("sidebar-nav") {
            ul("nav nav-pills flex-column") {
                ariaRole = HtmlAriaRole.TabList

                li("nav-item") {
                    ariaRole = HtmlAriaRole.Presentation
                    navLink(
                        title = "AI Policy",
                        iconClass = "bi bi-emoji-dizzy"
                    ) {
                        alpineOnClick("selected = 'noslop'")
                    }
                }
                li("nav-item") {
                    ariaRole = HtmlAriaRole.Presentation
                    navLink(
                        title = "Terms of Service",
                        iconClass = "bi bi-file-earmark-text"
                    ) {
                        alpineOnClick("selected = 'terms'")
                    }
                }
                li("nav-item") {
                    ariaRole = HtmlAriaRole.Presentation
                    navLink(
                        title = "Privacy Policy",
                        iconClass = "bi bi-file-lock"
                    ) {
                        alpineOnClick("selected = 'privacy'")
                    }
                }
            }
        }
    }

    div("col-lg-9") {
        div("tab-content") {
            style = "display: grid;"
            panelCard("AI Policy") {
                card {
                    style = "grid-area: 1 / 1;"
                    attributes["x-bind:class"] = "selected === 'noslop' ? 'visible z-1' : 'invisible pe-none z-0'"
                }
                badge {
                    a(href = "https://brainmade.org", classes = "btn-secondary") {
                        target = "_blank"
                        img {
                            src = "/static/img/logo-brainmade.svg"
                            height = "32"
                        }
                    }
                }
                body {
                    p {
                        +"""Zalphion was founded partly in response to the systematic eradication of the Software Engineering profession.
Like most people, we use it to make work easier, but don't tolerate any vibe coding, or Agenetic "Engineering".
Almost all work is performed by hand, where AI assists only with small isolated queries."""
                    }

                    strong { +"For Example:" }
                    listBuilder("bi bi-check2 text-success") {
                        item("Do you see any race conditions in this caching filter?")
                        item("Why is this div not centered?")
                        item("I'm contemplating eliminating Flyway in order to exclude it's reflection and transitive bloat")
                    }

                    strong("mt-4") { +"But Not:" }
                    listBuilder("bi bi-x text-danger") {
                        item("You are a Staff Engineer at a Fortune 500 Company.  Build an SDK endpoint to return pre-processed flag specifications")
                        item("Build a page to configure the targeting rules for a flag.  Make no mistakes.")
                        item("Write the unit tests and fix any bugs that appear.  Catch all corner-cases.")
                    }
                }
            }
            panelCard("Terms of Service") {
                card {
                    style = "grid-area: 1 / 1;"
                    attributes["x-bind:class"] = "selected === 'terms' ? 'visible z-1' : 'invisible pe-none z-0'"
                }
                badge {
                    buildButton(
                        text = "Read Full Document",
                        secondary = true,
                        uri = "/terms.html"
                    )
                }
                body {
                    listBuilder {
                        with {
                            li { // wrap by element if necessary, not within the element
                                i("bi bi-check2")
                                div("d-flex flex-wrap") {
                                    span("me-1") { // text needs a span or else it's an anonymous flex item
                                        +"Currently provided \"as-is\".  Vote for and comment on the "
                                    }
                                    a(
                                        href = "https://github.com/Zalphion/Controwl-Server/issues/16",
                                        classes = "text-nowrap"
                                    ) {
                                        target = "_blank"
                                        i("bi bi-github me-1")
                                        +"SLA Feature Request"
                                    }
                                }
                            }
                        }
                        item("Each SDK takes great care to insolate your application from faults")
                        item("You retain full ownership of the data you submit")
                        item("Cancel at any time for a pro-rated refund")
                        item("Paid Entitlements on the Self-Hosted Edition require activation with a cloud team.")
                    }
                }
            }
            panelCard("Privacy Policy") {
                card {
                    style = "grid-area: 1 / 1;"
                    attributes["x-bind:class"] = "selected === 'privacy' ? 'visible z-1' : 'invisible pe-none z-0'"
                }
                badge {
                    buildButton(
                        text = "Read Full Document",
                        secondary = true,
                        uri = "/privacy.html"
                    )
                }
                body {
                    listBuilder {
                        item("We do not sell your data")
                        item("We use only essential cookies")
                        item("Our servers and data are located in Canada, but we operate a worldwide CDN")
                        item("Data is encrypted at rest and in transit over the public internet")
                        item("We use Paddle as our Billing Service, and share only the legally necessary data")
                        item("Deleted resources have their data removed from active systems immediately")
                        item("Self-Hosted Deployments share only the data necessary for licencing")
                    }
                }
            }
        }
    }
}