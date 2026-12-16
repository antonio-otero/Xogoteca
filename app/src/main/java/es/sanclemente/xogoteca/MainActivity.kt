package es.sanclemente.xogoteca

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import es.sanclemente.xogoteca.databinding.ActivityMainBinding

/**
 * La única Activity de la app.
 *
 * Una sola Activity y muchas pantallas: cada pantalla es un fragmento, y la
 * Activity solo pone el «marco» que no cambia (la barra de arriba) y el hueco
 * donde se van cambiando los fragmentos (el contenedor de navegación).
 */
class MainActivity : AppCompatActivity() {

    // ViewBinding: una clase generada a partir de activity_main.xml con una
    // propiedad por cada vista que tiene id (toolbar, nav_host...).
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // La app dibuja por debajo de la barra de estado y de la de gestos...
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // ...así que hay que dejarles sitio con un relleno (padding) del tamaño
        // de esas barras. Ya está hecho: no hay que tocarlo.
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val barras = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(barras.left, barras.top, barras.right, barras.bottom)
            insets
        }

        // El NavController es quien cambia de pantalla. Vive dentro del
        // NavHostFragment, que es el FragmentContainerView de activity_main.xml.
        val navHost = supportFragmentManager.findFragmentById(R.id.nav_host) as NavHostFragment
        val navController = navHost.navController

        // Conectar la barra de arriba con el NavController: el título cambia
        // solo con el android:label de cada destino del grafo, y aparece la
        // flecha de volver cuando no estamos en la pantalla de inicio.
        binding.toolbar.setupWithNavController(navController)
    }
}
