package servando.contreras.thecheezery_servandocontrerasjimenez.data.database.dao

import androidx.room.*
import servando.contreras.thecheezery_servandocontrerasjimenez.data.database.entity.ProductComboEntity

@Dao
interface ProductComboDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProductCombo(productCombo: ProductComboEntity): Long

    @Delete
    suspend fun deleteProductCombo(productCombo: ProductComboEntity)

    @Query("DELETE FROM ProductsCombo WHERE idCombo = :comboId")
    suspend fun deleteAllProductsFromCombo(comboId: Int)
}