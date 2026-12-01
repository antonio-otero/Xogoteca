package es.sanclemente.xogoteca

import android.os.Bundle
import android.view.LayoutInflater
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.view.MenuProvider
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.navigation.fragment.findNavController
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.snackbar.Snackbar
import es.sanclemente.xogoteca.databinding.FragmentColeccionBinding

class ColeccionFragment : Fragment() {

    private var _binding: FragmentColeccionBinding? = null
    private val binding get() = checkNotNull(_binding) {
        "No se puede acceder al binding porque es nulo. ¿Está visible la vista?"
    }

    private val menuColeccion = object : MenuProvider {

        override fun onCreateMenu(menu: Menu, menuInflater: MenuInflater) {
            menuInflater.inflate(R.menu.menu_coleccion, menu)
        }

        override fun onMenuItemSelected(menuItem: MenuItem): Boolean {
            return when (menuItem.itemId) {
                R.id.accion_ordenar -> {
                    amosarAviso(R.string.aviso_ordenar)
                    true
                }
                R.id.accion_baleirar -> {
                   amosarAviso(R.string.aviso_baleirar)
                    true
                }
                else -> false
            }
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentColeccionBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        //binding.rvXogos.adapter = XogosAdapter(MeusXogos.xogos)
        binding.rvXogos.adapter = XogosAdapter(MeusXogos.xogos) { xogo ->
            Toast.makeText(requireContext(), xogo.titulo, Toast.LENGTH_SHORT).show()
        }
        binding.tvBaleiro.isVisible = false

        val barra = requireActivity().findViewById<MaterialToolbar>(R.id.toolbar)
        barra.addMenuProvider(menuColeccion, viewLifecycleOwner, Lifecycle.State.RESUMED)
        binding.fabEngadir.setOnClickListener {
            val accion = ColeccionFragmentDirections.accionColeccionAFormulario()
            findNavController().navigate(accion)

        }


    }

    // Un aviso abajo, colocado encima del botón flotante para no taparlo
    private fun amosarAviso(texto: Int) {
        Snackbar.make(binding.root, texto, Snackbar.LENGTH_SHORT)
            .setAnchorView(binding.fabEngadir)
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}