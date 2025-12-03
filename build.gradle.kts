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

    implementation("org.jobrunr:jobrunr:[8.1.0]")
    implementation("com.google.code.gson:gson:[2.13.2]")

    implementation("org.slf4j:slf4j-api:2.0.+")
    implementation("ch.qos.logback:logback-classic:1.5.+")
    implementation("net.logstash.logback:logstash-logback-encoder:[8.1]") // è l'ultima per jackons < 3

//    implementation("org.apache.commons:commons-configuration2:2.13.+")
//    implementation("commons-beanutils:commons-beanutils:1.11.+")
//
//    // HTTP client
//    implementation("com.squareup.okhttp3:okhttp:5.3.+")
//
//    // Aws
//    implementation("software.amazon.awssdk:s3:2.39.+")
//
//    // Lombok (solo come annotation processor)
//    compileOnly("org.projectlombok:lombok:1.18.+")
//    annotationProcessor("org.projectlombok:lombok:1.18.+")
//    testCompileOnly("org.projectlombok:lombok:1.18.+")
//    testAnnotationProcessor("org.projectlombok:lombok:1.18.+")
//
//    // DB
//    implementation("org.jdbi:jdbi3-core:3.49.+")
//    implementation("org.jdbi:jdbi3-sqlobject:3.49.+")
//    implementation("org.jdbi:jdbi3-postgres:3.49.+")
//    implementation("org.postgresql:postgresql:42.7.+")
//
//    //Thymeleaf
//    implementation("org.thymeleaf:thymeleaf:3.1.3.RELEASE")
//
//    testImplementation("com.warrenstrange:googleauth:1.5.0")

}
