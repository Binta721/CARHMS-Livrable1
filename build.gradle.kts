import org.gradle.api.tasks.testing.logging.TestExceptionFormat

plugins {
    kotlin("jvm") version "2.2.21"
    kotlin("plugin.spring") version "2.2.21"
    id("org.springframework.boot") version "3.5.8"
}

group = "seg3502.groupe20"
version = "0.0.1-SNAPSHOT"

repositories {
    mavenCentral()
}

kotlin {
    jvmToolchain(21)
}

dependencies {
    implementation(platform("org.springframework.boot:spring-boot-dependencies:3.5.8"))
    implementation("org.springframework.boot:spring-boot-starter")
    implementation(kotlin("reflect"))

    testImplementation(platform("org.junit:junit-bom:5.12.2"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testImplementation("org.junit.platform:junit-platform-suite")
    testImplementation("org.junit.platform:junit-platform-launcher")
    testImplementation(platform("io.cucumber:cucumber-bom:7.23.0"))
    testImplementation("io.cucumber:cucumber-java")
    testImplementation("io.cucumber:cucumber-junit-platform-engine")
}

tasks.test {
    // Le moteur de suite sélectionne Cucumber : éviter une seconde découverte directe.
    useJUnitPlatform {
        includeEngines("junit-jupiter", "junit-platform-suite")
    }
    testLogging {
        events("passed", "skipped", "failed")
        exceptionFormat = TestExceptionFormat.SHORT
    }
}

tasks.register<JavaExec>("discoverContracts") {
    group = "verification"
    description = "Découvre les scénarios français sans exécuter leurs étapes."
    dependsOn(tasks.testClasses)
    classpath = sourceSets.test.get().runtimeClasspath
    mainClass.set("seg3102.carhms.contracts.DiscoverContracts")
    javaLauncher.set(javaToolchains.launcherFor {
        languageVersion.set(JavaLanguageVersion.of(21))
    })
}

// Aucune application exécutable à empaqueter pendant la préparation technique.
tasks.bootJar {
    enabled = false
}

tasks.jar {
    enabled = true
}
