pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

rootProject.name = "linkpoint-kotlin"

include(
    ":core",
    ":protocol",
    ":graphics",
    ":ui",
    ":audio",
    ":assets",
    ":android",
    ":batch-processor"
)