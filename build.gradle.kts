import java.io.FileOutputStream

plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.catalog.update)
}

repositories {
    mavenCentral()
}

dependencies {
    implementation(libs.kotlinx.html)

    runtimeOnly(libs.webjars.alpinejs)
    runtimeOnly(libs.webjars.bootstrap)
    runtimeOnly(libs.webjars.boostrap.icons)
}

val siteDir = layout.buildDirectory.dir("site")
val indexHtml = siteDir.map { it.file("index.html") }

abstract class GenerateHtmlTask : JavaExec() {
    @get:Input
    @get:Option(option = "environment", description = "Configures the Paddle billing environment (e.g. sandbox, live)")
    abstract val paddleEnvironment: Property<String>

    init {
        paddleEnvironment.convention("sandbox")
        argumentProviders.add(CommandLineArgumentProvider {
            listOf(paddleEnvironment.get())
        })
    }
}

val generateHtml = tasks.register<GenerateHtmlTask>("generateHtml") {
    group = "site"
    description = "Generate index.html in site dir"

    classpath = sourceSets.main.get().runtimeClasspath
    mainClass.set("com.zalphion.control.MainKt")

    inputs.files(sourceSets.main.get().allSource)
    outputs.file(indexHtml)

    doFirst {
        val indexFile = indexHtml.get().asFile
        indexFile.parentFile.mkdirs()
        standardOutput = FileOutputStream(indexFile)
    }
}

data class WebjarRule(
    val artifactName: String,
    val targetSubDir: String = artifactName,
    val sourceSubDir: String = "",
    val includePattern: String = "**/*"
)

val webjarRules = listOf(
    WebjarRule(artifactName = "alpinejs", sourceSubDir = "dist"),
    WebjarRule(artifactName = "bootstrap", sourceSubDir = "dist"),
    WebjarRule(artifactName = "bootstrap-icons")
)

val assets = tasks.register<Sync>("assets") {
    group = "site"
    description = "Copy assets to site dir"

    val runtimeFiles = configurations.runtimeClasspath

    from("assets")
    for (rule in webjarRules) {
        from(runtimeFiles.map { cp ->
            cp.filter { it.name.startsWith(rule.artifactName) && it.name.endsWith(".jar") }.map { zipTree(it) }
        }) {
            val subPathPrefix = if (rule.sourceSubDir.isNotEmpty()) "${rule.sourceSubDir}/" else ""
            val fullInclude = "META-INF/resources/webjars/${rule.artifactName}/*/$subPathPrefix${rule.includePattern}"
            val regex = Regex("^META-INF/resources/webjars/${Regex.escape(rule.artifactName)}/[^/]+/$subPathPrefix(.*)$")

            include(fullInclude)
            eachFile {
                val match = regex.matchEntire(path)
                if (match != null) {
                    path = "${rule.targetSubDir}/${match.groupValues[1]}"
                } else {
                    exclude()
                }
            }
            includeEmptyDirs = false
        }
    }

    into(siteDir.map { it.dir("assets") })
}

tasks.build {
    dependsOn(generateHtml, assets)
}

kotlin {
    jvmToolchain(27)
    compilerOptions {
        allWarningsAsErrors = true
    }
}