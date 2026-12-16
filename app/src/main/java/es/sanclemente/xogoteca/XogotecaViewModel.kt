package es.sanclemente.xogoteca

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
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

    // La lista va dentro de un LiveData: un «contenedor que avisa». Cada vez
    // que cambia su .value, avisa a quien lo esté observando, y la pantalla
    // se redibuja sola (ya no hay que salir y volver).
    //
    // Dos propiedades, el patrón de siempre:
    // - _xogos (privada, Mutable): solo el ViewModel la cambia.
    // - xogos (pública, LiveData a secas): las pantallas solo pueden observarla.
    private val _xogos = MutableLiveData(MeusXogos.xogos)
    val xogos: LiveData<List<Xogo>> = _xogos

    // .value es el valor actual. Puede ser null para Kotlin, así que
    // orEmpty() lo convierte en una lista vacía si lo fuera.
    fun buscar(id: Int): Xogo? = _xogos.value.orEmpty().find { it.id == id }

    fun engadir(titulo: String, plataforma: Int, horas: Int, rematado: Boolean) {
        val actuais = _xogos.value.orEmpty()
        // El id nuevo: uno más que el mayor que haya (1 si la lista está vacía)
        val novoId = (actuais.maxOfOrNull { it.id } ?: 0) + 1
        // Se asigna una lista NUEVA a .value: eso es lo que dispara el aviso
        _xogos.value = actuais + Xogo(novoId, titulo, plataforma, horas, rematado)
    }

    fun ordenar() {
        _xogos.value = _xogos.value.orEmpty().sortedBy { it.titulo.lowercase() }
    }

    fun baleirar() {
        _xogos.value = emptyList()
    }
}
