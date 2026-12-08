package com.zalphion.control

import com.zalphion.control.model.PaddleEnvironment

fun main(args: Array<String>) {
    val paddleEnvironment = when(val raw = args.firstOrNull()) {
        "sandbox" -> PaddleEnvironment("sandbox", "test_8f0eb4bb9dab52d9e0b8852a4f8")
        else -> error("Unknown Paddle Environment: $raw")
    }

    val indexHtml = generateSite(paddleEnvironment)
    println(indexHtml)
}