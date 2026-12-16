package es.sanclemente.xogoteca

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.recyclerview.widget.RecyclerView
import coil3.load
import coil3.request.error
import coil3.request.placeholder
import es.sanclemente.xogoteca.databinding.FilaXogoBinding

/**
 * El adaptador de la lista: el que sabe convertir cada Xogo en una fila.
 *
 * El RecyclerView no crea una fila por juego: crea solo las que caben en
 * pantalla (y alguna más) y las RECICLA al hacer scroll, rellenándolas con
 * otro juego. Por eso el adaptador tiene tres funciones separadas:
 *   onCreateViewHolder → crear una fila vacía (pocas veces)
 *   onBindViewHolder   → rellenar una fila con el juego de una posición (muchas veces)
 *   getItemCount       → cuántos juegos hay
 *
 * Desde LiveData la lista ya no llega en el constructor: el adaptador se crea
 * vacío y la recibe con actualizar() cada vez que cambia.
 */
class XogosAdapter(
    // Qué hacer al pulsar una fila. Es una FUNCIÓN que recibe el juego
    // pulsado: el adaptador no decide qué pasa, lo decide el fragmento que
    // lo crea (enseñar un Toast, abrir la ficha...).
    private val aoPulsar: (Xogo) -> Unit
) : RecyclerView.Adapter<XogosAdapter.XogoViewHolder>() {

    // La lista que se está enseñando ahora mismo
    private var xogos: List<Xogo> = emptyList()

    // Cambiar la lista entera y avisar al RecyclerView de que lo redibuje todo.
    // notifyDataSetChanged es la forma más sencilla (y menos eficiente): sirve
    // para listas pequeñas como esta. El aviso de Android Studio se silencia.
    @SuppressLint("NotifyDataSetChanged")
    fun actualizar(novos: List<Xogo>) {
        xogos = novos
        notifyDataSetChanged()
    }

    // El ViewHolder es una fila: guarda su binding (fila_xogo.xml) y sabe
    // rellenarse con un juego.
    class XogoViewHolder(private val binding: FilaXogoBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun encher(xogo: Xogo) {
            // Los recursos (textos, arrays) se sacan del contexto de la propia fila
            val recursos = binding.root.resources
            val plataforma = recursos.getStringArray(R.array.plataformas)[xogo.plataforma]

            binding.tvTitulo.text = xogo.titulo
            binding.tvDetalle.text = recursos.getString(R.string.fila_detalle, plataforma, xogo.horas)
            // Hay que dar valor SIEMPRE, también cuando es false: la fila se
            // recicla y podría traer el icono visible de un juego anterior.
            binding.ivRematado.isVisible = xogo.rematado

            // Extra: la miniatura. Coil la descarga, la guarda en caché y la
            // pinta; mientras tanto (placeholder) o si falla o no hay URL
            // (error), el icono gris.
            // Va aquí, en encher, por el reciclaje: cada vez que una fila se
            // reutiliza para otro juego se vuelve a llamar a load, y Coil
            // cancela la descarga anterior de ese ImageView. Así nunca sale la
            // carátula de un juego en la fila de otro.
            binding.ivMiniatura.load(xogo.caratula) {
                placeholder(R.drawable.ic_caratula)
                error(R.drawable.ic_caratula)
            }
        }
    }

    // ¿Cómo es una fila vacía? Se infla fila_xogo.xml dentro de la lista
    // (parent) y se envuelve en un ViewHolder.
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): XogoViewHolder {
        val binding = FilaXogoBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return XogoViewHolder(binding)
    }

    // ¿Qué juego va en la fila de esta posición? Y qué pasa al pulsarla:
    // se llama a la función aoPulsar con ese juego.
    override fun onBindViewHolder(holder: XogoViewHolder, position: Int) {
        val xogo = xogos[position]
        holder.encher(xogo)
        holder.itemView.setOnClickListener { aoPulsar(xogo) }
    }

    // ¿Cuántas filas hay?
    override fun getItemCount(): Int = xogos.size
}
