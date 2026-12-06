plugins {
    `java-library`
    alias(libs.plugins.jcommon)
}

repositories {
    mavenCentral()
}

jdk { release = 25 }

dependencies {
    compileOnlyApi(libs.adventure)
    compileOnlyApi(libs.adventure.text.minimessage)
    compileOnlyApi(libs.adventure.text.serializer.legacy)
    compileOnlyApi(libs.adventure.text.serializer.plain)
    compileOnlyApi(libs.luckperms)

    compileOnly(libs.slf4j)
}
