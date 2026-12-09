package com.zalphion.control

import com.zalphion.control.model.LinkData
import com.zalphion.control.model.PaddleConfig
import com.zalphion.control.model.SectionId
import com.zalphion.control.sections.compareSection
import com.zalphion.control.sections.featuresSection
import com.zalphion.control.sections.pricingSection
import com.zalphion.control.sections.sdkSection
import com.zalphion.control.templates.pageFooter
import com.zalphion.control.templates.pageHeader
import com.zalphion.control.templates.pageSection
import com.zalphion.control.templates.boilerPlate
import kotlinx.html.*
import kotlinx.html.stream.createHTML
import kotlinx.html.title

private val SECTION_ABOUT = SectionId("about")
private val SECTION_FEATURES = SectionId("features")
private val SECTION_PRICING = SectionId("pricing")
private val SECTION_COMPARE = SectionId("compare")
private val SECTION_SDKS = SectionId("sdks")

fun generateSite(
    paddleConfig: PaddleConfig
) = createHTML().html {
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
            href = "assets/img/icon.svg"
            rel = "icon"
        }
        link {
            href = "assets/img/icon.svg"
            rel = "apple-touch-icon"
        }
    }

    body {
        pageHeader(
            LinkData("About", SECTION_ABOUT.toAnchor()),
            LinkData("Features", SECTION_FEATURES.toAnchor()),
            LinkData("SDKs", SECTION_SDKS.toAnchor()),
            LinkData("Pricing", SECTION_PRICING.toAnchor()),
            LinkData("Comparison", SECTION_COMPARE.toAnchor())
        )

        pageSection(SECTION_ABOUT, "About") {
            +DESCRIPTION
        }

        pageSection(SECTION_FEATURES, "Features") {
            featuresSection()
            // TODO coming soon
        }

        pageSection(SECTION_SDKS, "SDKs") {
            sdkSection()
        }

        pageSection(SECTION_PRICING, "Pricing") {
            pricingSection(paddleConfig)
        }

        pageSection(SECTION_COMPARE, "Comparison") {
            compareSection()
        }

        pageFooter(
            LinkData(label = "Site Repository", uri = "https://github.com/Zalphion", iconClass = "bi bi-github"),
            LinkData(label = "Terms of Service", uri = "/terms.html"),
            LinkData(label = "AI Policy", uri = "/ai.html"),
            LinkData(label = "Privacy Policy", uri = "/privacy.html")
        )

        a(href = "#", classes = "scroll-top d-flex align-items-center justify-content-center") {
            i("bi bi-arrow-up-short")
        }

        boilerPlate(paddleConfig)
    }
}