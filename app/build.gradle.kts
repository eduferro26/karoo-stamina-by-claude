plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.example.stamina"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.stamina"
        minSdk = 23
        targetSdk = 34
        versionCode = 3
        versionName = "0.3"
    }
    // Clave fija guardada en el repo: así todas las versiones llevan la misma firma y se
    // pueden instalar unas encima de otras desde la app Companion. Sin ella, cada build de
    // GitHub Actions generaba una clave de depuración nueva y el Karoo rechazaba la actualización.
    signingConfigs {
        create("stamina") {
            storeFile = file("stamina.keystore")
            storePassword = "android"
            keyAlias = "stamina"
            keyPassword = "android"
        }
    }
    buildTypes {
        getByName("debug") { signingConfig = signingConfigs.getByName("stamina") }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
}

dependencies {
    implementation("io.hammerhead:karoo-ext:1.1.9")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.8.1")
    testImplementation("junit:junit:4.13.2")
}
