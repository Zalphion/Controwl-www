import com.sass_lang.embedded_protocol.OutputStyle
import io.freefair.gradle.plugins.sass.SassCompile
import java.io.FileOutputStream

plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.catalog.update)
    alias(libs.plugins.sass.base)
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

val scss = tasks.register<SassCompile>("scss") {
    group = "site"
    description = "Compiles SCSS to CSS"

    source = fileTree("src/main/scss")

    destinationDir = siteDir.map { it.dir("static/css") }.get().asFile

    outputStyle = OutputStyle.COMPRESSED
}

val webjarRules = listOf(
    WebjarRule(artifactName = "alpinejs", sourceSubDir = "dist"),
    WebjarRule(artifactName = "bootstrap", sourceSubDir = "dist"),
    WebjarRule(artifactName = "bootstrap-icons")
)

val static = tasks.register<Sync>("static") {
    group = "site"
    description = "Copy assets to site dir"

    from("src/main/img") {
        into("img")
    }
    from("src/main/js") {
        into("js")
    }

    // webjars
    for (rule in webjarRules) {
        from(configurations.runtimeClasspath.map { cp ->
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

    into(siteDir.map { it.dir("static") })
}

tasks.build {
    dependsOn(generateHtml, static, scss)
}

val serve = tasks.register<Exec>("serve") {
    group = "site"
    description = "Starts a local web server using the JDK's built-in jwebserver"
    dependsOn(tasks.build)

    workingDir = siteDir.get().asFile
    val port = 8080

    doFirst {
        val binDir = javaToolchains.launcherFor(java.toolchain).get()
            .metadata.installationPath.dir("bin").asFile

        val isWindows = System.getProperty("os.name").lowercase().contains("win")
        val jwebserver = File(binDir, "jwebserver${if (isWindows) ".exe" else ""}")

        commandLine(jwebserver.absolutePath, "-p", port)
    }
}

kotlin {
    jvmToolchain(27)
    compilerOptions {
        allWarningsAsErrors = true
    }
}