plugins {
    alias(libs.plugins.paperPlugin)
}

repositories {
    mavenCentral()
}

paperPlugin {
    paper(libs.paper)
    jarName = "Suffix-Paper-${project.version}"
}

dependencies {
    implementation(projects.suffixCore)
}
