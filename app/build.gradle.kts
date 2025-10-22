plugins {
    id("com.android.application") version "8.1.2"
    kotlin("android") version "1.9.0" // 如果不用Kotlin可以去掉这行和依赖
}

android {
    namespace = "top.yzljc.openhtml"
    testNamespace = "top.yzljc.openhtml.test"
    compileSdk = 33

    defaultConfig {
        applicationId = "top.yzljc.openhtml"
        minSdk = 21
        targetSdk = 33
        versionCode = 1
        versionName = "1.0"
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
}

dependencies {
    implementation("androidx.appcompat:appcompat:1.6.1")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")
    implementation("androidx.swiperefreshlayout:swiperefreshlayout:1.1.0")
    implementation("org.jetbrains.kotlin:kotlin-stdlib:1.9.0")
}

tasks.withType<org.jetbrains.kotlin.gradle.tasks.KotlinCompile>().configureEach {
    kotlinOptions {
        jvmTarget = "17"
    }
}