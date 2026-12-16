package es.sanclemente.xogoteca

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import es.sanclemente.xogoteca.databinding.FragmentPendentesBinding

/**
 * Pantalla «Pendentes»: cuántos juegos quedan por terminar y cuántas horas
 * llevas en total. Las dos cuentas las hace la base de datos (consultas
 * pendentes y horasTotais del DAO); el fragmento ya no cuenta ni suma nada,
 * solo enseña lo que le llega.
 *
 * Mismo patrón del binding que ColeccionFragment (allí está explicado).
 */
class PendentesFragment : Fragment() {

    private var _binding: FragmentPendentesBinding? = null
    private val binding get() = checkNotNull(_binding) {
        "No se puede acceder al binding porque es nulo. ¿Está visible la vista?"
    }

    private val viewModel: XogotecaViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPendentesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Dos LiveData, dos observadores: cada texto se actualiza por su lado
        viewModel.pendentes.observe(viewLifecycleOwner) { pendentes ->
            val n = pendentes.size
            binding.tvResumo.text = resources.getQuantityString(R.plurals.resumo_pendentes, n, n)
        }

        viewModel.horasTotais.observe(viewLifecycleOwner) { horas ->
            binding.tvHoras.text = getString(R.string.resumo_horas, horas)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
