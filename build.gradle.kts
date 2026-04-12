import org.jetbrains.intellij.platform.gradle.tasks.PatchPluginXmlTask

plugins {
    id("java")
    id("org.jetbrains.kotlin.jvm") version "1.9.25"
    id("org.jetbrains.intellij.platform") version "2.3.0"
}

group = "com.testtactix.smriti"
version = "1.0.0"

repositories {
    mavenCentral()
    intellijPlatform { defaultRepositories() }
}

dependencies {
    intellijPlatform {
        intellijIdeaCommunity("2024.3.5")
        bundledPlugin("com.intellij.java")
    }

    // Don't rely on whatever the IDE happens to bundle.
    implementation("com.google.code.gson:gson:2.11.0")

    testImplementation("org.junit.jupiter:junit-jupiter:5.10.2")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.test {
    useJUnitPlatform()
    // Fewer forks → less repeated IntelliJ layout warnings on stderr (harmless platform noise).
    maxParallelForks = 1
}

intellijPlatform {
    pluginConfiguration {
        name = "Smriti - Copilot Memory"
        version = project.version.toString()
    }
    // Avoid headless IDE (traverseUI): removes most Security Manager / emojipicker noise and speeds CI.
    // Re-enable if you need Settings search indexing for plugin configurables.
    buildSearchableOptions = false
}

tasks.named<PatchPluginXmlTask>("patchPluginXml") {
    sinceBuild.set("243")
    // until-build is ignored for platform 243+ in current IntelliJ Gradle Plugin; omit to avoid noise.
    changeNotes.set(
        "<p>See <b>CHANGELOG.md</b> in the repository for details.</p>"
    )
}

kotlin {
    // IntelliJ IDEA 2024.3 runs on JetBrains Runtime 21.
    jvmToolchain(21)
}
