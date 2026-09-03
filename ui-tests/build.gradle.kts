plugins {
    java
    id("io.qameta.allure")
}

dependencies {
    testImplementation(project(":common"))

    testImplementation("org.junit.jupiter:junit-jupiter:5.14.4")
    testImplementation("org.seleniumhq.selenium:selenium-java:4.47.0")
    testImplementation("com.codeborne:selenide:7.18.0")

    testImplementation("io.qameta.allure:allure-junit5:2.35.4")
    testImplementation("io.qameta.allure:allure-selenide:2.35.4")

    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

tasks.test {
    useJUnitPlatform()

    testLogging {
        events("passed", "failed", "skipped")
        showStandardStreams = true
    }
}

tasks.register<Test>("smoke") {
    description = "ui"
    group = "verification"

    testClassesDirs = sourceSets["test"].output.classesDirs
    classpath = sourceSets["test"].runtimeClasspath

    useJUnitPlatform {
        includeTags("smoke")
    }

    testLogging {
        events("passed", "failed", "skipped")
        showStandardStreams = true
    }
}