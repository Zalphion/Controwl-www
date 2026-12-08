package com.zalphion.control.model

@JvmInline
value class SectionId(val value: String) {
    fun toAnchor() = "#$value"
    override fun toString() = value
}