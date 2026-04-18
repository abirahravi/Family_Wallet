plugins {
    id("com.android.application")
    id("com.google.gms.google-services")
}

android {
    namespace = "com.example.family_wallet"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.family_wallet"
        minSdk = 26
        targetSdk = 34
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
        sourceCompatibility = JavaVersion.VERSION_16
        targetCompatibility = JavaVersion.VERSION_16
    }
}
dependencies {
    // To one of these:
    implementation("com.squareup.picasso:picasso:2.71828") // More recent version

    // OR if you want the latest version (as of 2026):
    implementation("com.squareup.picasso:picasso:2.8.0")
// CircleImageView
    implementation("de.hdodenhof:circleimageview:3.1.0")
    // Material Design (Single version)
    implementation("com.google.android.material:material:1.12.0")
    implementation("com.itextpdf:itextpdf:5.5.13.3")
    // Firebase
    implementation(platform("com.google.firebase:firebase-bom:33.1.0"))
    implementation("com.google.firebase:firebase-auth")
    implementation("com.google.firebase:firebase-firestore")
    implementation("com.google.firebase:firebase-analytics")
    implementation("com.google.firebase:firebase-storage")
    implementation("androidx.core:core-ktx:1.12.0")
    implementation("androidx.appcompat:appcompat:1.6.1")
    // AndroidX
    implementation("androidx.appcompat:appcompat:1.6.1")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")
    implementation("androidx.activity:activity:1.8.0")  // Fixed version
    implementation("androidx.recyclerview:recyclerview:1.3.2")
    implementation("androidx.cardview:cardview:1.0.0")
    implementation("androidx.biometric:biometric:1.1.0")  // Stable version
    implementation("androidx.preference:preference-ktx:1.2.1")
// ML Kit Common SDK


    // ML Kit for Android (Core library for on-device APIs)
    implementation("com.google.mlkit:common:18.10.0")
// ML Kit Translation API (Latest version as of Jan 2026)
    implementation("com.google.mlkit:translate:17.0.2")
// Other libraries you might need (Ensure they are correct)
    implementation("com.google.android.gms:play-services-base:18.10.0")

// ML Kit Model Downloader
    // ML Kit Translation
    implementation("com.google.mlkit:translate:17.0.3")
// ML Kit Translation (OFFLINE)
    implementation("com.google.mlkit:translate:17.0.2")
// ML Kit Language Identification (Optional)
    implementation("com.google.mlkit:language-id:17.0.4")
    // Image loading
    implementation("com.github.bumptech.glide:glide:4.16.0")
    implementation(libs.translate)
    implementation(libs.genai.common)
    annotationProcessor("com.github.bumptech.glide:compiler:4.16.0")

    // Google Play Services
    implementation("com.google.android.gms:play-services-auth:20.7.0")
    implementation("com.google.android.gms:play-services-base:18.3.0")

    // Charts
    implementation("com.github.PhilJay:MPAndroidChart:v3.1.0")

    // Networking
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")
    implementation("com.squareup.okhttp3:okhttp:4.11.0")
    implementation("com.squareup.okhttp3:logging-interceptor:4.11.0")

    // Gson
    implementation("com.google.code.gson:gson:2.10.1")

    // PDF
    implementation("com.github.librepdf:openpdf:1.3.30")

    // Circular ImageView
    implementation("de.hdodenhof:circleimageview:3.1.0")
    implementation("com.google.code.gson:gson:2.10.1")
    // Testing
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")
}