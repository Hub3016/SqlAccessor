plugins {
    `java-library`
    `maven-publish`
}

group = "com.github.Hub3016"
version = "1.0.3"

repositories {
    mavenCentral()
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(25))
    }

    withSourcesJar()
}

publishing {
    publications {
        create<MavenPublication>("mavenJava") {
            groupId = "com.github.Hub3016"
            artifactId = "SqlAccessor"
            version = "v1.0.3"

            from(components["java"])
        }
    }
}