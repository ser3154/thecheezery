package servando.contreras.thecheezery_servandocontrerasjimenez

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import servando.contreras.thecheezery_servandocontrerasjimenez.components.ProductForm
import servando.contreras.thecheezery_servandocontrerasjimenez.data.CombosDAO
import servando.contreras.thecheezery_servandocontrerasjimenez.data.DatabaseHelper
import servando.contreras.thecheezery_servandocontrerasjimenez.data.ProductDAO
import servando.contreras.thecheezery_servandocontrerasjimenez.domain.Combo
import servando.contreras.thecheezery_servandocontrerasjimenez.domain.Product
import servando.contreras.thecheezery_servandocontrerasjimenez.screens.AddComboScreen
import servando.contreras.thecheezery_servandocontrerasjimenez.screens.MenuScreen
import servando.contreras.thecheezery_servandocontrerasjimenez.screens.showProducts
import servando.contreras.thecheezery_servandocontrerasjimenez.screens.WelcomeScreen
import servando.contreras.thecheezery_servandocontrerasjimenez.ui.theme.TheCheezery_ServandoContrerasJimenezTheme
import servando.contreras.thecheezery_servandocontrerasjimenez.viewModel.ProductsViewModel


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val dbHelper = DatabaseHelper(this)
        val dao = ProductDAO(dbHelper)
        val combosDAO = CombosDAO(dbHelper)
        val viewModel = ProductsViewModel(dao, this)

        setContent {
            TheCheezery_ServandoContrerasJimenezTheme {
                var currentScreen by remember { mutableStateOf("welcome") }
                var selectedType by remember { mutableStateOf("") }

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding)) {
                        when (currentScreen) {
                            "welcome" -> WelcomeScreen(
                                onGetStarted = { currentScreen = "menu" }
                            )

                            "menu" -> MenuScreen(
                                onHotDrinks = {
                                    selectedType = "Hot drinks"
                                    viewModel.getProductsByType("Hot drinks")
                                    currentScreen = "products"
                                },
                                onColdDrinks = {
                                    selectedType = "Cold drinks"
                                    viewModel.getProductsByType("Cold drinks")
                                    currentScreen = "products"
                                },
                                onSalties = {
                                    selectedType = "Salties"
                                    viewModel.getProductsByType("Salties")
                                    currentScreen = "products"
                                },
                                onSweets = {
                                    selectedType = "Sweets"
                                    viewModel.getProductsByType("Sweets")
                                    currentScreen = "products"
                                },
                                onCombos = { currentScreen = "combos" },
                                onAddProduct = { currentScreen = "addProduct" }
                            )

                            "products" -> showProducts(
                                viewModel = viewModel,
                                type = selectedType
                            )

                            "addProduct" -> ProductForm(
                                onSaveProduct = { name, price, image, description, type ->
                                    viewModel.saveProduct(
                                        Product(
                                            name = name,
                                            price = price,
                                            image = image,
                                            description = description,
                                            type = type
                                        )
                                    )
                                    currentScreen = "menu"
                                }
                            )

                            "combos" -> AddComboScreen(
                                viewModel = viewModel,
                                onSaveCombo = { name, price, selectedProducts ->
                                    val comboId = combosDAO.insertCombo(
                                        Combo(name = name, price = price)
                                    )
                                    selectedProducts.forEach { product ->
                                        combosDAO.insertProductCombo(comboId, product.id)
                                    }
                                    currentScreen = "menu"
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}