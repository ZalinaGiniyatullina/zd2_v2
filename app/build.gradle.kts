plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("kotlin-kapt")
}

android {
    namespace = "com.example.zd2_v2_giniyatullina"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.zd2_v2_giniyatullina"
        minSdk = 30
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
        vectorDrawables {
            useSupportLibrary = true
        }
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
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    kotlinOptions {
        jvmTarget = "1.8"
    }
}

dependencies {
    // Фрагменты
    implementation("androidx.fragment:fragment-ktx:1.6.2")
    // lifecycleScope для запросов к Room
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.6.2")
    // Список
    implementation("androidx.recyclerview:recyclerview:1.3.2")
    // ROOM
    implementation("androidx.room:room-runtime:2.6.1")
    implementation("androidx.room:room-ktx:2.6.1")
    kapt("androidx.room:room-compiler:2.6.1")
    // Запросы к Spoonacular API
    implementation("com.android.volley:volley:1.2.1")
}
