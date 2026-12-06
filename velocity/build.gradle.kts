plugins {
    alias(libs.plugins.velocityPlugin)
}

repositories {
    mavenCentral()
}

velocityPlugin {
    velocity(libs.velocity)
    jarName = "Suffix-Velocity-${project.version}"
}

dependencies {
    implementation(projects.suffixCore)
}
