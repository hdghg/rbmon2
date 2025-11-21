plugins {
    java
    id("org.springframework.boot") version "3.3.0"
}

group = "com.github.hdghg"
version = "0.4.0"

repositories {
    mavenCentral()
}

dependencies {
    implementation(platform(org.springframework.boot.gradle.plugin.SpringBootPlugin.BOM_COORDINATES))
    implementation("org.springframework.boot:spring-boot-starter-jdbc")
    implementation("org.springframework.boot:spring-boot-starter-web")
    runtimeOnly("com.h2database:h2")
    implementation("org.liquibase:liquibase-core")
    implementation("com.github.pengrad:java-telegram-bot-api:9.2.0")
    compileOnly("org.projectlombok:lombok:1.18.32")
    annotationProcessor("org.projectlombok:lombok:1.18.32")
    testImplementation("org.springframework.boot:spring-boot-starter-test")

    implementation("org.jsoup:jsoup:1.15.3")
}

tasks.withType<Test> {
    useJUnitPlatform()
}
