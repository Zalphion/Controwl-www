# Controwl-www

Public Brochure Site: https://www.controwl.dev

This repository is made available for educational purposes only.
No public collaboration is intended.

## About

The site is completely static, but HTML, CSS, and JavaScript have weak typing and lax interpreters.
Instead, I've built an SSG (Static Site Generator) with Gradle and kotlinx.html.
Components of the underlying Bootstrap template have been extracted into functions,
and used to construct the site.

In the original template, CSS was used to approximate dynamic content;
this has been replaced with Alpine.js.
Any hardcoded dependencies have been pruned and replaced with Gradle webjars.
These are injected by Gradle into the distribution package at build time.

## Licence

The source code in this repository is licensed under the Apache 2.0 Licence.
You can obtain a copy of the licence at https://www.apache.org/licenses/LICENSE-2.0.

The following exclusions apply:

- Product and company names
- Logos and graphical brand assets
- Trademarks, service marks, and associated branding

These remain the property of Zalphion Systems Inc. All rights reserved.

The Apache 2.0 Licence does not grant permission to use these trademarks or
branding assets in a way that suggests affiliation, sponsorship,
endorsement, or that a modified version is an official product.

You may refer to the product by name when accurately describing
compatibility, interoperability, or the origin of the original
software.

Forks and derivative works must not imply that they are official
versions or endorsed by Zalphion Systems Inc.