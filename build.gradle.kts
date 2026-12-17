plugins {
    id("java")
    war
    id("org.gretty") version "4.1.5"
}

group = "ru.vsu.cs.tolkacheva_u_a.task2"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.postgresql:postgresql:42.7.5")
    implementation("org.flywaydb:flyway-core:10.20.1")
    implementation("org.flywaydb:flyway-database-postgresql:10.20.1")

    compileOnly("jakarta.servlet:jakarta.servlet-api:6.0.0")
    implementation("jakarta.servlet.jsp.jstl:jakarta.servlet.jsp.jstl-api:3.0.0")
    implementation("org.glassfish.web:jakarta.servlet.jsp.jstl:3.0.1")

    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
}

tasks.test {
    useJUnitPlatform()
}

tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
}

gretty {
    servletContainer = "tomcat10"
    contextPath = "/bakery"
    httpPort = 8080
}

tasks.register<JavaExec>("runConsole") {
    classpath = sourceSets["main"].runtimeClasspath
    mainClass.set("ru.vsu.cs.tolkacheva_u_a.task1.Main")
    standardInput = System.`in`
}
