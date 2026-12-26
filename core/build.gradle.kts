import java.util.Properties

plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.ksp)
}

val localProperties = Properties()
val localPropertiesFile = rootProject.file("local.properties")
if (localPropertiesFile.exists()) {
    val contents = providers.fileContents(rootProject.layout.projectDirectory.file("local.properties")).asBytes.get()
    localProperties.load(contents.inputStream())
}

android {
    namespace = "com.example.core"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        minSdk = 24

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        consumerProguardFiles("consumer-rules.pro")

        val baseUrl: String = localProperties.getProperty("BASE_URL") ?: "https://api.github.com/"
        buildConfigField("String", "BASE_URL", "\"$baseUrl\"")

        val hostName: String = localProperties.getProperty("HOST_NAME") ?: "xxx"
        buildConfigField("String", "HOST_NAME", "\"$hostName\"")

        val prefKey: String = localProperties.getProperty("PREF_KEY") ?: "xxx"
        buildConfigField("String", "PREF_KEY", "\"$prefKey\"")

        val dbKey: String = localProperties.getProperty("DB_KEY") ?: "xxx"
        buildConfigField("String", "DB_KEY", "\"$dbKey\"")
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    buildFeatures {
        buildConfig = true
    }

}

dependencies {
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.core.ktx)
    implementation(libs.material)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)

    // Retrofit
    implementation(libs.retrofit)

    // Logging
    implementation(libs.logging.interceptor)

    // Moshi
    api(libs.converter.moshi)
    api(libs.moshi.kotlin)
    /**
     * kenapa menggunakan api bukan implementation?
     * karena agar bisa di ekspose dan digunakan oleh module app
     * atau aplikasi yang mengkonsumsi modul core
     * */


    // Coroutines
    implementation(libs.kotlinx.coroutines.android)

    // Room
    api(libs.androidx.room.runtime)
    api(libs.androidx.room.ktx)
    ksp(libs.androidx.room.compiler)

    // koin
    implementation(libs.koin.android)

    // Encryption (Jetpack security)
    implementation(libs.androidx.security.crypto)

    // Encryption (Secure Preference)
    implementation(libs.secure.preferences.lib)

    // SQLCipher
    implementation(libs.android.database.sqlcipher)
    implementation(libs.androidx.sqlite.ktx)
}