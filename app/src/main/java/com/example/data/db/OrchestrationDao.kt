package com.example.data.db

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface OrchestrationDao {
    @Query("SELECT * FROM orchestrations ORDER BY timestamp DESC")
    fun getAllOrchestrations(): Flow<List<OrchestrationEntity>>

    @Query("SELECT * FROM orchestrations WHERE isFavorite = 1 ORDER BY timestamp DESC")
    fun getFavoriteOrchestrations(): Flow<List<OrchestrationEntity>>

    @Query("SELECT * FROM orchestrations WHERE queryText LIKE '%' || :searchQuery || '%' OR cognitiveSynthesisJson LIKE '%' || :searchQuery || '%' ORDER BY timestamp DESC")
    fun searchOrchestrations(searchQuery: String): Flow<List<OrchestrationEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrchestration(entity: OrchestrationEntity): Long

    @Update
    suspend fun updateOrchestration(entity: OrchestrationEntity)

    @Delete
    suspend fun deleteOrchestration(entity: OrchestrationEntity)

    @Query("DELETE FROM orchestrations")
    suspend fun clearAll()
}
