plugins {
    id("java")
}

group = "org.midage"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
    maven {
        url = uri("https://jitpack.io")
    }
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    implementation("com.github.PowerNukkitX:PowerNukkitX:master-SNAPSHOT")
}

tasks.test {
    useJUnitPlatform()
}