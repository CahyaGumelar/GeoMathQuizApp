// settings.gradle.kts

@file:Suppress("UnstableApiUsage")

// Apply the plugin that allows Gradle to auto-download JDKs
apply(plugin = "org.gradle.toolchains.foojay-resolver-convention")

pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}

// Declare the plugin version for Gradle to use
plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "0.8.0" apply false
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "GeoMath Quiz"
include(":app")
