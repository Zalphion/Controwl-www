package com.zalphion.control

import kotlinx.html.*
import java.math.BigDecimal

private const val FLAG_HOSTED = "hosted"

fun FlowContent.pricingSection() = div("pricing-toggle-container text-center mb-5") {
    xData = "{ $FLAG_HOSTED: false }"

    div("pricing-toggle d-inline-flex align-items-center gap-3") {
        span {
            alpineClasses("active" to "!$FLAG_HOSTED")
            +"Cloud"
        }
        label("switch m-0") {
            input(InputType.checkBox) {
                attributes["aria-label"] = "Edition"
                xModel = FLAG_HOSTED
            }
            span("slider")
        }
        span {
            alpineClasses("active" to FLAG_HOSTED)
            +"Hosted"
        }
    }

    xIf(FLAG_HOSTED) {
        p { +"Host on your own network. Take full control of access and availability." }
    }.orElse {
        p { +"Let us do the heavy lifting for you. Simple and efficient." }
    }

    xIf(FLAG_HOSTED) {
        div("row g-3 justify-content-center") {
            price(
                name = "Free",
                description = "Yours to Keep Forever",
                price = BigDecimal.ZERO,
                features = listOf(
                    "4 Feature Flags",
                    "2 Properties",
                    "Unlimited Audit Log Retention",
                    "Best-Effort Support"
                )
            )
            price(
                name = "Standard",
                description = "Unlock Unlimited Access",
                price = "80".toBigDecimal(),
                recommended = true,
                features = listOf(
                    "Unlimited Feature Flags",
                    "Unlimited Properties",
                    "Unlimited Audit Log Retention",
                    "Standard Support"
                )
            )
            price(
                name = "Ultimate",
                description = "For Larger Teams with More Requirements",
                price = "160".toBigDecimal(),
                features = listOf(
                    "Unlimited Feature Flags",
                    "Unlimited Properties",
                    "Unlimited Audit Log Retention",
                    "Priority Support"
                )
            )
        }
    }.orElse {
        div("row g-3 justify-content-center") {
            price(
                name = "Free",
                description = "No Credit Card Required",
                price = BigDecimal.ZERO,
                features = listOf(
                    "4 Feature Flags",
                    "2 Properties",
                    "7 Day Audit Log Retention",
                    "Best-Effort Support"
                )
            )
            price(
                name = "Standard",
                description = "Unlock Unlimited Access",
                price = "100".toBigDecimal(),
                recommended = true,
                features = listOf(
                    "Unlimited Feature Flags",
                    "Unlimited Properties",
                    "30 Day Audit Log Retention",
                    "Standard Support"
                )
            )
            price(
                name = "Ultimate",
                description = "For Larger Teams with More Requirements",
                price = "200".toBigDecimal(),
                features = listOf(
                    "Unlimited Feature Flags",
                    "Unlimited Properties",
                    "365 Day Audit Log Retention",
                    "Priority Support"
                )
            )
        }
    }
}

private fun FlowContent.price(
    name: String,
    description: String,
    price: BigDecimal,
    features: List<String>,
    recommended: Boolean = false
) = div("col-lg-4 col-md-6") {
    article("plan-card h-100") {
        if (recommended) {
            classes += "recommended"
            div("recommended-tag") {
                +"Recommended"
            }
        }

        div("plan-header") {
            span("plan-label") {
                +name
            }
            div("plan-price") {
                span("amount") {
                    sup { +"€" }
                    +price.toString()
                }
                span("billing") {
                    +"per month"
                }
            }
            p { +description }
        }
        div("plan-body") {
            p("features-heading") {
                +"Includes:"
            }
            ul("checklist list-unstyled") {
                for (feature in features) {
                    li {
                        i("bi bi-check2")
                        +feature
                    }
                }
            }
        }
        div("plan-footer") {
            a(classes = "btn") {
                classes += if (recommended) "btn-plan-primary" else "btn-plan-secondary"
                href = APP_URI
                +"Get Started"
            }
        }
    }
}