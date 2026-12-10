package com.zalphion.control

import com.zalphion.control.model.Background
import com.zalphion.control.model.BadgeData

const val APP_NAME = "Controwl"
const val SUBTITLE = "Feature Flags for Developers"
const val TAGLINE = "Pragmatic releases behoove you"
const val CORPORATION_NAME = "Zalphion Systems Inc."

const val DESCRIPTION = (
"""$APP_NAME is a Feature Flags platform, intended to help developers and product managers to control the rollout of their releases through the use of feature flags integrated into their application code.
Available in both a cloud offering, or self-hosted for maximal control."""
)
const val APP_URI = "https://app.controwl.dev"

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