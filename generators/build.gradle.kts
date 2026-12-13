import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

plugins { kotlin("jvm") }

val kotlinTargetJdkVersion = providers.gradleProperty("kotlinTargetJdkVersion").get()

val codegenBaseVersion = providers.gradleProperty("codegenBaseVersion").get()
val lwjglVersion = providers.gradleProperty("lwjglVersion").get()

repositories {
    mavenCentral()
}

dependencies {
    implementation("io.github.over-run:codegen-base:$codegenBaseVersion")
    implementation(platform("org.lwjgl:lwjgl-bom:$lwjglVersion"))
    implementation("org.lwjgl:lwjgl")
    implementation("org.lwjgl:lwjgl-glfw")
    implementation("org.lwjgl:lwjgl-nfd")
    implementation("org.lwjgl:lwjgl-openal")
    implementation("org.lwjgl:lwjgl-shaderc")
    implementation("org.lwjgl:lwjgl-stb")
    implementation("org.lwjgl:lwjgl-tinyfd")
    implementation("org.lwjgl:lwjgl-vma")
    implementation("org.lwjgl:lwjgl-vulkan")
}

tasks.withType<JavaCompile>().configureEach {
    targetCompatibility = kotlinTargetJdkVersion
}

tasks.withType<KotlinCompile>().configureEach {
    compilerOptions { jvmTarget = JvmTarget.fromTarget(kotlinTargetJdkVersion) }
}

tasks.register<JavaExec>("generateAll") {
    description = "Generate code of all modules."
    mainClass = "overrungl.gen.GeneratorMainKt"
    workingDir = rootDir
    classpath = sourceSets.main.get().runtimeClasspath
    jvmArgs("-Dstdout.encoding=UTF-8", "-Dstderr.encoding=UTF-8")
}
