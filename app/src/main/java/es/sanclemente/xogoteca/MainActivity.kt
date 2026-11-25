package es.sanclemente.xogoteca

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.setupWithNavController
import es.sanclemente.xogoteca.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Deja sitio a la barra de estado y a la de gestos. Ya está hecho: no hay que tocarlo.
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val barras = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(barras.left, barras.top, barras.right, barras.bottom)
            WindowInsetsCompat.CONSUMED
        }

        val navHost = supportFragmentManager.findFragmentById(R.id.nav_host) as NavHostFragment
        val navController = navHost.navController
        binding.toolbar.setupWithNavController(navController)

        // Las pantallas principales: en ellas la barra de arriba no enseña flecha
        val pantallasPrincipais = AppBarConfiguration(
            setOf(R.id.coleccionFragment, R.id.pendentesFragment, R.id.axudaFragment)
        )
        binding.toolbar.setupWithNavController(navController, pantallasPrincipais)
        binding.barraInferior.setupWithNavController(navController)


    }
}
