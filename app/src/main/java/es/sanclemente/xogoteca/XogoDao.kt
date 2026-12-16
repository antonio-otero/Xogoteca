package es.sanclemente.xogoteca

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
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

    // Solo los pendientes: lo filtra la base de datos con WHERE, en vez de
    // traer todos y filtrar en Kotlin. Un Boolean se guarda como 0 o 1.
    @Query("SELECT * FROM xogos WHERE rematado = 0 ORDER BY titulo")
    fun pendentes(): Flow<List<Xogo>>

    // La suma de las horas. Ojo: SUM de ninguna fila no da 0, da NULL, y la
    // función promete un Int. COALESCE(x, 0) devuelve 0 cuando x es NULL,
    // así que con la tabla vacía sale un 0 en vez de cerrarse la app.
    @Query("SELECT COALESCE(SUM(horas), 0) FROM xogos")
    fun horasTotais(): Flow<Int>

    @Insert
    suspend fun inserir(xogo: Xogo)

    @Insert
    suspend fun inserirVarios(xogos: List<Xogo>)

    // Room cambia la fila cuya CLAVE PRIMARIA es la del juego que recibe:
    // por eso, al editar, el Xogo nuevo lleva el MISMO id que el original
    @Update
    suspend fun actualizar(xogo: Xogo)

    // Room borra la fila cuya CLAVE PRIMARIA es la del juego que recibe
    // (el resto de campos le dan igual)
    @Delete
    suspend fun borrar(xogo: Xogo)

    @Query("DELETE FROM xogos")
    suspend fun borrarTodos()
}
