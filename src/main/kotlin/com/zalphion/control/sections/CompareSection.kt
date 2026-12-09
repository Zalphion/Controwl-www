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
                    a(href = "https://configcat.com") {
                        img {
                            src = "/static/img/logo-configcat.svg"
                            height = "32px"
                        }
                    }
                },
                freePlan = "Generous, but subject to a 2 environment limit",
                pricing = "Mostly flat and very affordable.  Watch out for usage and application limits",
                selfHosted = "Available for the enterprise plan only",
                sdks = "Rich, but many framework-specific duplicates",
            ) {
                +"Highly affordable, with ergonomic targeting rules, and thoughtfully curated capabilities.  But flag and property organization is awkward and unintuitive"
            }
        }
        div("col-lg-6") {
            competitorCard(
                header = {
                    a(href = "https://launchdarkly.com") {
                        img {
                            src = "/static/img/logo-launch-darkly.svg"
                            height = "32px"
                        }
                    }
                },
                freePlan = "Hamstrung by the client limit; maximum 5 across all environments and developers",
                pricing = "Cheap to get started, but scales heavily with instances and end-users",
                selfHosted = "Not available",
                sdks = "Extensive"
            ) {
                +"Supports instantaneous updates, with a feature set unparallelled in scope.  But it's expensive for microservices, or for products with many low-value users"
            }
        }
    }
    div("row gy-4 mt-2") {
        div("col-lg-6") {
            competitorCard(
                header = {
                    a(href = "https://www.getunleash.io") {
                        img {
                            src = "/static/img/logo-unleash.svg"
                            height = "32px"
                        }
                    }
                },
                freePlan = "Great, unless you need more than a single application and 2 environments",
                pricing = "Pay per seat.  Can get expensive for wide teams and encourages account sharing",
                selfHosted = "Available at any tier, potentially barring seat minimums",
                sdks = "Most platforms"
            ) {
                +"Great for self-hosting, and the cloud version supports a local proxy to mitigate availability concerns."
                +"But variants are tacked on and awkward to use, and the \"open source\" version imposes commercial resource limits"
            }
        }
        div("col-lg-6") {
            competitorCard(
                header = {
                    div("d-flex align-items-center gap-2") { // hack to work against the original icon-badge alignment of the theme
                        img {
                            src = "/static/img/icon.svg"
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
                    a(classes = "btn btn-dark") {
                        href = APP_URI
                        +"Get Started"
                    }
                }
            ) {
                +"Has the simplest self-hosting with sqlite mode, and has the flattest pricing."
                +"But its SDK and enterprise support is limited, and local authentication is not supported nor planned."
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
    content = critique,
    features = listOf(
        { strong { +"Free Plan: " }; +freePlan },
        { strong { +"Pricing: " }; +pricing },
        { strong { +"Self-Hosted: " }; +selfHosted },
        { strong { +"SDKs: " }; +sdks },
    ),
    action = action
)