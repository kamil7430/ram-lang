plugins {
    kotlin("jvm") version "2.1.21"
    application
}

kotlin {
    jvmToolchain(21)
}

application {
    mainClass.set("pl.blazejczyk.ramlang.MainKt")
}

group = "pl.blazejczyk"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation(kotlin("reflect"))
    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()
}