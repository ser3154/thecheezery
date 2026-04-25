package servando.contreras.thecheezery_servandocontrerasjimenez.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import servando.contreras.thecheezery_servandocontrerasjimenez.R
import servando.contreras.thecheezery_servandocontrerasjimenez.domain.Product
import androidx.compose.foundation.lazy.items
import androidx.compose.ui.unit.dp
import servando.contreras.thecheezery_servandocontrerasjimenez.components.ProductForm
import servando.contreras.thecheezery_servandocontrerasjimenez.viewModel.ProductsViewModel

@Composable
fun showProducts(viewModel: ProductsViewModel, type: String){
    Column{
        Text(text = type, fontSize = 24.sp)
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(viewModel.productsListState){product ->
                ProductItem(product)
            }
        }
    }
}

@Composable
fun ProductItem(product: Product){
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
        Image(painterResource(R.drawable.muffin), contentDescription = "muffin")
        Column(modifier = Modifier.fillMaxWidth(0.7f)) {
            Text("${product.name}")
            Text("${product.description}")
        }
        Text("$${product.price}")
    }
}



@Preview(showBackground = true)
@Composable
fun ShowProductsPreview() {
    val fakeProducts = listOf(
        Product(1, "Muffin", 45f, "muffin", "Delicious muffin"),
        Product(2, "Latte", 55f, "latte", "Hot latte"),
    )
    Column {
        fakeProducts.forEach { product ->
            ProductItem(product)
        }
    }
}