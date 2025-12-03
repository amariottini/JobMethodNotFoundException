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

}
