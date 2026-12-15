plugins {
    java
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

sourceSets {
    main {
        java {
            setSrcDirs(listOf("src"))
        }
    }
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    implementation("com.twelvedata:twelvedata-java:1.0.11")
    implementation("org.bouncycastle:bcprov-jdk18on:1.87")
    implementation("org.xerial:sqlite-jdbc:3.55.0.0")
}

tasks.test {
    useJUnitPlatform()
}