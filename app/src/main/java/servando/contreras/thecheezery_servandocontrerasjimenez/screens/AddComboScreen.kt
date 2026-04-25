package servando.contreras.thecheezery_servandocontrerasjimenez.screens

import android.R
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import servando.contreras.thecheezery_servandocontrerasjimenez.domain.Combo
import servando.contreras.thecheezery_servandocontrerasjimenez.viewModel.ProductsViewModel
import servando.contreras.thecheezery_servandocontrerasjimenez.domain.Product

@Composable
fun AddComboScreen(viewModel: ProductsViewModel, onSaveCombo: (name: String, price: Float, selectedProducts: List<Product>) -> Unit){
    var name by remember { mutableStateOf("") }
    var priceField by remember { mutableStateOf("") }
    var selectedProducts by remember { mutableStateOf(listOf<Product>()) }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Text("Add Combo", fontSize = 30.sp)
        Spacer(Modifier.height(16.dp))

        OutlinedTextField(value = name, onValueChange = {name = it},
            label = {Text("Combo name")},
            modifier = Modifier.fillMaxWidth())

        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            value = priceField,
            onValueChange = {priceField = it},
            label = {Text("Price")},
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(16.dp))

        Text("Select products", fontSize = 18.sp)
        Spacer(Modifier.height(8.dp))

        LazyColumn(modifier = Modifier.weight(1f)) {
            items(viewModel.productsListState){ product ->
                Row(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp), verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = selectedProducts.contains(product),
                        onCheckedChange = {checked ->
                            selectedProducts = if (checked){
                                selectedProducts + product
                            } else {
                                selectedProducts - product
                            }
                        })
                    Text(text = "${product.name} - $${product.price}")
                }
            }
        }
        Spacer(Modifier.height(16.dp))

        Button(onClick = {onSaveCombo(name, priceField.toFloatOrNull() ?: 0f, selectedProducts)}, modifier = Modifier.fillMaxWidth()) {
            Text("Save Combo")
        }
    }
}