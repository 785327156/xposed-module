plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.example.xposedmodule"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.xposedmodule"
        minSdk = 26
        targetSdk = 34
        versionCode = 1
        versionName = "1.0.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {
    // YukiHookAPI：1.2.1 兼容 compileSdk 34（1.3.x 依赖 betterandroid 要求 compileSdk 37）
    implementation("com.highcapable.yukihookapi:api:1.2.1")
    // Xposed API：compileOnly，不打进 apk
    compileOnly("de.robv.android.xposed:api:82")
}
