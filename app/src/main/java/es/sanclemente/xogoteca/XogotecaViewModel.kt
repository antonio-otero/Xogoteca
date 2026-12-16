package es.sanclemente.xogoteca

import androidx.lifecycle.ViewModel

/**
 * El ViewModel de la app: el ÚNICO sitio donde viven los juegos.
 *
 * Problema que resuelve: cada pantalla tenía su propia copia de los datos
 * (MeusXogos), así que el formulario no podía añadir un juego a la colección.
 * Ahora todas las pantallas piden el MISMO ViewModel y le preguntan a él.
 *
 * Dos reglas:
 * - Las pantallas piden y enseñan; el ViewModel guarda y cambia los datos.
 * - Un ViewModel nunca guarda vistas, bindings ni el contexto: vive más que
 *   las pantallas (sobrevive, por ejemplo, a girar el móvil).
 */
class XogotecaViewModel : ViewModel() {

    // La lista de juegos. Empieza con los de muestra.
    // Es una List (no se puede cambiar por dentro): para «cambiarla» se crea
    // una lista nueva y se sustituye entera. private set: solo el ViewModel
    // puede sustituirla; las pantallas solo la leen.
    var xogos: List<Xogo> = MeusXogos.xogos
        private set

    fun buscar(id: Int): Xogo? = xogos.find { it.id == id }

    fun engadir(titulo: String, plataforma: Int, horas: Int, rematado: Boolean) {
        // El id nuevo: uno más que el mayor que haya (1 si la lista está vacía)
        val novoId = (xogos.maxOfOrNull { it.id } ?: 0) + 1
        // lista + elemento = una lista NUEVA con el elemento al final
        xogos = xogos + Xogo(novoId, titulo, plataforma, horas, rematado)
    }

    fun ordenar() {
        // sortedBy devuelve una lista nueva ordenada; lowercase() para que
        // «hades» y «Hades» vayan juntos
        xogos = xogos.sortedBy { it.titulo.lowercase() }
    }

    fun baleirar() {
        xogos = emptyList()
    }
}
