package servando.contreras.thecheezery_servandocontrerasjimenez.data.database.dao

import androidx.room.*
import kotlinx.coroutines.flow.Flow
import servando.contreras.thecheezery_servandocontrerasjimenez.data.database.entity.ComboEntity
import servando.contreras.thecheezery_servandocontrerasjimenez.data.database.relationship.ComboWithProducts

@Dao
interface ComboDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCombo(combo: ComboEntity): Long

    @Update
    suspend fun updateCombo(combo: ComboEntity)

    @Delete
    suspend fun deleteCombo(combo: ComboEntity)

    @Query("SELECT * FROM Combos")
    fun getAllCombos(): Flow<List<ComboEntity>>

    @Transaction
    @Query("SELECT * FROM Combos")
    fun getAllCombosWithProducts(): Flow<List<ComboWithProducts>>
}