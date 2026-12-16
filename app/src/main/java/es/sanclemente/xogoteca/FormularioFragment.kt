package es.sanclemente.xogoteca

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.google.android.material.snackbar.Snackbar
import es.sanclemente.xogoteca.databinding.FragmentFormularioBinding

/**
 * Formulario para añadir un juego. Se llega desde el botón flotante de la
 * colección. Comprueba que los campos no estén vacíos; todavía NO guarda nada:
 * no hay ningún sitio donde guardar (eso llega con el ViewModel, en la UD05).
 *
 * Mismo patrón del binding que ColeccionFragment (allí está explicado).
 */
class FormularioFragment : Fragment() {

    private var _binding: FragmentFormularioBinding? = null
    private val binding get() = checkNotNull(_binding) {
        "No se puede acceder al binding porque es nulo. ¿Está visible la vista?"
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFormularioBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btGardar.setOnClickListener {
            // Los campos se leen AQUÍ, al pulsar: en onViewCreated todavía
            // están vacíos, porque el usuario aún no ha escrito nada.
            // trim() quita los espacios de los lados: «   » cuenta como vacío.
            val titulo = binding.etTitulo.text.toString().trim()
            val horas = binding.etHoras.text.toString().trim()

            // El error se enseña en el propio campo (en rojo, debajo).
            // Con null se borra: así desaparece cuando el campo ya está bien.
            binding.tilTitulo.error =
                if (titulo.isEmpty()) getString(R.string.erro_titulo_baleiro) else null
            binding.tilHoras.error =
                if (horas.isEmpty()) getString(R.string.erro_horas_baleiras) else null

            if (titulo.isNotEmpty() && horas.isNotEmpty()) {
                amosarListo(titulo)
            }
        }
    }

    // Snackbar con un botón: setAction pone el texto del botón y lo que hace.
    // getString(id, titulo) rellena el hueco %1$s del texto aviso_listo.
    private fun amosarListo(titulo: String) {
        Snackbar.make(binding.root, getString(R.string.aviso_listo, titulo), Snackbar.LENGTH_LONG)
            .setAction(R.string.accion_limpar) {
                binding.etTitulo.setText("")
                binding.etHoras.setText("")
                binding.swRematado.isChecked = false
            }
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
