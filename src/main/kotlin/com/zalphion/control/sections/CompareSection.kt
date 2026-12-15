package com.zalphion.control.sections

import com.zalphion.control.APP_NAME
import com.zalphion.control.APP_URI
import com.zalphion.control.templates.capabilityCard
import kotlinx.html.*

fun FlowContent.compareSection() {
    div("row gy-4") {
        div("col-lg-6") {
            competitorCard(
                header = {
                    img {
                        src = "/static/img/logo-configcat.svg"
                        height = "32px"
                    }
                },
                freePlan = "Generous, but subject to a 2 environment limit",
                pricing = "Mostly flat and very affordable.  Watch out for usage and application limits",
                selfHosted = "Available for the enterprise plan only",
                sdks = "Rich, but many framework-specific duplicates",
                action = {
                    a(classes = "btn-secondary") {
                        target = "_blank"
                        href = "https://configcat.com"
                        +"Compare Further"
                    }
                }
            ) {
                +"Highly affordable, with ergonomic targeting rules, and thoughtfully curated capabilities.  Flag and property organization seems uncomfortable and unintuitive."
            }
        }
        div("col-lg-6") {
            competitorCard(
                header = {
                    img {
                        src = "/static/img/logo-launch-darkly.svg"
                        height = "32px"
                    }
                },
                freePlan = "Hamstrung by the client limit; maximum 5 across all environments and developers",
                pricing = "Cheap to get started, but scales heavily with instances and end-users",
                selfHosted = "Not available.  Proxy Only.",
                sdks = "Extensive Catalog",
                action = {
                    a(classes = "btn-secondary") {
                        target = "_blank"
                        href = "https://launchdarkly.com"
                        +"Compare Further"
                    }
                }
            ) {
                +"Supports instantaneous updates, with a feature set unparallelled in scope.  Watch out for the steep price curve."
            }
        }
    }
    div("row gy-4 mt-2") {
        div("col-lg-6") {
            competitorCard(
                header = {
                    img {
                        src = "/static/img/logo-unleash.svg"
                        height = "32px"
                    }
                },
                freePlan = "Great, unless you need more than a single application and 2 environments",
                pricing = "Pay per seat.  Can get expensive for wide teams and encourages account sharing",
                selfHosted = "Available at any tier, potentially barring seat minimums",
                sdks = "Most platforms",
                action = {
                    a(classes = "btn-secondary") {
                        target = "_blank"
                        href = "https://www.getunleash.io"
                        +"Compare Further"
                    }
                }
            ) {
                +"Great for self-hosting, and the cloud version supports a local proxy to mitigate availability concerns.  Variants feel very tacked on and difficult to use."
            }
        }
        div("col-lg-6") {
            competitorCard(
                header = {
                    div("d-flex align-items-center gap-2") { // hack to work against the original icon-badge alignment of the theme
                        img {
                            src = "/static/img/icon-controwl-light.svg"
                            height = "32px"
                        }
                        h3("mb-0") {
                            +APP_NAME
                        }
                    }
                },
                freePlan = "Limited flags, but no classification limits that might block testing",
                pricing = "Completely flat and affordable pricing",
                selfHosted = "Available at any tier, plus unlimited audit log retention",
                sdks = "Major modern platforms",
                action = {
                    a(classes = "btn-primary") {
                        target = "_blank"
                        href = APP_URI
                        +"Get Started"
                    }
                }
            ) {
                +"Completely flat pricing and simple to self-host.  Its SDK and enterprise support is limited."
            }
        }
    }
}

private fun FlowContent.competitorCard(
    header: DIV.() -> Unit,
    freePlan: String,
    pricing: String,
    selfHosted: String,
    sdks: String,
    action: (DIV.() -> Unit)? = null,
    critique: P.() -> Unit
) = capabilityCard(
    header = header,
    content = {
        p(block = critique)

        ul("list-group list-group-flush") {
            li("list-group-item") {
                div("fw-bold") {
                    +"Free Plan"
                }
                +freePlan
            }
            li("list-group-item") {
                div("fw-bold") {
                    +"Pricing"
                }
                +pricing
            }
            li("list-group-item") {
                div("fw-bold") {
                    +"Self-Hosted"
                }
                +selfHosted
            }
            li("list-group-item") {
                div("fw-bold") {
                    +"SDKs"
                }
                +sdks
            }
        }
    },
    action = action
)