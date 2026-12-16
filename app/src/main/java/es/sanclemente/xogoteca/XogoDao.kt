package es.sanclemente.xogoteca

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

/**
 * El DAO (Data Access Object): QUÉ se le puede pedir a la tabla de juegos.
 *
 * Es una interfaz: funciones sin cuerpo. Tú escribes la anotación (y el SQL
 * cuando hace falta) y Room escribe el código al compilar. Si el SQL tiene
 * una errata (una tabla o columna que no existe), falla AL COMPILAR, no al
 * ejecutar.
 *
 * Dos tipos de función:
 * - Consultas que devuelven Flow: no dan la lista una vez, la vuelven a dar
 *   CADA VEZ QUE LA TABLA CAMBIA. Es lo que hace que la pantalla se entere sola.
 * - Cambios con suspend: escribir en disco tarda, y Android no deja hacerlo en
 *   el hilo que dibuja la pantalla. suspend = «puede esperar sin bloquear»;
 *   se llaman dentro de una corrutina (viewModelScope.launch en el ViewModel).
 */
@Dao
interface XogoDao {

    // ORDER BY: la lista llega ya ordenada por título; «Ordenar» sobra
    @Query("SELECT * FROM xogos ORDER BY titulo")
    fun todos(): Flow<List<Xogo>>

    // :id es el parámetro de la función usado dentro del SQL.
    // Xogo? porque puede no haber ningún juego con ese id.
    @Query("SELECT * FROM xogos WHERE id = :id")
    fun porId(id: Int): Flow<Xogo?>

    @Insert
    suspend fun inserir(xogo: Xogo)

    @Insert
    suspend fun inserirVarios(xogos: List<Xogo>)

    // Room borra la fila cuya CLAVE PRIMARIA es la del juego que recibe
    // (el resto de campos le dan igual)
    @Delete
    suspend fun borrar(xogo: Xogo)

    @Query("DELETE FROM xogos")
    suspend fun borrarTodos()
}
