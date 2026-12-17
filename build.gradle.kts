plugins {
    kotlin("jvm") version "2.3.21"
    application
}

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
}

kotlin {
    jvmToolchain(17)
}

application {
    mainClass.set("MainKt")
    applicationDefaultJvmArgs = listOf("-Dfile.encoding=UTF-8", "-Dstdout.encoding=UTF-8")
}

// Sem isso o `gradlew run` não lê o que é digitado no terminal.
tasks.named<JavaExec>("run") {
    standardInput = System.`in`
}

tasks.test {
    useJUnitPlatform()
    // Mesma codificação do app, senão "Café" digitado nos testes vira "CafÃ©" no Windows.
    jvmArgs("-Dfile.encoding=UTF-8")
}
