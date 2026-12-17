// Every dependency is a jar checked into lib/. The build asks no registry.
allprojects {
    repositories {
        flatDir { dirs(rootProject.file("lib")) }
    }
}
