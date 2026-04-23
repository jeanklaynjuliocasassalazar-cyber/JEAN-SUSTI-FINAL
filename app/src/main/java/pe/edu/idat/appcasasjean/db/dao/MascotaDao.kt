package pe.edu.idat.appcasasjean.db.dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import pe.edu.idat.appcasasjean.db.entity.MascotaEntity

@Dao
interface MascotaDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insertar(mascota: MascotaEntity)

    @Query("SELECT * FROM tbljean WHERE codigo = :codigo LIMIT 1")
    fun buscarPorCodigo(codigo: String): MascotaEntity?

    @Query("SELECT * FROM tbljean ORDER BY codigo ASC")
    fun listarMascotas(): LiveData<List<MascotaEntity>>
}