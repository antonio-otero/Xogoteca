package es.sanclemente.xogoteca

import android.os.Bundle
import android.view.LayoutInflater
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import androidx.core.view.MenuProvider
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.Lifecycle
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import coil3.load
import coil3.request.crossfade
import coil3.request.error
import coil3.request.placeholder
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.snackbar.Snackbar
import es.sanclemente.xogoteca.databinding.FragmentDetalleBinding

/**
 * La ficha de un juego. Se llega pulsando una fila de la colección, que pasa
 * el id del juego como argumento (Safe Args). Desde su menú se edita o se
 * borra el juego.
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

    // El juego que se está enseñando. Para borrar hace falta el juego entero
    // (Room borra por la clave, pero recibe un Xogo), y para Desfacer, todos
    // sus datos. Se guarda cuando llega al observador.
    private var xogoActual: Xogo? = null

    // El menú de la ficha: el mismo mecanismo que el de la colección
    private val menuDetalle = object : MenuProvider {

        override fun onCreateMenu(menu: Menu, menuInflater: MenuInflater) {
            menuInflater.inflate(R.menu.menu_detalle, menu)
        }

        override fun onMenuItemSelected(menuItem: MenuItem): Boolean {
            return when (menuItem.itemId) {
                R.id.accion_editar -> {
                    editar()
                    true
                }
                R.id.accion_borrar -> {
                    borrar()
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
        _binding = FragmentDetalleBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val barra = requireActivity().findViewById<MaterialToolbar>(R.id.toolbar)
        barra.addMenuProvider(menuDetalle, viewLifecycleOwner, Lifecycle.State.RESUMED)

        // Ya no hay lista guardada donde buscar: se le pregunta a la base de
        // datos, OBSERVANDO un LiveData con un solo juego. Los datos llegan un
        // instante después de abrir la ficha, por eso se rellena dentro del
        // observador.
        viewModel.xogo(args.idXogo).observe(viewLifecycleOwner) { xogo ->
            // Puede llegar null (ese id no existe, o se acaba de borrar):
            // entonces no se hace nada
            if (xogo != null) {
                xogoActual = xogo
                encher(xogo)
            }
        }
    }

    // Rellenar los cuatro textos con un juego
    private fun encher(xogo: Xogo) {
        // La plataforma es una posición: el texto se busca en el array
        val plataforma = resources.getStringArray(R.array.plataformas)[xogo.plataforma]

        binding.tvTitulo.text = xogo.titulo
        binding.tvPlataforma.text = getString(R.string.detalle_plataforma, plataforma)
        binding.tvHoras.text = getString(R.string.detalle_horas, xogo.horas)
        binding.tvEstado.text = getString(
            if (xogo.rematado) R.string.estado_rematado else R.string.estado_pendente
        )

        // Extra: la carátula. Coil la descarga, la guarda en caché y la pinta.
        // La descarga no va en el hilo principal y no hay que escribir ninguna
        // corrutina: Coil lo hace todo por dentro (como Room con suspend).
        // crossfade: aparece con un fundido. Sin red, o sin URL, el icono gris.
        binding.ivCaratula.load(xogo.caratula) {
            crossfade(true)
            placeholder(R.drawable.ic_caratula)
            error(R.drawable.ic_caratula)
        }
    }

    // Abrir el formulario pasándole el id de este juego. Al volver, la ficha
    // ya enseña los datos nuevos sin hacer nada: está observando su juego en
    // la base de datos, y @Update lo ha cambiado.
    private fun editar() {
        val xogo = xogoActual ?: return
        val accion = DetalleFragmentDirections.accionDetalleAFormulario(xogo.id)
        findNavController().navigate(accion)
    }

    private fun borrar() {
        // Si todavía no ha llegado el juego, no hay nada que borrar
        val xogo = xogoActual ?: return
        // Se copia el ViewModel a una variable local: la acción Desfacer se
        // pulsa cuando esta ficha ya está cerrada, y así no depende de ella.
        val vm = viewModel

        vm.borrar(xogo)

        // El aviso se cuelga de LA ACTIVITY (R.id.main, el layout de
        // activity_main.xml) y no de la ficha: la ficha se cierra ahora mismo
        // con navigateUp() y un Snackbar colgado de ella desaparecería con
        // ella. setAnchorView lo pone encima de la barra inferior.
        val raiz = requireActivity().findViewById<View>(R.id.main)
        Snackbar.make(raiz, getString(R.string.aviso_borrado, xogo.titulo), Snackbar.LENGTH_LONG)
            .setAnchorView(R.id.barra_inferior)
            .setAction(R.string.accion_desfacer) {
                vm.recuperar(xogo)
            }
            .show()

        findNavController().navigateUp()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
