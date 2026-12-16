package es.sanclemente.xogoteca

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import es.sanclemente.xogoteca.databinding.FragmentFormularioBinding

/**
 * Formulario para añadir un juego. Se llega desde el botón flotante de la
 * colección. Comprueba los campos y, si están bien, le pide al ViewModel que
 * añada el juego y vuelve a la colección.
 *
 * Mismo patrón del binding que ColeccionFragment (allí está explicado).
 */
class FormularioFragment : Fragment() {

    private var _binding: FragmentFormularioBinding? = null
    private val binding get() = checkNotNull(_binding) {
        "No se puede acceder al binding porque es nulo. ¿Está visible la vista?"
    }

    // El mismo ViewModel que la colección (ver ColeccionFragment)
    private val viewModel: XogotecaViewModel by activityViewModels()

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
            // toIntOrNull: el número, o null si no es un número (o está vacío)
            val horas = binding.etHoras.text.toString().trim().toIntOrNull()

            // El error se enseña en el propio campo (en rojo, debajo).
            // Con null se borra: así desaparece cuando el campo ya está bien.
            binding.tilTitulo.error =
                if (titulo.isEmpty()) getString(R.string.erro_titulo_baleiro) else null
            binding.tilHoras.error =
                if (horas == null) getString(R.string.erro_horas_baleiras) else null

            if (titulo.isNotEmpty() && horas != null) {
                // selectedItemPosition: la posición elegida en el Spinner, que
                // es justo lo que guarda Xogo en «plataforma»
                viewModel.engadir(
                    titulo,
                    binding.spPlataforma.selectedItemPosition,
                    horas,
                    binding.swRematado.isChecked
                )
                Toast.makeText(
                    requireContext(),
                    getString(R.string.aviso_gardado, titulo),
                    Toast.LENGTH_SHORT
                ).show()
                // Volver a la pantalla anterior (la colección), como la flecha
                findNavController().navigateUp()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
