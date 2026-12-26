import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.ksp)
}

android {
    namespace = "com.example.mksmoviesapp"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.example.mksmoviesapp"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"

        val secretsProperties = Properties().apply {
            val content = providers.fileContents(
                rootProject.layout.projectDirectory.file("secrets.properties")
            ).asText.orNull
            if (content != null) {
                load(content.reader())
            }
        }
        fun secretValue(key: String): String =
            secretsProperties.getProperty(key)?.trim().orEmpty()

        buildConfigField("String", "TMDB_API_KEY", "\"${secretValue("TMDB_API_KEY")}\"")
        buildConfigField("String", "TMDB_BASE_URL", "\"${secretValue("TMDB_BASE_URL")}\"")
        buildConfigField("String", "TMDB_IMAGE_BASE_URL", "\"${secretValue("TMDB_IMAGE_BASE_URL")}\"")
        buildConfigField("String", "ADMOB_BANNER_AD_UNIT_ID", "\"${secretValue("ADMOB_BANNER_AD_UNIT_ID")}\"")
        buildConfigField("String", "PREF_NAME", "\"${secretValue("PREF_NAME")}\"")

        manifestPlaceholders["ADMOB_APP_ID"] = secretValue("ADMOB_APP_ID")
    }

    sourceSets.getByName("debug") {
        kotlin.directories.add("build/generated/ksp/debug/kotlin")
    }

    buildTypes {
        release {
            optimization {
                enable = false
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        compose = true
        buildConfig = true
    }
}

dependencies {
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.foundation.layout)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.foundation.layout)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.material3)
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)

    testImplementation(libs.junit)
//    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.androidx.compose.ui.tooling)
    implementation(libs.androidx.compose.material.icons.extended)

    //Dependecy
    implementation(libs.androidx.navigation.compose)

    //ViewModel
    implementation(libs.androidx.lifecycle.viewmodel.ktx)

    //LiveData
    implementation(libs.androidx.lifecycle.livedata.ktx)

    //Gson dependency
    implementation(libs.gson)

    //Retrofit Dependancy
    implementation(libs.retrofit)
    implementation(libs.converter.gson)
    implementation(libs.logging.interceptor)

    //Coroutune Dependancy
    implementation(libs.kotlinx.coroutines.android)
    implementation (libs.kotlinx.coroutines.core)
    implementation(libs.picasso)

    implementation(libs.coil.compose)
    implementation (libs.androidx.runtime.livedata)
    implementation(libs.play.services.ads)

    // Room Database
    implementation(libs.androidx.room.runtime)
    implementation(libs.androidx.room.ktx)

    // Room Compiler using KSP
    ksp(libs.androidx.room.compiler)
}