package com.zalphion.control.templates

import com.zalphion.control.APP_NAME
import com.zalphion.control.CORPORATION_NAME
import com.zalphion.control.model.LinkData
import com.zalphion.control.model.NavData
import com.zalphion.control.TAGLINE
import kotlinx.html.*

fun BODY.pageFooter(
    socialLinks: List<LinkData>,
    navs: List<NavData>
) = footer("footer") {
    id = "footer"

    div("container footer-top") {
        div("row gy-4") {
            div("col-lg-3 col-md-6 footer-info") {
                a(classes = "logo d-flex align-items-center mb-4") {
                    href = "index.html"
                    span("sitename") {
                        +APP_NAME
                    }
                }

                p { +TAGLINE }

                if (socialLinks.isNotEmpty()) {
                    socialLinks(socialLinks)
                }
            }

            for (nav in navs) {
                nav(nav)
            }
        }
    }

    div("container footer-bottom") {
        div("row gy-3") {
            div("col-md-6 order-2 order-md-1") {
                div("copyright") {
                    p {
                        +"© "
                        span { +"Copyright" }
                        +" "
                        strong("sitename") {
                            +CORPORATION_NAME.trimEnd('.')
                        }
                        +". All Rights Reserved."
                    }
                }
            }

            div("col-md-6 order-1 order-md-2") {
                div("legal-links") {
                    a(href = "terms.html") { +"Terms of Service" }
                    a(href = "ai.html") { +"AI Policy" }
                    a(href = "privacy.html") { +"Privacy Policy" }
                }
            }
        }
    }
}

private fun FlowContent.socialLinks(links: List<LinkData>) {
    div("social-links d-flex mt-4") {
        for ((label, uri, iconClass) in links) {
            a(href = uri) {
                attributes["aria-label"] = label
                if (iconClass != null) {
                    i(iconClass)
                }
            }
        }
    }
}

private fun FlowContent.nav(nav: NavData) {
    div("col-lg-2 col-md-6 footer-links") {
        h4 { +nav.name }
        ul {
            for ((label, uri) in nav.links) {
                li {
                    a(href = uri) {
                        +label
                    }
                }
            }
        }
    }
}