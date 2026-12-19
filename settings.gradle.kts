plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "+"
}

dependencyResolutionManagement {
    repositoriesMode = RepositoriesMode.FAIL_ON_PROJECT_REPOS
    repositories {
        mavenCentral()
    }
}

rootProject.name = "kotlin-playground"
