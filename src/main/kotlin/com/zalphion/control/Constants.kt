package com.zalphion.control

import argo.jdom.JsonNode
import com.zalphion.control.model.Background
import com.zalphion.control.model.BadgeData
import argo.jdom.JsonNodeFactories.*
import argo.jdom.JsonNodeFactories.`object` as obj

const val APP_NAME = "Controwl"
const val CORPORATION_NAME = "Zalphion Systems Inc."

const val DESCRIPTION = "$APP_NAME is a Feature Flags developer tool, helping developers and product managers control " +
    "feature rollout, for safer and more targeted releases. Available with a generous free tier in the cloud, or self-hosted."

const val APP_URI = "https://app.controwl.dev"

val KEYWORDS = listOf(
    "feature flags",
    "feature toggles",
    "feature flag service",
    "remote configuration",
    "self-hosted feature flags",
    "launch darkly alternative",
    "config cat alternative",
    "unleash alternative",
    "developer tool",
    "branch by abstraction",
    "free feature flag",
    "free tier"
)

enum class Availability(val label: String) {
    Vote("Vote to Prioritize"), Planned("Planned"), InDevelopment("In Development"), Available("Available Now");

    fun asBadge() = BadgeData(
        text = label,
        background = when(this) {
            Vote -> Background.Light
            Planned -> Background.Secondary
            InDevelopment -> Background.Dark
            Available -> Background.Primary
        }
    )
}

val STRUCTURED_DATA: JsonNode = obj(
    field("@context", string("https://schema.org")),
    field("@graph", array(
        obj(
            field("@type", string("Organization")),
            field("@id", string("$APP_URI/#organization")),
            field("name", string("Zalphion")),
            field("legalName", string(CORPORATION_NAME)),
            field("url", string("https://github.com/zalphion")),
            field("logo", string("$APP_URI/static/img/icon-zalphion.png")),
            field("description", string("Zalphion builds software focused on precision and long-term stability. We prioritize architectural integrity and maintainability over short-term trends."))
        ),
        obj(
            field("@type", string("WebApplication")),
            field("@id", string("$APP_URI/#webapp")),
            field("name", string(APP_NAME)),
            field("url", string(APP_URI)),
            field("description", string(DESCRIPTION)),
            field("applicationCategory", string("DeveloperApplication")),
            field("operatingSystem", string("All")),
            field("browserRequirements", string("Requires JavaScript")),
            field("provider", obj(
                field("@id", string("$APP_URI/#organization"))
            )),
            field("offers", obj(
                field("@type", string("Offer")),
                field("price", string("0")),
                field("priceCurrency", string("EUR"))
            )),
            field("keywords", string(KEYWORDS.joinToString(",")))
        )
    ))
)