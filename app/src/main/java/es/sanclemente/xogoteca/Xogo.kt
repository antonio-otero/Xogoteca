package es.sanclemente.xogoteca

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Un juego de la colección: el MODELO de la app.
 *
 * data class: una clase para guardar datos. Kotlin le escribe solo equals,
 * toString y copy.
 * Todo son val: un juego no se cambia; si cambia algo, se crea otro.
 *
 * Desde la UD06 es además una ENTIDAD de Room: cada Xogo es una fila de la
 * tabla «xogos», y cada propiedad, una columna. Room escribe el CREATE TABLE.
 * Un Boolean se guarda como 0 o 1 (por eso en SQL «sin terminar» es rematado = 0).
 *
 * OJO: si cambias esta clase después de haber ejecutado la app, la tabla del
 * móvil ya no coincide y la app se cierra al abrir («Room cannot verify the
 * data integrity»). Mientras desarrollas: desinstala la app y vuelve a ejecutar.
 */
@Entity(tableName = "xogos")
data class Xogo(
    // Clave primaria. autoGenerate: el número lo pone la base de datos.
    // El = 0 es «todavía no tiene número: ponle el que toque».
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val titulo: String,
    val plataforma: Int,     // la POSICIÓN dentro del array «plataformas» de strings.xml (0 = PC...)
    val horas: Int,
    val rematado: Boolean,
    // Extra: la URL de la carátula (null si no tiene). Va AL FINAL y con valor
    // por defecto para que MeusXogos y engadir sigan compilando sin tocarlos.
    // Solo se guarda la URL: la imagen tiene derechos y no va en el proyecto.
    val caratula: String? = null
)
