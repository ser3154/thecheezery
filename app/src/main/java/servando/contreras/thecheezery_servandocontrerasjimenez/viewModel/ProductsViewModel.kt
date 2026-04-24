package servando.contreras.thecheezery_servandocontrerasjimenez.viewModel

import android.content.Context
import android.view.View
import android.widget.Toast
import androidx.lifecycle.ViewModel
import servando.contreras.thecheezery_servandocontrerasjimenez.data.DatabaseHelper
import servando.contreras.thecheezery_servandocontrerasjimenez.data.ProductDAO
import servando.contreras.thecheezery_servandocontrerasjimenez.domain.Product

class ProductsViewModel(databaseHelper: DatabaseHelper, context: Context) : ViewModel(){
    val dao = ProductDAO(databaseHelper)
    val contextLocal = context

    fun onSaveProduct(name: String, price: Float, image: String, description: String){
        val product = Product(name = name, price = price, image = image, description = description)
        val idNewProduct = dao.insertProduct(product)
        if (idNewProduct == -1L){
            Toast.makeText(contextLocal, "Hubo un error al guardar", Toast.LENGTH_SHORT).show()
        }else{
            Toast.makeText(contextLocal, "Producto Guardado", Toast.LENGTH_SHORT).show()
        }
    }




}