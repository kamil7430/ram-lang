plugins {
    kotlin("jvm") version "2.1.21"
}

kotlin {
    jvmToolchain(21)
}

group = "pl.blazejczyk"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()
}