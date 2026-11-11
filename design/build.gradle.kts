import com.android.build.api.variant.HostTestBuilder

plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.roborazzi)
}

android {
    namespace = "com.github.jcszymansk.console.design"
    compileSdk = 37

    defaultConfig {
        minSdk = 23
    }

    buildFeatures {
        compose = true
    }

    testOptions {
        unitTests.isIncludeAndroidResources = true
    }

    // The apps lint this library's sources with warningsAsErrors, so a warning here
    // would break their builds; fail this build on the same warnings.
    lint {
        warningsAsErrors = true
        abortOnError = true
        // The first three report newer releases of versions pinned on purpose (they must
        // equal the consuming apps'), so they would fail check on every upstream release.
        // ObsoleteLintCustomCheck fires because the Compose BOM resolves lifecycle-runtime
        // 2.9.4, whose bundled lint checks no longer load in AGP 9.5's lint; those checks
        // cover lifecycle APIs this library does not call.
        disable += setOf("GradleDependency", "AndroidGradlePluginVersion", "NewerVersionAvailable", "ObsoleteLintCustomCheck")
    }
}

// The recorded screenshots in src/test/screenshots are the baselines: check verifies every
// preview against them, so a visual change fails the build until it is recorded on purpose.
tasks.named("check") {
    dependsOn("verifyRoborazziDebug")
}

// ui-test-manifest declares the ComponentActivity that createComposeRule launches; keep it out of
// the release AAR, so the release unit tests are disabled.
androidComponents {
    beforeVariants(selector().withBuildType("release")) { variant ->
        variant.hostTests[HostTestBuilder.UNIT_TEST_TYPE]?.enable = false
    }
}

dependencies {
    api(platform(libs.androidx.compose.bom))
    api(libs.androidx.compose.foundation)
    api(libs.androidx.compose.material3)
    api(libs.androidx.compose.material.icons.extended)
    api(libs.androidx.compose.ui.tooling.preview)
    debugImplementation(libs.androidx.compose.ui.tooling)

    testImplementation(libs.junit)
    testImplementation(libs.robolectric)
    testImplementation(libs.roborazzi)
    testImplementation(libs.roborazzi.compose)
    testImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
}
