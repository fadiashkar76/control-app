import org.gradle.api.JavaVersion // Add this import statement

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
val compileSdkVersion by extra(34)
val compileSdkVersion1 by extra(compileSdkVersion)
val compileSdkVersion2 by extra(36)

android {
    namespace = "com.example.robotcontrolapp"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.robotcontrolapp"
        minSdk = 26
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables {
            useSupportLibrary = true
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }

    kotlinOptions {
        jvmTarget = "1.8"
    }

    buildFeatures {
        compose = true
    }

    composeOptions {
        kotlinCompilerExtensionVersion = "1.4.3"
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.9.0")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.6.1")
    implementation("androidx.activity:activity-compose:1.7.2")
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation(platform("androidx.compose:compose-bom:2024.05.00")) // Aktuelle Version
    implementation("androidx.navigation:navigation-compose:2.7.0")
    implementation("androidx.compose.material:material-icons-extended:1.5.0")
    implementation("androidx.compose.material3:material3:1.2.1")

    implementation("com.google.accompanist:accompanist-systemuicontroller:0.30.1")
}
