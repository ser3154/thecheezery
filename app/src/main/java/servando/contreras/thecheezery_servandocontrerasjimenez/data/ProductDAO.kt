package servando.contreras.thecheezery_servandocontrerasjimenez.data

import android.content.ContentValues
import servando.contreras.thecheezery_servandocontrerasjimenez.domain.Product


class ProductDAO (private val dbHelper: DatabaseHelper){
    fun insertProduct(product: Product): Long{
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put(CheezeryContract.ProductsEntry.COLUMN_NAME, product.name)
            put(CheezeryContract.ProductsEntry.COLUMN_PRICE, product.price)
            put(CheezeryContract.ProductsEntry.COLUMN_DESCRIPTION, product.description)
            put(CheezeryContract.ProductsEntry.COLUMN_IMAGE, product.image)
            put(CheezeryContract.ProductsEntry.COLUMN_TYPE, product.type)
        }
        return db.insert(CheezeryContract.ProductsEntry.TABLE_NAME, null, values)
    }

    fun getAllProducts(): List<Product> {
        val db = dbHelper.readableDatabase
        val cursor = db.query(
            CheezeryContract.ProductsEntry.TABLE_NAME,
            arrayOf(
                CheezeryContract.ProductsEntry.COLUMN_ID,
                CheezeryContract.ProductsEntry.COLUMN_NAME,
                CheezeryContract.ProductsEntry.COLUMN_PRICE,
                CheezeryContract.ProductsEntry.COLUMN_DESCRIPTION,
                CheezeryContract.ProductsEntry.COLUMN_IMAGE,
                CheezeryContract.ProductsEntry.COLUMN_TYPE
            ),
            null, null, null, null, null
        )
        return parseProducts(cursor)
    }

    fun getProductsByType(type: String): List<Product> {
        val db = dbHelper.readableDatabase
        val cursor = db.query(
            CheezeryContract.ProductsEntry.TABLE_NAME,
            arrayOf(
                CheezeryContract.ProductsEntry.COLUMN_ID,
                CheezeryContract.ProductsEntry.COLUMN_NAME,
                CheezeryContract.ProductsEntry.COLUMN_PRICE,
                CheezeryContract.ProductsEntry.COLUMN_DESCRIPTION,
                CheezeryContract.ProductsEntry.COLUMN_IMAGE,
                CheezeryContract.ProductsEntry.COLUMN_TYPE
            ),
            "${CheezeryContract.ProductsEntry.COLUMN_TYPE} = ?",
            arrayOf(type),
            null, null, null
        )
        return parseProducts(cursor)
    }

    fun getProductById(productId: Int): Product? {
        val db = dbHelper.readableDatabase
        val cursor = db.query(
            CheezeryContract.ProductsEntry.TABLE_NAME,
            arrayOf(
                CheezeryContract.ProductsEntry.COLUMN_ID,
                CheezeryContract.ProductsEntry.COLUMN_NAME,
                CheezeryContract.ProductsEntry.COLUMN_PRICE,
                CheezeryContract.ProductsEntry.COLUMN_DESCRIPTION,
                CheezeryContract.ProductsEntry.COLUMN_IMAGE,
                CheezeryContract.ProductsEntry.COLUMN_TYPE
            ),
            "${CheezeryContract.ProductsEntry.COLUMN_ID} = ?",
            arrayOf(productId.toString()),
            null, null, null
        )
        val product: Product? = cursor.use {
            if (it.moveToFirst()) {
                val id = it.getInt(it.getColumnIndexOrThrow(CheezeryContract.ProductsEntry.COLUMN_ID))
                val name = it.getString(it.getColumnIndexOrThrow(CheezeryContract.ProductsEntry.COLUMN_NAME))
                val price = it.getFloat(it.getColumnIndexOrThrow(CheezeryContract.ProductsEntry.COLUMN_PRICE))
                val description = it.getString(it.getColumnIndexOrThrow(CheezeryContract.ProductsEntry.COLUMN_DESCRIPTION))
                val image = it.getString(it.getColumnIndexOrThrow(CheezeryContract.ProductsEntry.COLUMN_IMAGE))
                val type = it.getString(it.getColumnIndexOrThrow(CheezeryContract.ProductsEntry.COLUMN_TYPE))
                Product(id, name, price, image, description, type)
            } else {
                null
            }
        }
        return product
    }

    private fun parseProducts(cursor: android.database.Cursor): List<Product> {
        val products = mutableListOf<Product>()
        with(cursor) {
            while (moveToNext()) {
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