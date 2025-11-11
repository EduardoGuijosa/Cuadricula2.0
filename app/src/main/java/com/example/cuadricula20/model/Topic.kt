// Paquete que contiene las clases del modelo de datos de la app
package com.example.cuadricula20.model

// Anotación que indica que el valor debe ser un recurso de tipo drawable (imagen)
import androidx.annotation.DrawableRes

// Anotación que indica que el valor debe ser un recurso de tipo string (texto)
import androidx.annotation.StringRes

// Clase de datos que representa un tema (topic) en la cuadrícula
data class Topic(
    @StringRes val name: Int,           // ID del recurso de texto (nombre del tema)
    val availableCourses: Int,          // Número de cursos disponibles para ese tema
    @DrawableRes val imageRes: Int      // ID del recurso de imagen asociado al tema
)
/*
¿Qué es una data class?
Una data class en Kotlin se usa para representar modelos de datos. Automáticamente genera:
- equals() y hashCode() para comparar objetos
- toString() para imprimirlos fácilmente
- copy() para duplicarlos con cambios
- componentN() para desestructurar

¿Qué hacen las anotaciones @StringRes y @DrawableRes?
Estas anotaciones son verificaciones en tiempo de compilación que aseguran que los valores que pasas sean del tipo correcto:
- @StringRes: garantiza que name sea un ID de recurso de texto (R.string.algo)
- @DrawableRes: garantiza que imageRes sea un ID de imagen (R.drawable.algo)
Esto ayuda a evitar errores como pasar un número cualquiera en lugar de un recurso válido.

 */