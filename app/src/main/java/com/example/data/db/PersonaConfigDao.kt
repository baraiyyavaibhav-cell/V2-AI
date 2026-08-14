package com.example.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface PersonaConfigDao {
    @Query("SELECT * FROM persona_configs")
    fun getAllPersonaConfigs(): Flow<List<PersonaConfigEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun savePersonaConfig(config: PersonaConfigEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveAllPersonaConfigs(configs: List<PersonaConfigEntity>)
}
