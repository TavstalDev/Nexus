plugins {
    java
    id("org.jetbrains.gradle.plugin.idea-ext") version "1.4.1"
    id("net.kyori.blossom") version "2.2.0"
    id("com.gradleup.shadow") version "9.3.1"
}

val velocityVer = project.property("velocityVersion") as String
val configurateVersion = project.property("configurateVersion") as String
val guavaVersion = project.property("guavaVersion") as String
val bStatsVelocityVersion = project.property("bStatsVelocityVersion") as String
val luckPermsVersion = project.property("luckPermsVersion") as String
val projectPackageName = "${project.group}.nexus"


repositories {
    mavenCentral() // Central Maven repository
    maven {
        name = "papermc"
        url = uri("https://repo.papermc.io/repository/maven-public/")
    }
    maven {
        url = uri("https://jitpack.io") // JitPack repository
    }
    maven {
        name = "sponge"
        url = uri("https://repo.spongepowered.org/maven/")
    }
}

dependencies {
    compileOnly("com.velocitypowered:velocity-api:${velocityVer}")
    annotationProcessor("com.velocitypowered:velocity-api:${velocityVer}")
    compileOnly("net.luckperms:api:${luckPermsVersion}")

    // Core Configurate API
    implementation("org.spongepowered:configurate-core:${configurateVersion}")
    // YAML Format Support
    implementation("org.spongepowered:configurate-yaml:${configurateVersion}")
    // Guava Caching
    implementation("com.google.guava:guava:${guavaVersion}")
    // bstats
    implementation("org.bstats:bstats-velocity:${bStatsVelocityVersion}")
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(25)
    }
}

configurations.runtimeClasspath {
    attributes.attribute(TargetJvmVersion.TARGET_JVM_VERSION_ATTRIBUTE, 25)
}

tasks {
    jar {
        enabled = false
    }
    shadowJar {
        archiveBaseName.set("nexus-proxy")
        archiveClassifier.set("")
        configurations = project.configurations.runtimeClasspath.map { setOf(it) }

        dependencies {
            // Only merge bStats into the final jar, no other dependencies
            exclude { it.moduleGroup != "org.bstats" }
        }

        relocate("org.bstats", project.group.toString())
    }
}

sourceSets {
    main {
        blossom {
            javaSources {
                property("version", project.version.toString())
            }
        }
    }
}