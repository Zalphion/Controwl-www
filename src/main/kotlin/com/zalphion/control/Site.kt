package com.zalphion.control

import com.zalphion.control.model.LinkData
import com.zalphion.control.model.PaddleConfig
import com.zalphion.control.model.SectionId
import com.zalphion.control.sections.compareSection
import com.zalphion.control.sections.capabilitiesSection
import com.zalphion.control.sections.pricingSection
import com.zalphion.control.sections.sdkSection
import com.zalphion.control.templates.pageFooter
import com.zalphion.control.templates.pageHeader
import com.zalphion.control.templates.pageSection
import com.zalphion.control.templates.boilerPlate
import kotlinx.html.*
import kotlinx.html.stream.createHTML
import kotlinx.html.title

private val SECTION_CAPABILITIES = SectionId("capabilities")
private val SECTION_PRICING = SectionId("pricing")
private val SECTION_COMPARE = SectionId("compare")
private val SECTION_SDKS = SectionId("sdks")

fun generateSite(paddleConfig: PaddleConfig) = createHTML().html {
    head {
        boilerPlate()

        title {
            +"$APP_NAME - $SUBTITLE"
        }

        meta(name = "description") {
            content = DESCRIPTION
        }
        meta(name = "keywords") {
            content = "TODO"
        }

        // Favicon
        link {
            href = "/static/img/icon.png"
            rel = "icon"
        }
        link {
            href = "/static/img/icon.png"
            rel = "apple-touch-icon"
        }
    }

    body {
        pageHeader(
            LinkData("Capabilities", SECTION_CAPABILITIES.toSelector()),
            LinkData("SDKs", SECTION_SDKS.toSelector()),
            LinkData("Pricing", SECTION_PRICING.toSelector()),
            LinkData("Comparison", SECTION_COMPARE.toSelector())
        )

        pageSection(
            sectionId = SECTION_CAPABILITIES,
            title = "Capabilities",
            subtitle = "$APP_NAME is a Feature Flags platform, intended to help developers and product managers control the rollout of their releases through the use of feature flags integrated into their application code."
        ) {
            capabilitiesSection()
        }

        pageSection(
            sectionId = SECTION_SDKS,
            title = "SDKs",
            subtitle = "$APP_NAME is currently focused on server-side feature flags.  Client-side flags are being considered.",
        ) {
            sdkSection()
        }

        pageSection(SECTION_PRICING, "Pricing") {
            pricingSection(paddleConfig)
        }

        pageSection(SECTION_COMPARE, "Comparison") {
            compareSection()
        }

        pageFooter(
            LinkData(label = "Site Repository", uri = "https://github.com/Zalphion/Controwl-www", iconClass = "bi bi-github"),
            LinkData(label = "Terms of Service", uri = "/terms.html"),
            LinkData(label = "AI Policy", uri = "/ai.html"),
            LinkData(label = "Privacy Policy", uri = "/privacy.html")
        )

        boilerPlate(paddleConfig)
    }
}