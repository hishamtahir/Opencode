plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("com.google.dagger.hilt.android")
    id("kotlin-kapt")
}

android {
    namespace = "com.sillyarcade"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.sillyarcade"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables.useSupportLibrary = true
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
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
        kotlinCompilerExtensionVersion = "1.5.14"
    }
    packagingOptions {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

dependencies {
    val composeBom = platform("androidx.compose:compose-bom:2024.04.01")
    val coreKtx = "1.13.1"
    val lifecycleVersion = "2.7.0"
    val hiltVersion = "2.48.1"
    val datastoreVersion = "1.0.0"
    val roomVersion = "2.6.1"
    val coroutinesVersion = "1.7.3"
    val material3Version = "1.3.0-alpha01"
    val activityComposeVersion = "1.9.0"
    val animationVersion = "1.6.0-alpha02"
    val graphicsVersion = "1.6.0-alpha02"
    val uiVersion = "1.6.0-alpha02"

    implementation(composeBom)
    implementation("androidx.core:core-ktx:$coreKtx")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:$lifecycleVersion")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:$lifecycleVersion")
    implementation("androidx.activity:activity-compose:$activityComposeVersion")
    implementation("androidx.compose.material3:material3:$material3Version")
    implementation("androidx.compose.material3:material3-window-size-class:$material3Version")
    implementation("androidx.compose.ui:ui-graphics:$graphicsVersion")
    implementation("androidx.compose.ui:ui-tooling-preview:$uiVersion")
    implementation("androidx.compose.animation:animation:$animationVersion")
    implementation("androidx.compose.animation:animation-graphics:$animationVersion")
    implementation("androidx.compose.foundation:foundation:1.6.0-alpha02")
    implementation("androidx.datastore:datastore-preferences:$datastoreVersion")
    implementation("androidx.room:room-runtime:$roomVersion")
    implementation("androidx.room:room-ktx:$roomVersion")
    kapt("androidx.room:room-compiler:$roomVersion")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:$coroutinesVersion")
    implementation("com.google.dagger:hilt-android:$hiltVersion")
    kapt("com.google.dagger:hilt-compiler:$hiltVersion")
    implementation("androidx.hilt:hilt-navigation-compose:1.2.0")

    debugImplementation("androidx.compose.ui:ui-tooling:$uiVersion")
    debugImplementation("androidx.compose.ui:ui-test-manifest:$uiVersion")

    testImplementation("junit:junit:4.13.2")
    testImplementation("org.jetbrains.kotlinx:kotlinx-coroutines-test:$coroutinesVersion")
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")
    androidTestImplementation("androidx.compose.ui:ui-test-junit4:$uiVersion")
    androidTestImplementation("androidx.compose.ui:ui-test-manifest:$uiVersion")
    androidTestImplementation("androidx.lifecycle:lifecycle-runtime-testing:$lifecycleVersion")
}