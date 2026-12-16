package es.sanclemente.xogoteca

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

/**
 * El ViewModel de la app: por él pasan TODOS los datos.
 *
 * Hasta la UD05 GUARDABA la lista. Desde la UD06 solo PREGUNTA: los datos
 * son de la base de datos (Room). Las pantallas no notan el cambio: siguen
 * observando viewModel.xogos igual que antes.
 *
 * Dos reglas:
 * - Las pantallas piden y enseñan; el ViewModel habla con el DAO.
 *   Ningún fragmento usa el DAO ni la base de datos.
 * - Un ViewModel nunca guarda vistas, bindings ni el contexto de una pantalla.
 *
 * AndroidViewModel en vez de ViewModel: recibe la Application, que hace falta
 * para abrir la base de datos. Los fragmentos lo siguen pidiendo igual, con
 * by activityViewModels(), sin factorías.
 */
class XogotecaViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = XogotecaDatabase.obter(application).xogoDao()

    // El DAO devuelve un Flow; las pantallas observan un LiveData.
    // asLiveData() convierte uno en otro. Ya no hay _xogos ni .value: el
    // ViewModel no cambia la lista, cambia la TABLA, y la lista llega sola.
    val xogos: LiveData<List<Xogo>> = dao.todos().asLiveData()

    // Las cuentas de la pestaña Pendentes, hechas por SQL
    val pendentes: LiveData<List<Xogo>> = dao.pendentes().asLiveData()
    val horasTotais: LiveData<Int> = dao.horasTotais().asLiveData()

    // Un solo juego, para la ficha. También se observa: si el juego cambia
    // en la tabla, la ficha se entera.
    fun xogo(id: Int): LiveData<Xogo?> = dao.porId(id).asLiveData()

    // Las funciones suspend del DAO se lanzan en una CORRUTINA: un trabajo
    // que se hace aparte sin parar la pantalla. viewModelScope.launch { } es
    // la receta: si el ViewModel desaparece, sus corrutinas se cancelan.
    fun engadir(titulo: String, plataforma: Int, horas: Int, rematado: Boolean) {
        viewModelScope.launch {
            // Sin id: lo pone la base de datos (id = 0 por defecto)
            dao.inserir(
                Xogo(titulo = titulo, plataforma = plataforma, horas = horas, rematado = rematado)
            )
        }
    }

    // Los juegos de muestra traen su id puesto (1, 2, 3...). Si se insertan
    // así, la segunda vez chocarían con los que ya están. copy(id = 0) hace
    // una copia de cada uno sin id, para que la base de datos les ponga otro.
    fun engadirMostra() {
        viewModelScope.launch {
            dao.inserirVarios(MeusXogos.xogos.map { it.copy(id = 0) })
        }
    }

    fun actualizar(xogo: Xogo) {
        viewModelScope.launch {
            dao.actualizar(xogo)
        }
    }

    fun borrar(xogo: Xogo) {
        viewModelScope.launch {
            dao.borrar(xogo)
        }
    }

    // Deshacer un borrado: volver a insertar EL MISMO juego, con su mismo id.
    // Como ese id ya está libre (se acaba de borrar), no choca con nadie, y
    // el juego vuelve exactamente igual que estaba.
    fun recuperar(xogo: Xogo) {
        viewModelScope.launch {
            dao.inserir(xogo)
        }
    }

    fun baleirar() {
        viewModelScope.launch {
            dao.borrarTodos()
        }
    }
}
