plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "br.com.crsoftware.calculadora"
    compileSdk = 34

    defaultConfig {
        applicationId = "br.com.crsoftware.calculadora"
        minSdk = 26
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    signingConfigs {
        create("padrao") {
            storeFile = rootProject.file("keystore/calculadora-cr.keystore")
            storePassword = "calculadoracr"
            keyAlias = "calculadora"
            keyPassword = "calculadoracr"
        }
    }

    buildTypes {
        debug { signingConfig = signingConfigs.getByName("padrao") }
        release {
            signingConfig = signingConfigs.getByName("padrao")
            isMinifyEnabled = false
        }
    }

    lint {
        checkReleaseBuilds = false
        abortOnError = false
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
    implementation("org.jetbrains.kotlin:kotlin-stdlib:1.9.24")
}
