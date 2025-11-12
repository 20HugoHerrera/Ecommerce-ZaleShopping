plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose") // ✅ NECESARIO desde Kotlin 2.0
    id("com.google.gms.google-services") // ✅ Firebase
}

android {
    namespace = "com.example.foodmarket"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.foodmarket"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    kotlinOptions {
        jvmTarget = "11"
    }

    buildFeatures {
        compose = true
    }

    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.3" // ✅ Versión estable de Compose Compiler
    }
}

dependencies {
    // Jetpack Compose y Material3
    implementation(platform("androidx.compose:compose-bom:2025.11.00"))
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.material3:material3:1.1.0")
    implementation("androidx.compose.material3:material3:1.3.0")
    implementation("com.google.firebase:firebase-auth-ktx:23.1.0")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.4")
    implementation("androidx.compose.material3:material3:1.3.0")


// Material3 core
    implementation("androidx.compose.material:material-icons-extended:1.4.3")


// Íconos extendidos
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation(libs.androidx.navigation.runtime.ktx)
    implementation(libs.play.services.analytics.impl)
    debugImplementation("androidx.compose.ui:ui-tooling")

    // Navegación Compose
    implementation("androidx.navigation:navigation-compose:2.7.7")

    // Firebase (BOM controla las versiones)
    implementation(platform("com.google.firebase:firebase-bom:33.4.0"))
    implementation("com.google.firebase:firebase-auth")
    implementation("com.google.firebase:firebase-firestore")
    implementation("com.google.firebase:firebase-storage")

    // Core AndroidX
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.0")
    implementation("androidx.activity:activity-compose:1.9.0")

    // Material Design
    implementation("com.google.android.material:material:1.9.0")

    // Tests
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")

    implementation("io.coil-kt:coil-compose:2.3.0")
    implementation("com.google.firebase:firebase-firestore-ktx:24.7.1")
    implementation("com.google.firebase:firebase-auth-ktx:22.1.0")
    implementation("androidx.navigation:navigation-compose:2.7.0")

}
