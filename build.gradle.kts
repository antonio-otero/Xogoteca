// build.gradle.kts (raíz del proyecto): aquí los plugins solo se DECLARAN,
// con su versión y «apply false». Se aplican en app/build.gradle.kts.
plugins {
    alias(libs.plugins.android.application) apply false
    // KSP: procesa las anotaciones de Room (@Entity, @Dao...) al compilar
    alias(libs.plugins.ksp) apply false
    // Safe Args: genera clases para navegar pasando argumentos con su tipo.
    // Siempre «safeargs.kotlin», nunca «safeargs» a secas.
    id("androidx.navigation.safeargs.kotlin") version "2.10.2" apply false
}
