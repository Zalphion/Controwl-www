# Controwl-www

Public Brochure Site: https://www.controwl.dev

This repository is made available for educational purposes only.
No public collaboration is intended.

## About

The site is completely static, but I don't enjoy working with raw HTML and CSS.
Instead, I've built an SSG (Static Site Generator) with Gradle and kotlinx.html.
Elements of the underlying template have been extracted into components,
and used to construct the site.

In the original template, CSS was used to approximate interactivity;
this has been mostly replaced by Alpine.js.
Any hardcoded dependencies have been pruned and replaced with Gradle webjars.
These are injected by Gradle into the distribution package at build time.

## Licence

The source code in this repository is licensed under the Apache 2.0 Licence.
You can obtain a copy of the licence at https://www.apache.org/licenses/LICENSE-2.0.

### Exclusions: Branding and Trademark

The following exclusions apply:

- Product and company names
- Logos and graphical brand assets
- Trademarks, service marks, and associated branding
  The Apache 2.0 Licence does not grant permission to use these trademarks or
  branding assets in a way that suggests affiliation, sponsorship,
  endorsement, or that a modified version is an official product.

You may refer to the product by name when accurately describing
compatibility, interoperability, or the origin of the original
software.

Forks and derivative works must not imply that they are official
versions or endorsed by Zalphion Systems Inc.

### Exclusions: Template

The remaining portions of the original "Landia" template remain the property of BootstrapMade.com,
used under commercial licence.