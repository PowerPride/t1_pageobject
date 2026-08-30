plugins {
    java
    id("io.qameta.allure") version "4.1.0"
}

repositories {
    mavenCentral()
}

dependencies {
    testImplementation("org.junit.jupiter:junit-jupiter:5.14.4")

    testImplementation("org.seleniumhq.selenium:selenium-java:4.47.0")
    testImplementation("com.codeborne:selenide:7.18.0")

    testImplementation("io.rest-assured:rest-assured:6.0.1")

    testImplementation("io.qameta.allure:allure-junit5:2.35.4")
    testImplementation("io.qameta.allure:allure-selenide:2.35.4")
    testImplementation("io.qameta.allure:allure-rest-assured:2.35.4")

    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}
tasks.named<io.qameta.allure.gradle.report.tasks.AllureReport>("allureReport") {
    dependsOnTests()
}
tasks.test {
    useJUnitPlatform()

    testLogging {
        events("passed", "failed", "skipped")
        showStandardStreams = true
    }
}