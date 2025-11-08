plugins {
    kotlin("jvm") version "1.9.0"
    id("io.ktor.plugin") version "2.3.4"
    id("org.jetbrains.kotlin.plugin.serialization") version "1.9.0"
}

application {
    // Головний клас Ktor
    mainClass.set("com.example.ApplicationKt")
}

kotlin {
    // Правильна цільова версія JVM
    jvmToolchain(17)
}

repositories {
    mavenCentral()
}

dependencies {
    // Основне ядро сервера
    implementation("io.ktor:ktor-server-core-jvm:2.3.4")

    // Netty – серверний движок
    implementation("io.ktor:ktor-server-netty-jvm:2.3.4")

    // Плагін для JSON
    implementation("io.ktor:ktor-server-content-negotiation-jvm:2.3.4")
    implementation("io.ktor:ktor-serialization-kotlinx-json-jvm:2.3.4")

    testImplementation(kotlin("test"))
}
