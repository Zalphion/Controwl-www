package com.zalphion.control.model

data class LinkData(
    val label: String,
    val uri: String,
    val target: String? = null,
    val iconClass: String? = null
)