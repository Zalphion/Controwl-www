package com.zalphion.control.lib

import kotlinx.html.HTMLTag
import kotlinx.html.META
import kotlin.collections.first
import kotlin.collections.joinToString
import kotlin.collections.set
import kotlin.properties.ReadWriteProperty
import kotlin.reflect.KProperty
import kotlin.text.equals
import kotlin.text.lowercase
import kotlin.text.orEmpty

fun cssStyle(vararg styles: Pair<String, String>) =
    styles.joinToString(";") { [key, value] -> "$key: $value" }

var HTMLTag.ariaLabel by stringAttribute("aria-label")

var HTMLTag.ariaRole: HtmlAriaRole?
    get() = HtmlAriaRole.entries.first { it.toString().equals(attributes["role"].orEmpty(), ignoreCase = true) }
    set(value) { if (value != null) { attributes["role"] = value.toString().lowercase() } else attributes.remove("role") }

enum class HtmlAriaRole {
    Button, TextBox, Article, Time, Group, TabList, Tab, TabPanel, Navigation, Heading, Status, Region, Alert,
    Table, Row, List, ListItem, Link, Paragraph, ComboBox, Presentation
}

var META.property by stringAttribute("property")

fun stringAttribute(attributeName: String) = object : ReadWriteProperty<HTMLTag, String?> {
    override fun getValue(thisRef: HTMLTag, property: KProperty<*>): String? {
        return thisRef.attributes[attributeName]
    }

    override fun setValue(thisRef: HTMLTag, property: KProperty<*>, value: String?) {
        if (value != null) {
            thisRef.attributes[attributeName] = value
        } else {
            thisRef.attributes.remove(attributeName)
        }
    }
}