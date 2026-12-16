package es.sanclemente.xogoteca

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import es.sanclemente.xogoteca.databinding.FragmentFormularioBinding

/**
 * Formulario para CREAR o EDITAR un juego. El argumento idXogo dice cuál:
 *   0           → juego nuevo (desde el botón flotante de la colección)
 *   otro número → editar ese juego (desde el menú de la ficha)
 * Comprueba los campos y, si están bien, le pide al ViewModel que añada o
 * actualice el juego, y vuelve atrás.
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

    private val args: FormularioFragmentArgs by navArgs()

    // ¿Estamos editando? Un get() se calcula cada vez que se lee
    private val editando get() = args.idXogo != 0

    // Para rellenar los campos UNA sola vez (ver onViewCreated)
    private var enchido = false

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

        if (editando) {
            binding.btGardar.setText(R.string.bt_gardar_cambios)

            // Rellenar los campos con el juego, pidiéndolo igual que la ficha.
            // Solo cuando savedInstanceState == null, es decir, la PRIMERA vez
            // que se crea la pantalla: si se gira el móvil a medio editar, los
            // campos ya conservan lo que se estaba escribiendo, y el observador
            // pondría encima los datos viejos. Y solo una vez (enchido): si el
            // juego cambiara en la tabla, no se pisa lo que se está escribiendo.
            if (savedInstanceState == null) {
                viewModel.xogo(args.idXogo).observe(viewLifecycleOwner) { xogo ->
                    if (xogo != null && !enchido) {
                        enchido = true
                        binding.etTitulo.setText(xogo.titulo)
                        binding.spPlataforma.setSelection(xogo.plataforma)
                        // setText de un Int buscaría un recurso con ese número:
                        // las horas se pasan a texto con toString()
                        binding.etHoras.setText(xogo.horas.toString())
                        binding.swRematado.isChecked = xogo.rematado
                    }
                }
            }
        }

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
                val plataforma = binding.spPlataforma.selectedItemPosition
                val rematado = binding.swRematado.isChecked

                if (editando) {
                    // Un Xogo con el MISMO id y los datos nuevos: @Update
                    // cambia la fila que tiene esa clave
                    viewModel.actualizar(Xogo(args.idXogo, titulo, plataforma, horas, rematado))
                    Toast.makeText(requireContext(), R.string.aviso_actualizado, Toast.LENGTH_SHORT).show()
                } else {
                    viewModel.engadir(titulo, plataforma, horas, rematado)
                    Toast.makeText(
                        requireContext(),
                        getString(R.string.aviso_gardado, titulo),
                        Toast.LENGTH_SHORT
                    ).show()
                }
                // Volver a la pantalla anterior (colección o ficha), como la flecha
                findNavController().navigateUp()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
