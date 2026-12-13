/*
 * MIT License
 *
 * Copyright (c) 2025-2026 Overrun Organization
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all
 * copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
 * SOFTWARE.
 */

import java.nio.file.Files
import kotlin.io.path.Path

plugins {
    java
}

val overrunPlatformVersion = providers.gradleProperty("overrunPlatformVersion").get()
val graalvmVersion = providers.gradleProperty("graalvmVersion").get()
val jomlVersion = providers.gradleProperty("jomlVersion").get()
val jspecifyVersion = providers.gradleProperty("jspecifyVersion").get()

val jdkVersion = providers.gradleProperty("jdkVersion").get()
val targetJavaVersion = jdkVersion.toInt()

val projectsToDoc = Artifact.entries.map { rootProject.project(it.subprojectName) }

abstract class InstrumentedJarsRule : AttributeCompatibilityRule<LibraryElements> {
    override fun execute(details: CompatibilityCheckDetails<LibraryElements>) = details.run {
        if (consumerValue?.name == "instrumented-jar" && producerValue?.name == "jar") {
            compatible()
        }
    }
}

configurations {
    create("instrumentedApi") {
        isCanBeConsumed = false
        isCanBeResolved = true
        attributes {
            attribute(Usage.USAGE_ATTRIBUTE, objects.named(Usage.JAVA_API))
            attribute(LibraryElements.LIBRARY_ELEMENTS_ATTRIBUTE, objects.named("instrumented-jar"))
        }
    }
}

repositories {
    mavenCentral()
}

dependencies {
    attributesSchema {
        attribute(LibraryElements.LIBRARY_ELEMENTS_ATTRIBUTE) {
            compatibilityRules.add(InstrumentedJarsRule::class.java)
        }
    }
    val instrumentedApi = configurations["instrumentedApi"]
    Artifact.entries.forEach { instrumentedApi(project(it.subprojectName)) }
    instrumentedApi("io.github.over-run:platform:${overrunPlatformVersion}")
    instrumentedApi("org.graalvm.sdk:nativeimage:${graalvmVersion}")
    instrumentedApi("org.joml:joml:${jomlVersion}")
    instrumentedApi("org.jspecify:jspecify:${jspecifyVersion}")
}

tasks.register("assembleJavadocArgs") {
    group = "build"
    val mspFile = Path("${rootProject.layout.buildDirectory.get().asFile}/tmp/modulesourcepath.args")
    outputs.file(mspFile)

    val rootPath = rootProject.projectDir.path
    doLast {
        Files.deleteIfExists(mspFile)

        Files.writeString(
            mspFile, """
            --module-source-path
            $rootPath/modules/*/src/main/java${File.pathSeparator}$rootPath/modules/*/src/main/generated
        """.trimIndent()
        )
    }
}

tasks.register<Javadoc>("aggregateJavadoc") {
    javadocTool = javaToolchains.javadocToolFor {
        languageVersion = JavaLanguageVersion.of(targetJavaVersion)
    }
    dependsOn(tasks["assembleJavadocArgs"])
    group = "documentation"
    outputs.upToDateWhen { false }
    dependsOn(projectsToDoc.map { it.getTasksByName("classes", true) })
    source(projectsToDoc.map { it.sourceSets["main"].allJava })
    destinationDir = File("${rootProject.layout.buildDirectory.get().asFile}/docs/javadoc")

    classpath = configurations["instrumentedApi"]

//    executable = project.findProperty("javadocExecutable") as String?

    options.optionFiles = listOf(File("${rootProject.layout.buildDirectory.get().asFile}/tmp/modulesourcepath.args"))
}
