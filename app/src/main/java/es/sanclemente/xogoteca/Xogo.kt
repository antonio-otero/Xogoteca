package es.sanclemente.xogoteca


// plataforma es la posición dentro del array «plataformas» de strings.xml
data class Xogo(
    val id: Int,
    val titulo: String,
    val plataforma: Int,
    val horas: Int,
    val rematado: Boolean
)