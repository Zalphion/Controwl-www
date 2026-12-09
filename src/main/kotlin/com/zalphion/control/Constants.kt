package com.zalphion.control

const val APP_NAME = "Controwl"
const val SUBTITLE = "Feature Flags for Developers"
const val TAGLINE = "Pragmatic releases behoove you"
const val CORPORATION_NAME = "Zalphion Systems Inc."

const val DESCRIPTION = (
"""$APP_NAME is a Feature Flags platform, intended to help developers and product managers to control the rollout of their releases through the use of feature flags integrated into their application code.
Available in both a cloud offering, or self-hosted for maximal control."""
)
const val APP_URI = "https://app.controwl.dev"

enum class PolishLevel {
    Essential,
    Standard,
    Elite
}