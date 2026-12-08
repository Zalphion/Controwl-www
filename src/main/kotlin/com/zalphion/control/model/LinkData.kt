package com.zalphion.control.model

data class LinkData(
    val label: String,
    val uri: String,
    val iconClass: String? = null
)

data class NavData(val name: String, val links: List<LinkData>)