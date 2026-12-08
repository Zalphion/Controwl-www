package com.zalphion.control

import com.zalphion.control.model.PaddleConfig

fun main(args: Array<String>) {
    val paddleConfig = when(val raw = args.firstOrNull()) {
        "sandbox" -> PaddleConfig(
            environment = "sandbox",
            clientToken = "test_8f0eb4bb9dab52d9e0b8852a4f8",
            cloudStandardPriceId = "pri_01kbnx1sgnbf56vd73p9ee57cn",
            cloudUltimatePriceId = "pri_01kyz81nkwf765n80gbdz7tjpf",
            hostedStandardPriceId = "pri_01kzew7q6bz24ykza6m1txdqjm",
            hostedUltimatePriceId = "pri_01kz1tsdd49ezbz8vwdewz2axp",
        )
        else -> error("Unknown Paddle Environment: $raw")
    }

    val indexHtml = generateSite(paddleConfig)
    println(indexHtml)
}