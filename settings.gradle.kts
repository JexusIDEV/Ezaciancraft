import org.gradle.api.artifacts.repositories.MavenArtifactRepository

pluginManagement {
    repositories {
        maven {
            // RetroFuturaGradle
            name = "GTNH Maven"
            url = uri("https://nexus.gtnewhorizons.com/repository/public/")
            mavenContent {
                includeGroup("com.gtnewhorizons")
                includeGroupByRegex("com\\.gtnewhorizons\\..+")
            }
        }
        gradlePluginPortal()
        mavenCentral()
        mavenLocal()
    }
    // GitHub Actions shares IPs and often gets HTTP 429 from Maven Central.
    repositories.all {
        if (this is MavenArtifactRepository && url.toString().startsWith("https://repo.maven.apache.org/maven2")) {
            url = uri("https://maven-central.storage-download.googleapis.com/maven2/")
        }
    }
}

plugins {
    id("com.gtnewhorizons.gtnhsettingsconvention") version("2.0.33")
}
