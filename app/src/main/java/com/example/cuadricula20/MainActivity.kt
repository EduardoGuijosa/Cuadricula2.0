package com.example.cuadricula20

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.cuadricula20.data.DataSource
import com.example.cuadricula20.model.Topic
import com.example.cuadricula20.ui.theme.Cuadricula20Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Cuadricula20Theme {
                // Surface es un contenedor que aplica color de fondo y estilos
                Surface (modifier = Modifier
                    .fillMaxSize()// Ocupa todo el tamaño disponible
                    .statusBarsPadding(),// Agrega espacio para la barra de estado

                    color = MaterialTheme.colorScheme.background// Usa el color de fondo del tema

                ){
                    // Llama a la funcion composable TopicGrid con padding
                    TopicGrid(
                        modifier = Modifier.padding(
                            start = dimensionResource(R.dimen.padding_small),
                            top = dimensionResource(R.dimen.padding_small),
                            end = dimensionResource(R.dimen.padding_small),
                        )
                    )
                }
            }
        }
    }
}

@Composable
fun TopicGrid(modifier: Modifier = Modifier) {
    LazyVerticalGrid(//muestra una cuadrícula de tarjetas de temas
        columns = GridCells.Fixed(2),// Define 2 columnas fijas
        verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_small)),//Espaciado vertical entre elementos
        horizontalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_small)),//Espaciado horizontal entre elementos
        modifier = modifier// Aplica el modificador recibido
    ) {
        // Itera sobre la lista de temas y crea una tarjeta para cada uno
        items(DataSource.topics) { topic ->
            TopicCard(topic)
        }
    }
}

@Composable
fun TopicCard(topic: Topic, modifier: Modifier = Modifier){// representa una tarjeta individual de tema
    Card {
        Row {
            Box {// Contenedor para la imagen del tema
                Image(
                    painter = painterResource(id = topic.imageRes),// Carga la imagen desde recursos
                    contentDescription = null,// No se proporciona descripción
                    modifier = modifier
                        .size(width = 68.dp, height = 68.dp)// Tamaño fijo de la imagen
                        .aspectRatio(1f),// Mantiene proporción 1:1
                    contentScale = ContentScale.Crop// Recorta la imagen para llenar el espacio
                )
            }
            // Contenedor para el texto y el ícono
            Column {
                Text(// Muestra el nombre del tema
                    text = stringResource(id = topic.name),// Obtiene el texto desde recursos
                    style = MaterialTheme.typography.bodyMedium,// Aplica estilo tipográfico
                    modifier = Modifier.padding(
                        start = dimensionResource(R.dimen.padding_medium),
                        top = dimensionResource(R.dimen.padding_medium),
                        end = dimensionResource(R.dimen.padding_medium),
                        bottom = dimensionResource(R.dimen.padding_small)
                    )
                )
                // Fila con ícono y número de cursos disponibles
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        painter = painterResource(R.drawable.ic_grain),// Ícono de recurso
                        contentDescription = null,
                        modifier = Modifier
                            .padding(start = dimensionResource(R.dimen.padding_medium))
                    )
                    Text(
                        text = topic.availableCourses.toString(),// Muestra número de cursos
                        style = MaterialTheme.typography.labelMedium,// Estilo de texto pequeño
                        modifier = Modifier.padding(start = dimensionResource(R.dimen.padding_small))
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TopicPreview() {
    TopicGrid()
}
/* ¿Qué son algunos conceptos clave?
- Composable: Función que define una parte de la UI en Jetpack Compose.
- Modifier: Permite aplicar estilos, tamaños, padding, etc. a los elementos.
- Surface: Componente que aplica fondo y eleva contenido.
- LazyVerticalGrid: Lista en forma de cuadrícula que carga elementos de forma eficiente.
- Card: Componente visual con sombra y bordes redondeados.
- Image/Icon/Text: Elementos básicos de UI.
- dimensionResource: Obtiene valores de dimensiones definidos en res/values/dimens.xml.

Parametros de medifire(
start: Izquierda (en idiomas LTR como español e inglés)
top: Parte superior
end: Derecha (en idiomas LTR)
bottom: Parte inferior

Qué es dimensionResource(R.dimen.padding_medium)?
Jetpack Compose permite usar valores definidos en archivos XML de recursos, como res/values/dimens.xml.
Esto es útil para mantener consistencia en el diseño.
¿Cómo se usa?
dimensionResource(R.dimen.padding_medium)
Esto busca el valor definido en dimens.xml:
<resources>
    <dimen name="padding_medium">16dp</dimen>
</resources>
Si no defines ese valor, Android Studio te marcará error. Por eso tuviste que crear ese valor manualmente en dimens.xml.

 */