// Paquete que contiene las clases relacionadas con los datos de la app
package com.example.cuadricula20.data

// Importa los recursos definidos en res/values/strings.xml y res/drawable
import com.example.cuadricula20.R

// Importa el modelo Topic, que representa un tema con nombre, número de cursos e imagen
import com.example.cuadricula20.model.Topic

// Objeto singleton que actúa como fuente de datos estáticos para la app
object DataSource {

    // Lista de temas disponibles, cada uno representado por un objeto Topic
    val topics = listOf(
        // Cada Topic recibe:
        // - Un ID de string (nombre del tema)
        // - Un número entero (cantidad de cursos disponibles)
        // - Un ID de imagen (recurso drawable asociado al tema)
        Topic(R.string.architecture, 58, R.drawable.architecture),
        Topic(R.string.crafts, 121, R.drawable.crafts),
        Topic(R.string.business, 78, R.drawable.business),
        Topic(R.string.culinary, 118, R.drawable.culinary),
        Topic(R.string.design, 423, R.drawable.design),
        Topic(R.string.fashion, 92, R.drawable.fashion),
        Topic(R.string.film, 165, R.drawable.film),
        Topic(R.string.gaming, 164, R.drawable.gaming),
        Topic(R.string.drawing, 326, R.drawable.drawing),
        Topic(R.string.lifestyle, 305, R.drawable.lifestyle),
        Topic(R.string.music, 212, R.drawable.music),
        Topic(R.string.painting, 172, R.drawable.painting),
        Topic(R.string.photography, 321, R.drawable.photography),
        Topic(R.string.tech, 118, R.drawable.tech)
    )
}
//- R.string.architecture: Referencia a un texto definido en res/values/strings.xml.
//- R.drawable.architecture: Referencia a una imagen en res/drawable.