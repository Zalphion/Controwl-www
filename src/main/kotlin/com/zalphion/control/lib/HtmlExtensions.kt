package com.zalphion.control.lib

import kotlinx.html.FlowContent
import kotlinx.html.HTMLTag
import kotlinx.html.TIME
import kotlinx.html.time
import java.time.Instant
import java.time.temporal.ChronoUnit
import kotlin.also
import kotlin.collections.component1
import kotlin.collections.component2
import kotlin.collections.first
import kotlin.collections.joinToString
import kotlin.collections.mapNotNull
import kotlin.collections.set
import kotlin.collections.toTypedArray
import kotlin.let
import kotlin.text.equals
import kotlin.text.lowercase
import kotlin.text.orEmpty
import kotlin.text.toBoolean
import kotlin.to

fun cssStyle(block: MutableMap<String, String?>.() -> Unit) = mutableMapOf<String, String?>()
    .also(block)
    .mapNotNull { (key, value) -> value?.let { key to it } }
    .let { cssStyle(*it.toTypedArray()) }

fun cssStyle(vararg styles: Pair<String, String>) =
    styles.joinToString(";") { [key, value] -> "$key: $value" }

/**
 * Create a timestamp that will be rendered into a friendly format by day.js
 */
fun FlowContent.timestamp(time: Instant, relative: Boolean = false, attrs: TIME.() -> Unit = {}) = time("timestamp") {
    ariaRole = HtmlAriaRole.Time
    attributes["datetime"] = time.toString() // automation helper; not used by day.js
    if (relative) {
        attributes["data-relative"] = "true"
    }
    attrs(this)
    +time.truncatedTo(ChronoUnit.SECONDS).toString()
}

var HTMLTag.ariaLabel: String?
    get() = attributes["aria-label"]
    set(value) { if (value != null) attributes["aria-label"] = value else attributes.remove("aria-label") }

var HTMLTag.ariaSelected: Boolean?
    get() = attributes["aria-selected"]?.toBoolean()
    set(value) { if (value != null) attributes["aria-selected"] = value.toString() else attributes.remove("aria-selected") }

var HTMLTag.ariaControls: String
    get() = attributes["aria-controls"] ?: ""
    set(value) { attributes["aria-controls"] = value }

var HTMLTag.ariaHasPopup: AriaPopup
    get() = attributes["aria-haspopup"]
        ?.let { value -> AriaPopup.entries.first { entry -> entry.toString().lowercase() == value } }
        ?: AriaPopup.False
    set(value) { attributes["aria-haspopup"] = value.toString().lowercase() }

enum class AriaPopup {
    False, True, Menu, ListBox, Tree, Grid, Dialog;
}

var HTMLTag.ariaCurrent: AriaCurrent
    get() = attributes["aria-current"]
        ?.let { value -> AriaCurrent.entries.first { entry -> entry.toString().lowercase() == value } }
        ?: AriaCurrent.False
    set(value) { attributes["aria-current"] = value.toString().lowercase() }

enum class AriaCurrent { Page, Step, Location, Date, Time, True, False }

var HTMLTag.ariaHidden: Boolean
    get() = attributes["aria-hidden"]?.toBoolean() ?: false
    set(value) { if (value) { attributes["aria-hidden"] = "true" } else attributes.remove("aria-hidden") }

var HTMLTag.ariaDisabled: Boolean
    get() = attributes["aria-disabled"]?.toBoolean() ?: false
    set(value) { if (value) { attributes["aria-disabled"] = "true" } else attributes.remove("aria-disabled") }

var HTMLTag.testId: String?
    get() = attributes["data-testid"]
    set(value) { if (value != null) { attributes["data-testid"] = value } else attributes.remove("data-testid") }

var HTMLTag.ariaRole: HtmlAriaRole?
    get() = HtmlAriaRole.entries.first { it.toString().equals(attributes["role"].orEmpty(), ignoreCase = true) }
    set(value) { if (value != null) { attributes["role"] = value.toString().lowercase() } else attributes.remove("role") }

enum class HtmlAriaRole {
    Button, TextBox, Article, Time, Group, TabList, Tab, TabPanel, Navigation, Heading, Status, Region, Alert,
    Table, Row, List, ListItem, Link, Paragraph, ComboBox, Presentation
}