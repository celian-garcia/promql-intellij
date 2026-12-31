import org.jetbrains.intellij.platform.gradle.TestFrameworkType

plugins {
    kotlin("jvm") version "2.4.0"
    id("org.jetbrains.intellij.platform") version "2.20.1"
}

group = "com.celiangarcia.promql"
version = providers.gradleProperty("pluginVersion").getOrElse("0.1.0")
val localIdeaPath = providers.gradleProperty("localIdeaPath").orNull

repositories {
    mavenCentral()
    intellijPlatform {
        defaultRepositories()
    }
}

dependencies {
    intellijPlatform {
        if (localIdeaPath == null) {
            intellijIdea("2026.3")
        } else {
            local(localIdeaPath)
        }
        bundledPlugin("org.jetbrains.plugins.yaml")
        bundledModule("org.intellij.intelliLang")
        testFramework(TestFrameworkType.Platform)
    }
    testImplementation("junit:junit:4.13.2")
}

kotlin {
    jvmToolchain(25)
}

intellijPlatform {
    pluginConfiguration {
        ideaVersion {
            sinceBuild = "263"
        }
        changeNotes = """
            <ul>
              <li>Initial experimental PromQL highlighting and YAML rule injection.</li>
            </ul>
        """.trimIndent()
    }
}
