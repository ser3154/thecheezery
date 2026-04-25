package servando.contreras.thecheezery_servandocontrerasjimenez.data

import android.content.ContentValues
import servando.contreras.thecheezery_servandocontrerasjimenez.domain.Combo
import servando.contreras.thecheezery_servandocontrerasjimenez.domain.Product

class CombosDAO(private val dbHelper: DatabaseHelper) {
    fun insertCombo(combo: Combo): Long{
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put(CheezeryContract.CombosEntry.COLUMN_NAME, combo.name)
            put(CheezeryContract.CombosEntry.COLUMN_PRICE, combo.price)
        }
        return db.insert(CheezeryContract.CombosEntry.TABLE_NAME, null, values)
    }

    fun insertProductCombo(comboId: Long, productId: Int): Long{
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put(CheezeryContract.ProductsComboEntry.COLUMN_COMBO_ID, comboId)
            put(CheezeryContract.ProductsComboEntry.COLUMN_PRODUCT_ID, productId)
        }
        return db.insert(CheezeryContract.ProductsComboEntry.TABLE_NAME,null, values)
    }

    fun getAllCombos(): List<Combo>{
        val db = dbHelper.readableDatabase
        val cursor = db.query(
            CheezeryContract.CombosEntry.TABLE_NAME,
            arrayOf(
                CheezeryContract.CombosEntry.COLUMN_ID,
                CheezeryContract.CombosEntry.COLUMN_NAME,
                CheezeryContract.CombosEntry.COLUMN_PRICE
            ),
            null,null,null,null,null
        )
        val combos = mutableListOf<Combo>()
        with(cursor){
            while (moveToNext()){
                val id = getInt(getColumnIndexOrThrow(CheezeryContract.CombosEntry.COLUMN_ID))
                val name = getString(getColumnIndexOrThrow(CheezeryContract.CombosEntry.COLUMN_NAME))
                val price = getFloat(getColumnIndexOrThrow(CheezeryContract.CombosEntry.COLUMN_PRICE))
                combos.add(Combo(id, name, price))
            }
        }
        cursor.close()
        return combos
    }

    fun getComboProducts(comboId: Int): List<Product>{
        val db =dbHelper.readableDatabase
        val cursor = db.rawQuery("""
            SELECT p.* FROM ${CheezeryContract.ProductsEntry.TABLE_NAME} p
            INNER JOIN ${CheezeryContract.ProductsComboEntry.TABLE_NAME} pc
            ON p.${CheezeryContract.ProductsEntry.COLUMN_ID} = pc.${CheezeryContract.ProductsComboEntry.COLUMN_PRODUCT_ID}
            WHERE pc.${CheezeryContract.ProductsComboEntry.COLUMN_COMBO_ID} = ?
        """.trimIndent(), arrayOf(comboId.toString()))

        val products = mutableListOf<Product>()
        with(cursor){
            while (moveToNext()){
                val id = getInt(getColumnIndexOrThrow(CheezeryContract.ProductsEntry.COLUMN_ID))
                val name = getString(getColumnIndexOrThrow(CheezeryContract.ProductsEntry.COLUMN_NAME))
                val price = getFloat(getColumnIndexOrThrow(CheezeryContract.ProductsEntry.COLUMN_PRICE))
                val description = getString(getColumnIndexOrThrow(CheezeryContract.ProductsEntry.COLUMN_DESCRIPTION))
                val image = getString(getColumnIndexOrThrow(CheezeryContract.ProductsEntry.COLUMN_IMAGE))
                val type = getString(getColumnIndexOrThrow(CheezeryContract.ProductsEntry.COLUMN_TYPE))
                products.add(Product(id, name, price, image, description, type))
            }
        }
        cursor.close()
        return products
    }
}