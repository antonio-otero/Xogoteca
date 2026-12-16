package es.sanclemente.xogoteca

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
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
 */
class XogosAdapter(
    private val xogos: List<Xogo>
) : RecyclerView.Adapter<XogosAdapter.XogoViewHolder>() {

    // El ViewHolder es una fila: guarda su binding (fila_xogo.xml) y sabe
    // rellenarse con un juego.
    class XogoViewHolder(private val binding: FilaXogoBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun encher(xogo: Xogo) {
            binding.tvTitulo.text = xogo.titulo
        }
    }

    // ¿Cómo es una fila vacía? Se infla fila_xogo.xml dentro de la lista
    // (parent) y se envuelve en un ViewHolder.
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): XogoViewHolder {
        val binding = FilaXogoBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return XogoViewHolder(binding)
    }

    // ¿Qué juego va en la fila de esta posición?
    override fun onBindViewHolder(holder: XogoViewHolder, position: Int) {
        holder.encher(xogos[position])
    }

    // ¿Cuántas filas hay?
    override fun getItemCount(): Int = xogos.size
}
