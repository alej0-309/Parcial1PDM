package com.example.parcial1pdm.ui.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage

/*
* Pantalla 1: Menú
• Mostrar la lista completa de productos disponibles en una lista vertical desplazable.
• Cada producto debe mostrar su imagen cargada desde una URL, su nombre y su
precio.
• El contenedor completo de cada producto debe ser clickeable. Al tocarlo, el producto se
agrega a la orden.
• Si el producto ya existe en la orden, tocarlo nuevamente debe aumentar la cantidad en
uno, no duplicar el item.
• Cada producto debe mostrar de forma visible la cantidad que el cliente lleva agregada
de ese producto en la orden actual. Si no se ha agregado ninguno, no debe mostrarse
nada o debe mostrarse en cero.
• Debe existir una forma visible y accesible para navegar a la pantalla de la orden,
indicando la cantidad total de items que contiene.
* */

data class Producto(
    val id: Int,
    val nombre: String,
    val precio: Double,
    val imagenUrl: String,
    val tipo: TipoProducto
)

enum class TipoProducto {
    PUPUSA,
    BEBIDA
}

@Preview(showBackground = true)
@Composable
fun MainMenu() {

    val pupusaImg =
        "https://comedera.com/wp-content/uploads/sites/9/2023/05/Pupusas-de-queso-shutterstock_1803502444.jpg"
    val cafeImg = "https://i.blogs.es/139e0f/cafe-americano2/840_560.jpeg"
    val chocoImg =
        "https://cocinaconcoqui.com/wp-content/uploads/2025/12/chocolate-caliente-casero-500x500.jpg"
    val cocaImg =
        "https://d23esi1h40dfmi.cloudfront.net/wp-content/uploads/2025/08/01124509/00732.jpg"

    val menu = listOf(
        Producto(1, "Pupusa de queso", 0.75, pupusaImg, TipoProducto.PUPUSA),
        Producto(2, "Pupusa de frijol con queso", 0.75, pupusaImg, TipoProducto.PUPUSA),
        Producto(3, "Pupusa revuelta", 1.00, pupusaImg, TipoProducto.PUPUSA),
        Producto(4, "Pupusa de chicharrón", 1.00, pupusaImg, TipoProducto.PUPUSA),
        Producto(5, "Pupusa de loroco con queso", 1.00, pupusaImg, TipoProducto.PUPUSA),
        Producto(6, "Pupusa de ayote", 0.75, pupusaImg, TipoProducto.PUPUSA),
        Producto(7, "Pupusa de espinaca", 0.85, pupusaImg, TipoProducto.PUPUSA),
        Producto(8, "Pupusa de jalapeño con queso", 1.00, pupusaImg, TipoProducto.PUPUSA),
        Producto(9, "Café", 1.00, cafeImg, TipoProducto.BEBIDA),
        Producto(10, "Chocolate", 1.50, chocoImg, TipoProducto.BEBIDA),
        Producto(11, "Coca-Cola", 1.25, cocaImg, TipoProducto.BEBIDA)
    )

    val order = remember{ mutableStateMapOf<Int, Int>() }
    val totalItems = order.values.sum()

    Column {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable {

                }
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = "Ver orden")
            Text(text = "Items: $totalItems")
        }
        LazyColumn {
            items(menu) { producto ->

                val cantidad = order[producto.id] ?: 0
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            order[producto.id] = cantidad + 1
                        }
                        .padding(16.dp)
                ) {
                    AsyncImage(
                        model = producto.imagenUrl,
                        modifier = Modifier.size(40.dp),
                        contentDescription = "Holi"
                    )
                    Spacer(modifier = Modifier.width(16.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(text = producto.nombre)
                        Text(text = "$${producto.precio}")
                    }
                    if (cantidad > 0) {
                        Text(
                            text = "x$cantidad",
                            modifier = Modifier.align(Alignment.CenterVertically)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun OrderScreen() {

}