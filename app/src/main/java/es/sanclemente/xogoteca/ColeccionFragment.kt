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
 * Pantalla «Colección»: la de inicio. Enseña la lista de juegos (observando
 * el LiveData del ViewModel), un filtro y un contador; tiene su propio menú en
 * la barra de arriba y un botón flotante (+) que abre el formulario.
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

    // El adaptador es una propiedad: lo usan onViewCreated (para crearlo) y
    // amosar (para darle la lista cada vez que cambia).
    private val adaptador = XogosAdapter { xogo ->
        // La función aoPulsar: navega a la ficha pasando el id del juego
        val accion = ColeccionFragmentDirections.accionColeccionADetalle(xogo.id)
        findNavController().navigate(accion)
    }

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
                // El ViewModel cambia la TABLA; el Flow del DAO vuelve a dar
                // la lista, el LiveData avisa y la pantalla se redibuja sola
                // en el observador de onViewCreated.
                R.id.accion_mostra -> {
                    viewModel.engadirMostra()
                    amosarAviso(R.string.aviso_mostra)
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

        binding.rvXogos.adapter = adaptador

        // OBSERVAR el LiveData: la función { xogos -> ... } se ejecuta ahora
        // (con la lista actual) y otra vez cada vez que el ViewModel la cambie.
        // viewLifecycleOwner: solo mientras exista la vista de esta pantalla;
        // al destruirse, deja de observar sola (sin fugas ni cierres).
        viewModel.xogos.observe(viewLifecycleOwner) { xogos ->
            amosar(xogos)
        }

        // Al marcar o desmarcar el chip, se vuelve a enseñar la lista actual
        // con el filtro nuevo. Los datos no cambian: cambia lo que se enseña.
        binding.chipSenRematar.setOnCheckedChangeListener { _, _ ->
            amosar(viewModel.xogos.value.orEmpty())
        }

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

    // Todo lo que depende de la lista, en un solo sitio: la usan el
    // observador y el chip.
    private fun amosar(xogos: List<Xogo>) {
        // Con el chip marcado, solo los que no están terminados
        val visibles = if (binding.chipSenRematar.isChecked) {
            xogos.filter { !it.rematado }
        } else {
            xogos
        }
        adaptador.actualizar(visibles)
        binding.tvConta.text =
            resources.getQuantityString(R.plurals.conta_xogos, visibles.size, visibles.size)
        // El texto de «colección vacía» solo se ve si no hay nada que enseñar
        binding.tvBaleiro.isVisible = visibles.isEmpty()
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
