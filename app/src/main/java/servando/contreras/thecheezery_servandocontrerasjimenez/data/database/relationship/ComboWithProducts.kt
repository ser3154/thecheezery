package servando.contreras.thecheezery_servandocontrerasjimenez.data.database.relationship

import androidx.room.Embedded
import androidx.room.Junction
import androidx.room.Relation
import servando.contreras.thecheezery_servandocontrerasjimenez.data.database.entity.ComboEntity
import servando.contreras.thecheezery_servandocontrerasjimenez.data.database.entity.ProductComboEntity
import servando.contreras.thecheezery_servandocontrerasjimenez.data.database.entity.ProductEntity

data class ComboWithProducts(
    @Embedded
    val combo: ComboEntity,

    @Relation(
        parentColumn = "idCombo",
        entityColumn = "idProduct",
        associateBy = Junction(
            value = ProductComboEntity::class,
            parentColumn = "idCombo",
            entityColumn = "idProduct"
        )
    )
    val products: List<ProductEntity>
)