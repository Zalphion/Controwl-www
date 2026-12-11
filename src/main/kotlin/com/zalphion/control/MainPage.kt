package com.zalphion.control

import com.zalphion.control.model.LinkData
import com.zalphion.control.model.PaddleConfig
import com.zalphion.control.model.SectionId
import com.zalphion.control.sections.compareSection
import com.zalphion.control.sections.capabilitiesSection
import com.zalphion.control.sections.pricingSection
import com.zalphion.control.sections.regulatorySection
import com.zalphion.control.sections.sdkSection
import com.zalphion.control.templates.pageSection
import com.zalphion.control.templates.page
import kotlinx.html.*
import kotlinx.html.stream.createHTML

private val SECTION_CAPABILITIES = SectionId("capabilities")
private val SECTION_PRICING = SectionId("pricing")
private val SECTION_COMPARE = SectionId("compare")
private val SECTION_SDKS = SectionId("sdks")
private val SECTION_REGULATORY = SectionId("regulatory")

fun mainPage(paddleConfig: PaddleConfig) = createHTML().html {
    page(
        subtitle = "Feature Flags for Developers",
        links = listOf(
            LinkData("Capabilities", SECTION_CAPABILITIES.toSelector()),
            LinkData("SDKs", SECTION_SDKS.toSelector()),
            LinkData("Pricing", SECTION_PRICING.toSelector()),
            LinkData("Comparison", SECTION_COMPARE.toSelector()),
            LinkData("Regulatory", SECTION_REGULATORY.toSelector()),
        )
    ) {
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

        pageSection(SECTION_REGULATORY, "Regulatory") {
            regulatorySection()
        }
    }
}