plugins {
    id("java")
}

val mainClassName by extra("it.giuffre.perseojob.Main")

tasks.wrapper {
    gradleVersion = "9.2.1"
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(25)
    }
}

repositories {
    mavenCentral()
}

dependencies {

    implementation("org.jobrunr:jobrunr:[8.3.0]")
    implementation("com.google.code.gson:gson:[2.13.2]")
    implementation("org.slf4j:slf4j-api:2.0.+")
    implementation("ch.qos.logback:logback-classic:1.5.+")

}
