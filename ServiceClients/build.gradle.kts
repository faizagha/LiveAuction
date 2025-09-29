plugins {
    java
    id("org.springframework.boot") version "3.5.6"
    id("io.spring.dependency-management") version "1.1.7"
}

group = "com.livebidding"
version = "0.0.1-SNAPSHOT"
description = "ServiceClients"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

configurations {
    compileOnly {
        extendsFrom(configurations.annotationProcessor.get())
    }
}

repositories {
    mavenCentral()
}

dependencies {
    dependencies {
        implementation(project(":Shared"))
        implementation("org.springframework.boot:spring-boot-starter-cache")
        // Dependency for making reactive HTTP requests
        implementation("org.springframework.boot:spring-boot-starter-webflux")

        // We need Spring Security to understand the Authentication object
        implementation("org.springframework.boot:spring-boot-starter-security")

        // Lombok for convenience
        compileOnly("org.projectlombok:lombok")
        annotationProcessor("org.projectlombok:lombok")
    }
}

tasks.withType<Test> {
    useJUnitPlatform()
}
