rootProject.name = "vendored-jar-fixture"
include("app")

// Every dependency is a jar checked into lib/. The build asks no registry.
dependencyResolutionManagement {
    repositories {
        flatDir { dirs(rootDir.resolve("lib")) }
    }
}
