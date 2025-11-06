// tag::plugins-config[7] How plugins for viaduct are setup.
plugins {
   // Use a Kotlin version compatible with your Gradle version
   // Gradle 8.x: Kotlin 1.9.x or 2.x | Gradle 9.x: Kotlin 2.0+
   kotlin("jvm") version libs.versions.kotlin.get()
   alias(libs.plugins.viaduct.application)
   alias(libs.plugins.viaduct.module)
   application
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(17))
    }
}

viaductApplication {
   modulePackagePrefix.set("com.example.viadapp")
}

viaductModule {
   modulePackageSuffix.set("resolvers")
}

dependencies {
   implementation("ch.qos.logback:logback-classic:1.3.7")
   implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.5.2")

   implementation("com.fasterxml.jackson.core:jackson-databind:2.9.10")

   testImplementation("org.junit.jupiter:junit-jupiter:5.9.2")
   testImplementation("org.junit.jupiter:junit-jupiter-engine:5.9.2")
   testImplementation("org.junit.platform:junit-platform-launcher:1.9.2")
   testImplementation("org.jetbrains.kotlinx:kotlinx-coroutines-test:1.5.2")
}

application {
   mainClass.set("com.example.viadapp.ViaductApplicationKt")
}

tasks.test {
   useJUnitPlatform()
}

