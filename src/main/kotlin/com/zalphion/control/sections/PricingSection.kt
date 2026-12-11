package com.zalphion.control.sections

import com.zalphion.control.APP_URI
import com.zalphion.control.lib.alpineClasses
import com.zalphion.control.lib.alpineDebugXData
import com.zalphion.control.lib.ariaLabel
import com.zalphion.control.model.PaddleConfig
import com.zalphion.control.lib.xData
import com.zalphion.control.lib.xIf
import com.zalphion.control.lib.xInit
import com.zalphion.control.lib.xModel
import com.zalphion.control.lib.xText
import kotlinx.html.*

private const val FLAG_HOSTED = "hosted"

fun FlowContent.pricingSection(
    config: PaddleConfig,
    debug: Boolean = false,
) = div {
    xData = """{
        $FLAG_HOSTED: false,
        currencyCode: 'EUR',
        prices: {},
        getFormatter() {
            return new Intl.NumberFormat(undefined, { style: 'currency', currency: this.currencyCode })
        },
        getCurrencySymbol() {
            return this.getFormatter().formatToParts(0)
                .find(part => part.type === 'currency')?.value ?? this.currencyCode;
        },
        formatPrice(id) {
            const item = this.prices[id]
            if (!item) return null
            
            // Intl.NumberFormat handles correct decimal places (e.g. 0 decimals for JPY)
            const formatter = this.getFormatter()
            const decimalDigits = formatter.resolvedOptions().maximumFractionDigits
            const divisor = Math.pow(10, decimalDigits)
            const value = item.subtotal / divisor
            
            // Drop cents if it's a whole number, otherwise keep full fraction digits (e.g. 29 vs 29.50)
            const minFractionDigits = Number.isInteger(value) ? 0 : decimalDigits;
                
            return new Intl.NumberFormat(undefined, {
                minimumFractionDigits: minFractionDigits,
                maximumFractionDigits: decimalDigits
            }).format(value);
        }
    }"""
    xInit = """
        Paddle.Environment.set('${config.environment}')
        Paddle.Initialize({
            token: '${config.clientToken}'
        })
        
        Paddle.PricePreview({
            items: [
                { priceId: '${config.cloudStandardPriceId}', quantity: 1 },
                { priceId: '${config.cloudUltimatePriceId}', quantity: 1 },
                { priceId: '${config.hostedStandardPriceId}', quantity: 1 },
                { priceId: '${config.hostedUltimatePriceId}', quantity: 1 }
            ]
        }).then((result) => {
            const items = result.data.details.lineItems;
            for (item of items) {
                prices[item.price.id] = {
                    subtotal: item.totals.subtotal,
                    formatted: item.formattedTotals.subtotal
                }
            }
        }).catch((error) => {
            console.error(error)
        })
    """

    alpineDebugXData(debug = debug)

    div("text-center mb-5") {
        div("price-toggle d-inline-flex align-items-center gap-3") {
            span {
                alpineClasses("active" to "!$FLAG_HOSTED")
                +"Cloud"
            }
            label("switch m-0") {
                input(InputType.checkBox) {
                    ariaLabel = "Edition"
                    xModel = FLAG_HOSTED
                }
                span("slider")
            }
            span {
                alpineClasses("active" to FLAG_HOSTED)
                +"Hosted"
            }
        }

        div("mt-3") {
            xIf(FLAG_HOSTED) {
                p { +"Host on your own network. Take full control of access and availability." }
            }.orElse {
                p { +"Let us do the heavy lifting for you. Simple and efficient." }
            }
        }
    }

    xIf(FLAG_HOSTED) {
        div("row g-3 justify-content-center") {
            price(
                name = "Free",
                description = "Yours to Keep Forever",
                priceId = null,
                featuresHeading = "Includes:",
                features = listOf(
                    "4 Feature Flags",
                    "2 Properties",
                    "Unlimited Environments",
                    "Unlimited Audit Log Retention",
                    "Unlimited Seats",
                    "Best-Effort Support"
                )
            )
            price(
                name = "Standard",
                description = "Unlock Unlimited Access",
                priceId = config.hostedStandardPriceId,
                recommended = true,
                featuresHeading = "Everything in Free, plus:",
                features = listOf(
                    "Unlimited Feature Flags",
                    "Unlimited Properties",
                    "Standard Support"
                )
            )
            price(
                name = "Ultimate",
                description = "For Larger Teams with More Requirements",
                priceId = config.hostedUltimatePriceId,
                featuresHeading = "Everything in Standard, plus:",
                features = listOf(
                    "Priority Support"
                )
            )
        }
    }.orElse {
        div("row g-3 justify-content-center") {
            price(
                name = "Free",
                description = "No Credit Card Required",
                priceId = null,
                featuresHeading = "Includes:",
                features = listOf(
                    "4 Feature Flags",
                    "2 Properties",
                    "Unlimited Environments",
                    "7 Day Audit Log Retention",
                    "Unlimited Seats",
                    "Best-Effort Support"
                )
            )
            price(
                name = "Standard",
                description = "Unlock Unlimited Access",
                priceId = config.cloudStandardPriceId,
                recommended = true,
                featuresHeading = "Everything in Free, plus:",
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
                priceId = config.cloudUltimatePriceId,
                featuresHeading = "Everything in Standard, plus:",
                features = listOf(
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
    priceId: String?,
    featuresHeading: String,
    features: List<String>,
    recommended: Boolean = false
) = div("col-lg-4 col-md-6") {
    article("price-card h-100") {
        if (recommended) {
            classes += "recommended"
            div("recommended-tag") {
                +"Recommended"
            }
        }

        div("price-header") {
            span("price-label") {
                +name
            }
            div("price") {
                span("amount") {
                    sup {
                        xText = "getCurrencySymbol()"
                    }
                    if (priceId != null) {
                        xIf("prices['$priceId']") {
                            span {
                                xText = "formatPrice('$priceId')"
                            }
                        } orElse {
                            span("placeholder-wave") {
                                span("placeholder col-4")
                            }
                        }
                    } else {
                        span { +"0" }
                    }
                }
                span("billing") {
                    +"per month"
                }
            }
            p("price-desc") { +description }
        }
        div("price-body") {
            p("features-heading") {
                +featuresHeading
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
        div("price-footer") {
            a(classes = "btn") {
                classes += if (recommended) "btn-primary" else "btn-secondary"
                href = APP_URI
                +"Get Started"
            }
        }
    }
}