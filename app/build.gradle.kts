plugins {
    application
}

dependencies {
    implementation(":internal-audit-1.0.0")
    implementation(":log4j-core-2.14.1")
    implementation(":log4j-api-2.14.1")
}

application {
    mainClass.set("dev.mazefixture.app.Server")
}
