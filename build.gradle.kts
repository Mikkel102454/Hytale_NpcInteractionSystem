plugins {
    java
}

group = "com.example"
version = "1.0.0"

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(25))
    }
}

val pluginDeployDir = layout.projectDirectory.dir("C:/Hytale/Server/mods")


repositories {
    mavenCentral()
}

dependencies {
    // Add Hytale Server as compileOnly dependency (not bundled in final JAR)
    compileOnly(files("HytaleServer.jar"))
    compileOnly(files("SimpleClaims-1.0.10.jar"))
    compileOnly(files("SimpleServerAnnouncements-1.0.0.jar"))
}

tasks.jar {
    // Set the archive name
    archiveBaseName.set("npc-interaction-system")
    archiveVersion.set("1.0.0")

    // Handle duplicates (resources are already included by default)
    duplicatesStrategy = DuplicatesStrategy.EXCLUDE
}

tasks.withType<JavaCompile> {
    options.encoding = "UTF-8"
}

tasks.register<Copy>("deployPlugin") {
    dependsOn(tasks.jar)

    from(tasks.jar.flatMap { it.archiveFile })
    into(pluginDeployDir)

    doLast {
        println("Plugin copied to: ${pluginDeployDir.asFile.absolutePath}")
    }
}

tasks.build {
    dependsOn("deployPlugin")
}