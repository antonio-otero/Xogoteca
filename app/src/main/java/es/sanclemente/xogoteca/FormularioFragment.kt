package es.sanclemente.xogoteca

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import es.sanclemente.xogoteca.databinding.FragmentFormularioBinding

/**
 * Formulario para añadir un juego. Se llega desde el botón flotante de la
 * colección. De momento solo tiene el campo del título.
 *
 * Mismo patrón del binding que ColeccionFragment (allí está explicado).
 * Ojo: si se crea con New › Fragment (Blank), Android Studio mete código de
 * ejemplo (ARG_PARAM1, newInstance...) que no hace falta: se borra entero.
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

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
