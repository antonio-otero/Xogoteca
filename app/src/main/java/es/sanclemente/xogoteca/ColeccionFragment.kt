package es.sanclemente.xogoteca

import android.os.Bundle
import android.view.LayoutInflater
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import androidx.core.view.MenuProvider
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.Lifecycle
import androidx.navigation.fragment.findNavController
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.snackbar.Snackbar
import es.sanclemente.xogoteca.databinding.FragmentColeccionBinding

/**
 * Pantalla «Colección»: la de inicio. Enseña la lista de juegos, tiene su
 * propio menú en la barra de arriba y un botón flotante (+) que abre el
 * formulario.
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

    // El ViewModel compartido. activityViewModels(): el de la ACTIVITY, el
    // mismo objeto para todos los fragmentos. Con viewModels() a secas cada
    // fragmento tendría el suyo y volveríamos a tener copias separadas.
    private val viewModel: XogotecaViewModel by activityViewModels()

    // El menú de esta pantalla. Un MenuProvider tiene dos funciones:
    // - onCreateMenu: qué opciones hay (se inflan desde res/menu).
    // - onMenuItemSelected: qué pasa al pulsar cada una. Devuelve true si la
    //   opción era nuestra y la hemos atendido; false si no era nuestra.
    private val menuColeccion = object : MenuProvider {

        override fun onCreateMenu(menu: Menu, menuInflater: MenuInflater) {
            menuInflater.inflate(R.menu.menu_coleccion, menu)
        }

        override fun onMenuItemSelected(menuItem: MenuItem): Boolean {
            return when (menuItem.itemId) {
                // OJO: el ViewModel cambia la lista, pero la pantalla NO se
                // entera: el adaptador sigue con la lista vieja. Solo se ve el
                // cambio al salir y volver (cambiar de pestaña). Es el problema
                // que resuelve LiveData, en el paso siguiente.
                R.id.accion_ordenar -> {
                    viewModel.ordenar()
                    amosarAviso(R.string.aviso_ordenar)
                    true
                }
                R.id.accion_baleirar -> {
                    viewModel.baleirar()
                    amosarAviso(R.string.aviso_baleirar)
                    true
                }
                else -> false
            }
        }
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

    // 2. Cuando la vista ya existe se conectan los botones, listas, menús...
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // La lista: se le da un adaptador con los juegos DEL VIEWMODEL y lo
        // que hay que hacer al pulsar una fila. La lambda { xogo -> ... } es la
        // función aoPulsar del adaptador: navega a la ficha pasando el id.
        binding.rvXogos.adapter = XogosAdapter(viewModel.xogos) { xogo ->
            val accion = ColeccionFragmentDirections.accionColeccionADetalle(xogo.id)
            findNavController().navigate(accion)
        }
        // El texto de «colección vacía» solo se ve si no hay juegos.
        // isVisible = false equivale a visibility = View.GONE.
        binding.tvBaleiro.isVisible = viewModel.xogos.isEmpty()

        // El menú se cuelga de la BARRA (la Toolbar es un MenuHost) y no de la
        // Activity: así no hace falta setSupportActionBar.
        // Los dos últimos parámetros hacen que el menú se vea solo mientras
        // esta pantalla está en primer plano: al cambiar de pestaña desaparece
        // solo, y al volver aparece otra vez (sin duplicarse).
        val barra = requireActivity().findViewById<MaterialToolbar>(R.id.toolbar)
        barra.addMenuProvider(menuColeccion, viewLifecycleOwner, Lifecycle.State.RESUMED)

        // El botón flotante navega al formulario con la acción del grafo.
        // ColeccionFragmentDirections la genera Safe Args al compilar (si no
        // existe, falta hacer Build › Assemble Project tras cambiar el grafo).
        binding.fabEngadir.setOnClickListener {
            val accion = ColeccionFragmentDirections.accionColeccionAFormulario()
            findNavController().navigate(accion)
        }
    }

    // Un aviso abajo con Snackbar. A diferencia del Toast, el Snackbar es una
    // vista de nuestra pantalla: se puede colocar y puede llevar un botón.
    // setAnchorView lo pone encima del botón flotante para no taparlo.
    private fun amosarAviso(texto: Int) {
        Snackbar.make(binding.root, texto, Snackbar.LENGTH_SHORT)
            .setAnchorView(binding.fabEngadir)
            .show()
    }

    // 3. La vista se destruye: se suelta el binding para no retener vistas
    //    que ya no se ven (sería una fuga de memoria).
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
