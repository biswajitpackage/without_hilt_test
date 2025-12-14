
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")

}

dependencies {
    implementation("org.jetbrains.kotlin:kotlin-stdlib:2.0.20")  // ✅ Match plugin version
}


android {
    namespace = "com.myvoice.myp21" // Changed namespace
    compileSdk = 36

    defaultConfig {
        applicationId = "com.myvoice.myp21" // Changed applicationId
        minSdk = 24
        targetSdk = 35
        //old
        versionCode = 122
        versionName = "2.1.7"


        multiDexEnabled = true
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            isDebuggable = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            ndk {
                debugSymbolLevel = "FULL"
            }

        }
        debug {
            isDebuggable = true

        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlin {
        compilerOptions {
            jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
        }
    }
    buildFeatures {
        dataBinding = true
        viewBinding = true
        buildConfig = true
    }

    lint {
        baseline = file("lint-baseline.xml")
        checkReleaseBuilds = false
        abortOnError = false
    }
packaging {
        jniLibs {
            useLegacyPackaging = false
        }
        resources {
            excludes += "/META-INF/NOTICE.md"
        }
    }

    packagingOptions {
        resources {
            excludes += "META-INF/INDEX.LIST"
        }
    }
}



dependencies {
    implementation("androidx.activity:activity:1.10.1")

    // Test Dependencies
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")
    implementation("com.google.android.material:material:1.13.0")
    implementation("org.jetbrains.kotlin:kotlin-stdlib:2.2.0")  // Add this (or the version you chose)

    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.9.0")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.9.0")

    // AndroidX Core & UI
    implementation("androidx.core:core-ktx:1.12.0")
    implementation("androidx.appcompat:appcompat:1.6.1")
    implementation("com.google.android.material:material:1.10.0") // Consider updating
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")
    implementation("androidx.compose.ui:ui-graphics-android:1.5.4")
    implementation("androidx.activity:activity-ktx:1.8.0")

}
