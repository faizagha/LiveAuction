plugins {
    java
    id("org.springframework.boot") version "3.5.6"
    id("io.spring.dependency-management") version "1.1.7"
    id("org.asciidoctor.jvm.convert") version "3.3.2" // For API documentation generation
}

group = "com.livebidding"
version = "0.0.1-SNAPSHOT"
description = "IdentityServer"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

repositories {
    mavenCentral()
}

// Configuration for Lombok
configurations {
    compileOnly {
        extendsFrom(configurations.annotationProcessor.get())
    }
}

dependencies {
    // --- Project Modules ---
    implementation(project(":Shared"))
    implementation(project(":ServiceClients"))

    // --- Spring Boot Starters ---
    implementation("org.springframework.boot:spring-boot-starter-web")
    implementation("org.springframework.boot:spring-boot-starter-security")
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
    implementation("org.springframework.boot:spring-boot-starter-validation")
    implementation("org.springframework.boot:spring-boot-starter-actuator") // For health checks and monitoring
    implementation("org.springframework.boot:spring-boot-starter-mail")   // For email services
    implementation("org.springframework.boot:spring-boot-starter-amqp")
    implementation("org.springframework.boot:spring-boot-starter-cache")
    // --- JWT Support (Java JWT) ---
    implementation("io.jsonwebtoken:jjwt-api:0.12.5")
    runtimeOnly("io.jsonwebtoken:jjwt-impl:0.12.5")
    runtimeOnly("io.jsonwebtoken:jjwt-jackson:0.12.5") // For Jackson serialization

    // --- Database ---
    runtimeOnly("org.postgresql:postgresql")
    runtimeOnly("com.h2database:h2") // For in-memory testing

    // --- Developer Tools ---
    developmentOnly("org.springframework.boot:spring-boot-devtools")
    compileOnly("org.projectlombok:lombok")
    annotationProcessor("org.projectlombok:lombok")

    // --- Testing ---
    testImplementation("org.springframework.boot:spring-boot-starter-test")
    testImplementation("org.springframework.security:spring-security-test")
    testImplementation("org.springframework.restdocs:spring-restdocs-mockmvc") // For API documentation testing
    testImplementation("org.springframework.boot:spring-boot-testcontainers")
    testImplementation("org.testcontainers:junit-jupiter")
    testImplementation("org.testcontainers:postgresql")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}


// --- Build Tasks ---
extra["snippetsDir"] = file("build/generated-snippets")

tasks.withType<Test> {
    useJUnitPlatform()
    outputs.dir(project.extra["snippetsDir"]!!)
}

tasks.withType<JavaCompile> {
    options.encoding = "UTF-8"
}

tasks.withType<org.asciidoctor.gradle.jvm.AsciidoctorTask> {
    inputs.dir(project.extra["snippetsDir"]!!)
    dependsOn(tasks.test)
}