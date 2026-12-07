plugins {
    kotlin("jvm") version "2.4.21"
}

group = "cicadas.mixtape.mediaplayer"
version = "1.3"

repositories {
    mavenCentral()
}

dependencies {
}

kotlin {
    jvmToolchain(21)
}

tasks.test {
    failOnNoDiscoveredTests = false
}

tasks.withType<JavaExec> {
    jvmArgs("-Dfile.encoding=UTF-8", "-Dstdout.encoding=UTF-8", "-Dstderr.encoding=UTF-8")
}