package es.sanclemente.xogoteca

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.navArgs
import es.sanclemente.xogoteca.databinding.FragmentDetalleBinding

/**
 * La ficha de un juego. Se llega pulsando una fila de la colección, que pasa
 * el id del juego como argumento (Safe Args).
 *
 * Mismo patrón del binding que ColeccionFragment (allí está explicado).
 */
class DetalleFragment : Fragment() {

    private var _binding: FragmentDetalleBinding? = null
    private val binding get() = checkNotNull(_binding) {
        "No se puede acceder al binding porque es nulo. ¿Está visible la vista?"
    }

    // Los argumentos que llegan por navegación. DetalleFragmentArgs lo genera
    // Safe Args a partir del <argument> del grafo; «by navArgs()» lo rellena
    // la primera vez que se usa.
    private val args: DetalleFragmentArgs by navArgs()

    // El mismo ViewModel que la colección y el formulario (ver ColeccionFragment)
    private val viewModel: XogotecaViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDetalleBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Se le pide el juego al ViewModel por su id (así también se
        // encuentran los añadidos con el formulario). Puede no existir (null):
        // con ?: return se sale de la función y la ficha se queda vacía.
        val xogo = viewModel.buscar(args.idXogo) ?: return

        // La plataforma es una posición: el texto se busca en el array
        val plataforma = resources.getStringArray(R.array.plataformas)[xogo.plataforma]

        binding.tvTitulo.text = xogo.titulo
        binding.tvPlataforma.text = getString(R.string.detalle_plataforma, plataforma)
        binding.tvHoras.text = getString(R.string.detalle_horas, xogo.horas)
        binding.tvEstado.text = getString(
            if (xogo.rematado) R.string.estado_rematado else R.string.estado_pendente
        )
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
