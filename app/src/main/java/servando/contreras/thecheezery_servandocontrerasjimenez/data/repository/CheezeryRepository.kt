package servando.contreras.thecheezery_servandocontrerasjimenez.data.repository

import kotlinx.coroutines.flow.Flow
import servando.contreras.thecheezery_servandocontrerasjimenez.data.database.AppDatabase
import servando.contreras.thecheezery_servandocontrerasjimenez.data.database.entity.ComboEntity
import servando.contreras.thecheezery_servandocontrerasjimenez.data.database.entity.ProductComboEntity
import servando.contreras.thecheezery_servandocontrerasjimenez.data.database.entity.ProductEntity
import servando.contreras.thecheezery_servandocontrerasjimenez.data.database.relationship.ComboWithProducts

class CheezeryRepository(private val database: AppDatabase) {

    suspend fun insertProduct(product: ProductEntity): Long =
        database.productDao().insertProduct(product)

    fun getAllProducts(): Flow<List<ProductEntity>> =
        database.productDao().getAllProducts()

    suspend fun getProductById(id: Int): ProductEntity? =
        database.productDao().getProductById(productId = id)

    fun getProductsByType(type: String): Flow<List<ProductEntity>> =
        database.productDao().getProductsByType(type)

    suspend fun updateProduct(product: ProductEntity) =
        database.productDao().updateProduct(product)

    suspend fun deleteProduct(product: ProductEntity) =
        database.productDao().deleteProduct(product)

    suspend fun insertCombo(combo: ComboEntity): Long =
        database.comboDao().insertCombo(combo)

    fun getAllCombos(): Flow<List<ComboEntity>> =
        database.comboDao().getAllCombos()

    fun getAllCombosWithProducts(): Flow<List<ComboWithProducts>> =
        database.comboDao().getAllCombosWithProducts()

    suspend fun insertProductCombo(productCombo: ProductComboEntity): Long =
        database.productComboDao().insertProductCombo(productCombo)

    suspend fun deleteAllProductsFromCombo(comboId: Int) =
        database.productComboDao().deleteAllProductsFromCombo(comboId)
}