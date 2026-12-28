plugins {
    id("com.android.application")
}

android {
    namespace = "com.armadanet.app"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.armadanet.app"
        minSdk = 33
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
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
}
