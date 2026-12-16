package es.sanclemente.xogoteca

/**
 * Los juegos de muestra, para tener algo que enseñar en la lista.
 * Desde la UD05 solo los lee el ViewModel, que empieza con ellos.
 *
 * object: una clase de la que solo hay UN ejemplar, que se usa por su nombre
 * (MeusXogos.xogos) sin crearlo con ().
 * Plataformas: 0 PC · 1 Consola · 2 Portátil · 3 Móbil
 */
object MeusXogos {
    val xogos = listOf(
        Xogo(1, "Elden Ring", 0, 120, true),
        Xogo(2, "Grand Theft Auto VI", 1, 0, false),
        Xogo(3, "Satisfactory", 0, 210, false),
        Xogo(4, "Red Dead Redemption 2", 1, 85, true),
        Xogo(5, "Outer Wilds", 0, 22, true),
        Xogo(6, "Baldur's Gate 3", 0, 150, false),
        Xogo(7, "Minecraft", 0, 400, false),
        Xogo(8, "Balatro", 3, 60, false),
        Xogo(9, "Mindustry", 0, 45, false),
        Xogo(10, "Bloons TD 6", 3, 80, false),
        Xogo(11, "Hollow Knight", 2, 48, true),
        Xogo(12, "Factorio", 0, 300, false),
        Xogo(13, "Stardew Valley", 2, 95, true),
        Xogo(14, "Hades", 2, 55, true),
        Xogo(15, "Terraria", 0, 130, true),
        Xogo(16, "Slay the Spire", 3, 70, false),
        Xogo(17, "The Witcher 3", 1, 110, true),
        Xogo(18, "Celeste", 2, 18, true),
        Xogo(19, "Vampire Survivors", 3, 25, true),
        Xogo(20, "Subnautica", 0, 40, true)
    )

    // Devuelve el juego con ese id, o null si no hay ninguno.
    // find recorre la lista y se queda con el primero que cumple la condición.
    // El ? de Xogo? avisa de que puede no encontrarlo.
    fun buscar(id: Int): Xogo? = xogos.find { it.id == id }
}
