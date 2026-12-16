package es.sanclemente.xogoteca

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

/**
 * La base de datos: qué tablas tiene (entities) y qué DAO las maneja.
 * Es siempre igual salvo los nombres: se copia tal cual.
 *
 * version: el número de versión del esquema. Si se publica la app y luego
 * cambia una tabla, se sube y se escribe una migración. Mientras se
 * desarrolla, se deja en 1 y se desinstala la app.
 * exportSchema = false: no guardar el esquema en un JSON (no nos hace falta).
 */
@Database(entities = [Xogo::class], version = 1, exportSchema = false)
abstract class XogotecaDatabase : RoomDatabase() {

    // Room escribe el cuerpo de esta función al compilar
    abstract fun xogoDao(): XogoDao

    companion object {
        // Una sola base de datos para toda la app (abrir varias a la vez
        // daría problemas). @Volatile: todos los hilos ven el mismo valor.
        @Volatile
        private var instancia: XogotecaDatabase? = null

        // Devuelve la base de datos, creándola solo la primera vez.
        // synchronized: si dos hilos llegan a la vez, solo uno la crea.
        // applicationContext: el de la app, que vive siempre (el de una
        // Activity o un fragmento se destruye).
        fun obter(context: Context): XogotecaDatabase {
            return instancia ?: synchronized(this) {
                val nova = Room.databaseBuilder(
                    context.applicationContext,
                    XogotecaDatabase::class.java,
                    "xogoteca.db"          // el archivo dentro del móvil
                ).build()
                instancia = nova
                nova
            }
        }
    }
}
