package es.sanclemente.xogoteca

/**
 * Un juego de la colección: el MODELO de la app.
 *
 * data class: una clase para guardar datos. Kotlin le escribe solo equals,
 * toString y copy, que usaremos más adelante.
 * Todo son val: un juego no se cambia; si cambia algo, se crea otro.
 */
data class Xogo(
    val id: Int,             // número único: con él se busca el juego y se pasa a la ficha
    val titulo: String,
    val plataforma: Int,     // la POSICIÓN dentro del array «plataformas» de strings.xml (0 = PC...)
    val horas: Int,
    val rematado: Boolean
)
