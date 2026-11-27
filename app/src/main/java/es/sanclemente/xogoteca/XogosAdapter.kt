package es.sanclemente.xogoteca

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import es.sanclemente.xogoteca.databinding.FilaXogoBinding

class XogosAdapter(
    private val xogos: List<Xogo>
) : RecyclerView.Adapter<XogosAdapter.XogoViewHolder>() {

    // Una fila: guarda su binding y sabe rellenarse
    class XogoViewHolder(private val binding: FilaXogoBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun encher(xogo: Xogo) {
            binding.tvTitulo.text = xogo.titulo
        }
    }

    // ¿Cómo es una fila vacía? Solo para las que caben en pantalla
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): XogoViewHolder {
        val binding = FilaXogoBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return XogoViewHolder(binding)
    }

    // ¿Qué pongo en la fila de esta posición?
    override fun onBindViewHolder(holder: XogoViewHolder, position: Int) {
        holder.encher(xogos[position])
    }

    // ¿Cuántas filas hay?
    override fun getItemCount(): Int = xogos.size
}