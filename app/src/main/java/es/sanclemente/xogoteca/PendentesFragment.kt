package es.sanclemente.xogoteca

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import es.sanclemente.xogoteca.databinding.FragmentPendentesBinding

/**
 * Pantalla «Pendentes». De momento solo enseña un texto; más adelante
 * resumirá los juegos sin terminar.
 *
 * Mismo patrón del binding que ColeccionFragment (allí está explicado).
 */
class PendentesFragment : Fragment() {

    private var _binding: FragmentPendentesBinding? = null
    private val binding get() = checkNotNull(_binding) {
        "No se puede acceder al binding porque es nulo. ¿Está visible la vista?"
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPendentesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
