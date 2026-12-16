// app/build.gradle.kts: aquí los plugins se APLICAN. KSP antes de Safe Args,
// y Safe Args siempre el último.
// Sin org.jetbrains.kotlin.android: desde AGP 9.0 el soporte de Kotlin va integrado.
plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.ksp)
    id("androidx.navigation.safeargs.kotlin")
}

android {
    namespace = "es.sanclemente.xogoteca"   // el paquete de la clase R y de los bindings
    compileSdk = 37

    defaultConfig {
        applicationId = "es.sanclemente.xogoteca"   // el «DNI» de la app en el móvil
        minSdk = 24
        targetSdk = 36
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

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    // Genera una clase de binding por cada layout: activity_main.xml → ActivityMainBinding
    buildFeatures {
        viewBinding = true
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.activity)
    implementation(libs.material)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.navigation.fragment.ktx)
    implementation(libs.androidx.navigation.ui.ktx)
    implementation(libs.androidx.recyclerview)   // la lista de juegos (UD05)
    implementation(libs.androidx.lifecycle.viewmodel)   // el ViewModel (UD05)
    implementation(libs.androidx.lifecycle.livedata)    // LiveData (UD05)

    // Room (UD06). room-compiler va con ksp(...), no con implementation(...):
    // no va dentro de la app, se usa al compilar para escribir el código del
    // DAO y de la base de datos. No hace falta room-ktx: vacío desde Room 2.7.
    implementation(libs.androidx.room.runtime)
    ksp(libs.androidx.room.compiler)

    // Extra: carátulas
    implementation(libs.coil)                  // carga imágenes en un ImageView
    implementation(libs.coil.network.okhttp)   // y las descarga de internet (sin esto no carga ninguna)
}
