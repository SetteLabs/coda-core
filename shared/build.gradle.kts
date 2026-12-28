
plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.android.kmp.library)
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.ksp)
    id("co.touchlab.kmmbridge.github") version "1.2.1"
    `maven-publish`
}

group = "com.codamusic.core"
version = "0.0.1"

kmmbridge {
    frameworkName.set("CodaCore")
    gitHubReleaseArtifacts()
    spm()
}

kotlin {

    compilerOptions {
        freeCompilerArgs.add("-Xexpect-actual-classes")
    }

    applyDefaultHierarchyTemplate()

    jvmToolchain(17)

    android {
        namespace = "com.codamusic.core.sharedLogic"
        compileSdk = 36
        minSdk = 26
    }

    val appleTargets =
        listOf(
            // Physical iPhones & iPads
            iosArm64(),
            // iOS Simulator on Apple Silicon Macs (M1/M2/M3/M4)
            iosSimulatorArm64(),
            // Physical Apple Watch Series 4 through 8 & SE
            watchosArm64(),
            // Physical Apple Watch Series 9+, Ultra 1 & 2
            watchosDeviceArm64(),
            // Watch Simulator on Apple Silicon Macs
            watchosSimulatorArm64(),
            // iOS sim with watch scheme
            iosX64(),
            watchosX64(),
        )

    appleTargets.forEach { target ->
        target.binaries.framework {
            baseName = "CodaCore"
            isStatic = false
        }
    }

    sourceSets {
        commonMain.dependencies {
            implementation(libs.kotlinx.serialization.json)
            implementation(libs.kermit)

            implementation(libs.room.runtime)
            implementation(libs.sqlite.bundled)
        }

        commonTest.dependencies {
            implementation(libs.kotlin.test)
        }
    }
}

ksp {
    arg("room.schemaLocation", "$projectDir/schemas")
}

// Binds room-compiler to Android & Apple platform targets, strictly excluding common metadata and tests
configurations
    .matching {
        it.name.startsWith("ksp") &&
            it.name != "ksp" &&
            !it.name.contains("Test", ignoreCase = true) &&
            !it.name.contains("Metadata", ignoreCase = true)
    }.configureEach {
        project.dependencies.add(this.name, libs.room.compiler)
    }

publishing {
    repositories {
        maven {
            name = "GitHubPackages"
            url = uri("https://maven.pkg.github.com/ninehundreds/coda-core")
            credentials {
                username = project.findProperty("gpr.user") as String? ?: System.getenv("GITHUB_ACTOR")
                password = project.findProperty("gpr.key") as String? ?: System.getenv("GITHUB_TOKEN")
            }
        }
    }
}

tasks.withType<AbstractTestTask>().configureEach {
    testLogging {
        showStandardStreams = true
        events("passed", "failed", "skipped")
    }
}
