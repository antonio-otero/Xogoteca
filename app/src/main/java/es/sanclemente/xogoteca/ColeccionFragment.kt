package es.sanclemente.xogoteca

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import es.sanclemente.xogoteca.databinding.FragmentColeccionBinding

/**
 * Pantalla «Colección»: la de inicio. De momento solo enseña un texto.
 */
class ColeccionFragment : Fragment() {

    // El patrón del binding en un fragmento:
    // - _binding guarda el binding y puede ser null (la vista de un fragmento
    //   se destruye antes que el propio fragmento).
    // - binding es la forma cómoda de usarlo sin poner ?. por todas partes.
    //   Si alguien lo usa cuando la vista ya no existe, falla con un mensaje
    //   claro en vez de un NullPointerException sin explicación.
    private var _binding: FragmentColeccionBinding? = null
    private val binding get() = checkNotNull(_binding) {
        "No se puede acceder al binding porque es nulo. ¿Está visible la vista?"
    }

    // 1. Crear la vista: inflar el layout con su clase de binding.
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentColeccionBinding.inflate(inflater, container, false)
        return binding.root
    }

    // 2. Cuando la vista ya existe se conectan los botones, listas, etc.
    //    (en esta pantalla todavía no hay nada que conectar).
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
    }

    // 3. La vista se destruye: se suelta el binding para no retener vistas
    //    que ya no se ven (sería una fuga de memoria).
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
