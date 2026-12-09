package com.zalphion.control.templates

import com.zalphion.control.APP_NAME
import com.zalphion.control.APP_URI
import com.zalphion.control.model.LinkData
import kotlinx.html.*

fun FlowContent.pageHeader(vararg links: LinkData) = header {
    classes += "header d-flex align-items-center sticky-top"
    id = "header"

    div("header-container container-fluid container-xl position-relative d-flex align-items-center justify-content-between") {
        a(classes = "logo d-flex align-items-center me-auto me-xl-0") {
            href = "index.html"
            img {
                src = "/static/img/icon.png"
            }
            h1("sitename") {
                +APP_NAME
            }
        }

        nav("navmenu") {
            ul {
                for ((label, uri) in links) {
                    li {
                        a(href = uri) {
                            +label
                        }
                    }
                }
            }
            i("mobile-nav-toggle d-xl-none bi bi-list")
        }

        a(classes = "btn-getstarted") {
            href = APP_URI
            +"Cloud Login"
        }
    }
}