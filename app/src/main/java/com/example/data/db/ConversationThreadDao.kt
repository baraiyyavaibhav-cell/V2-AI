package com.example.data.db

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ConversationThreadDao {
    @Query("SELECT * FROM conversation_threads ORDER BY timestamp DESC")
    fun getAllThreads(): Flow<List<ConversationThreadEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertThread(thread: ConversationThreadEntity): Long

    @Delete
    suspend fun deleteThread(thread: ConversationThreadEntity)
}
