package es.sanclemente.xogoteca

// La cabecera de la tienda de Steam de un juego. El número (appId) es el que
// sale en la URL de su página: store.steampowered.com/app/1245620/ELDEN_RING/
// private fuera de una clase: solo se puede usar en este archivo.
private fun steam(appId: Int) =
    "https://cdn.cloudflare.steamstatic.com/steam/apps/$appId/header.jpg"

/**
 * Los juegos de muestra, para tener algo que enseñar en la lista.
 * Desde la UD06 la colección empieza VACÍA: estos juegos se meten en la base
 * de datos con la opción de menú «Engadir xogos de mostra».
 *
 * object: una clase de la que solo hay UN ejemplar, que se usa por su nombre
 * (MeusXogos.xogos) sin crearlo con ().
 * Plataformas: 0 PC · 1 Consola · 2 Portátil · 3 Móbil
 *
 * Extra carátulas: el último parámetro es la URL. GTA VI y Minecraft no están
 * en Steam: se quedan sin carátula (null) y enseñan el icono gris.
 */
object MeusXogos {
    val xogos = listOf(
        Xogo(1, "Elden Ring", 0, 120, true, steam(1245620)),
        Xogo(2, "Grand Theft Auto VI", 1, 0, false),
        Xogo(3, "Satisfactory", 0, 210, false, steam(526870)),
        Xogo(4, "Red Dead Redemption 2", 1, 85, true, steam(1174180)),
        Xogo(5, "Outer Wilds", 0, 22, true, steam(753640)),
        Xogo(6, "Baldur's Gate 3", 0, 150, false, steam(1086940)),
        Xogo(7, "Minecraft", 0, 400, false),
        Xogo(8, "Balatro", 3, 60, false, steam(2379780)),
        Xogo(9, "Mindustry", 0, 45, false, steam(1127400)),
        Xogo(10, "Bloons TD 6", 3, 80, false, steam(960090)),
        Xogo(11, "Hollow Knight", 2, 48, true, steam(367520)),
        Xogo(12, "Factorio", 0, 300, false, steam(427520)),
        Xogo(13, "Stardew Valley", 2, 95, true, steam(413150)),
        Xogo(14, "Hades", 2, 55, true, steam(1145360)),
        Xogo(15, "Terraria", 0, 130, true, steam(105600)),
        Xogo(16, "Slay the Spire", 3, 70, false, steam(646570)),
        Xogo(17, "The Witcher 3", 1, 110, true, steam(292030)),
        Xogo(18, "Celeste", 2, 18, true, steam(504230)),
        Xogo(19, "Vampire Survivors", 3, 25, true, steam(1794680)),
        Xogo(20, "Subnautica", 0, 40, true, steam(264710))
    )
}
