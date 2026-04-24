package servando.contreras.thecheezery_servandocontrerasjimenez.data

import android.content.ContentValues
import servando.contreras.thecheezery_servandocontrerasjimenez.domain.Product


class ProductDAO (private val dbHelper: DatabaseHelper){
    fun insertProduct(product: Product): Long{
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put(CheezeryContract.ProductsEntry.COLUMN_IMAGE, product.name)
            put(CheezeryContract.ProductsEntry.COLUMN_PRICE, product.price)
            put(CheezeryContract.ProductsEntry.COLUMN_DESCRIPTION, product.description)
            put(CheezeryContract.ProductsEntry.COLUMN_IMAGE, product.image)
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
                CheezeryContract.ProductsEntry.COLUMN_IMAGE
            ),
            null, null, null, null, null
        )

        val products = mutableListOf<Product>()

        with(cursor) {
            while (moveToNext()) {

                val id = getInt(getColumnIndexOrThrow(CheezeryContract.ProductsEntry.COLUMN_ID))
                val name = getString(getColumnIndexOrThrow(CheezeryContract.ProductsEntry.COLUMN_NAME))
                val price = getFloat(getColumnIndexOrThrow(CheezeryContract.ProductsEntry.COLUMN_PRICE))
                val description = getString(getColumnIndexOrThrow(CheezeryContract.ProductsEntry.COLUMN_DESCRIPTION))
                val image = getString(getColumnIndexOrThrow(CheezeryContract.ProductsEntry.COLUMN_IMAGE))

                products.add(Product(id, name, price, image, description))
            }
        }

        cursor.close()
        return products
    }

    fun getProductById(productId: Int): Product?{
        val  db = dbHelper.readableDatabase
        val cursor = db.query(
            CheezeryContract.ProductsEntry.TABLE_NAME,
            arrayOf(
                CheezeryContract.ProductsEntry.COLUMN_ID,
                CheezeryContract.ProductsEntry.COLUMN_NAME,
                CheezeryContract.ProductsEntry.COLUMN_PRICE,
                CheezeryContract.ProductsEntry.COLUMN_DESCRIPTION,
                CheezeryContract.ProductsEntry.COLUMN_IMAGE
            ),
            "${CheezeryContract.ProductsEntry.COLUMN_ID} = ?",
            arrayOf(productId.toString()),
            null,null,null)

        val product: Product? = cursor.use {
            if (it.moveToFirst()){
                val id = it.getInt(it.getColumnIndexOrThrow(CheezeryContract.ProductsEntry.COLUMN_ID))
                val name = it.getString(it.getColumnIndexOrThrow(CheezeryContract.ProductsEntry.COLUMN_NAME))
                val price = it.getFloat(it.getColumnIndexOrThrow(CheezeryContract.ProductsEntry.COLUMN_PRICE))
                val description = it.getString(it.getColumnIndexOrThrow(CheezeryContract.ProductsEntry.COLUMN_DESCRIPTION))
                val image = it.getString(it.getColumnIndexOrThrow(CheezeryContract.ProductsEntry.COLUMN_IMAGE))
                Product(id, name, price, description,image)
            }else{
                null
            }
        }
        return product
    }
}