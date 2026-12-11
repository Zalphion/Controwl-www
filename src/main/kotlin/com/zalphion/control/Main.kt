package com.zalphion.control

import com.zalphion.control.model.PaddleConfig
import java.io.File

private const val DOCTYPE = "<!DOCTYPE html>"

fun main(args: Array<String>) {
    val [paddleEnvironment, sitePath] = args

    val paddleConfig = when(paddleEnvironment) {
        "sandbox" -> PaddleConfig(
            environment = "sandbox",
            clientToken = "test_8f0eb4bb9dab52d9e0b8852a4f8",
            cloudStandardPriceId = "pri_01kbnx1sgnbf56vd73p9ee57cn",
            cloudUltimatePriceId = "pri_01kyz81nkwf765n80gbdz7tjpf",
            hostedStandardPriceId = "pri_01kzew7q6bz24ykza6m1txdqjm",
            hostedUltimatePriceId = "pri_01kz1tsdd49ezbz8vwdewz2axp",
        )
        else -> error("Unknown Paddle Environment: $paddleEnvironment")
    }

    val siteDir = File(sitePath)
    siteDir.resolve("index.html").writeText("$DOCTYPE\n${mainPage(paddleConfig)}")
    siteDir.resolve("terms.html").writeText("$DOCTYPE\n${termsPage()}")
    siteDir.resolve("privacy.html").writeText("$DOCTYPE\n${privacyPage()}")
}