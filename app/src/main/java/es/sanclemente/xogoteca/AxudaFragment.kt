package es.sanclemente.xogoteca

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import es.sanclemente.xogoteca.databinding.FragmentAxudaBinding

/**
 * Pantalla «Axuda»: un texto fijo. No cambia en toda la app.
 *
 * Mismo patrón del binding que ColeccionFragment (allí está explicado).
 */
class AxudaFragment : Fragment() {

    private var _binding: FragmentAxudaBinding? = null
    private val binding get() = checkNotNull(_binding) {
        "No se puede acceder al binding porque es nulo. ¿Está visible la vista?"
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAxudaBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
