package com.zalphion.control.model

data class PaddleConfig(
    val environment: String,
    val clientToken: String,
    val cloudStandardPriceId: String,
    val cloudUltimatePriceId: String,
    val hostedStandardPriceId: String,
    val hostedUltimatePriceId: String,
)