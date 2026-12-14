pluginManagement {
    repositories {
        gradlePluginPortal()
        exclusiveContent {
            forRepository { maven("https://maven.neoforged.net/releases") { name = "NeoForge" } }
            filter { includeGroupAndSubgroups("net.neoforged") }
        }
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

rootProject.name = "cepalesstfc"
