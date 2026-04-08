plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    id("kotlin-parcelize")
}

android {
    namespace = "com.example.task1"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.task1"
        minSdk = 24
        targetSdk = 35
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
    buildFeatures {
        viewBinding = true
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}

tasks.register("fixResources") {
    doLast {
        val layoutDir = file("src/main/res/layout")
        val drawableDir = file("src/main/res/drawable")
        val m = mapOf("photo1.jpg" to "photo1.jpg", "photo2.jpg" to "photo2.jpg", "photo4.jpg" to "photo4.jpg", "phptp3.jpg" to "photo3.jpg")
        m.forEach { (k, v) ->
            val f = File(layoutDir, k)
            if (f.exists()) {
                val dest = File(drawableDir, v)
                if (f.renameTo(dest)) {
                    println("Successfully moved $k to ${dest.path}")
                } else {
                    println("Failed to move $k")
                }
            }
        }
    }
}
