package com.sabry.flashcards

import android.content.Context
import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "items")
data class Flashcard(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val question: String = "",
    val answer: String = "",
    val group: String = "",
    val createdAt: Long = System.currentTimeMillis()
)

data class CatTotal(val name: String, val total: Double, val count: Int)

@Dao
interface ItemDao {
    @Query("SELECT * FROM items ORDER BY createdAt DESC")
    fun all(): Flow<List<Flashcard>>

    @Query("SELECT * FROM items WHERE id = :id")
    suspend fun get(id: Long): Flashcard?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(item: Flashcard): Long

    @Delete
    suspend fun delete(item: Flashcard)

    @Query("SELECT group AS name, CAST(COUNT(*) AS REAL) AS total, COUNT(*) AS count FROM items GROUP BY group ORDER BY total DESC")
    fun byCategory(): Flow<List<CatTotal>>
}

@Database(entities = [Flashcard::class], version = 1, exportSchema = false)
abstract class AppDb : RoomDatabase() {
    abstract fun items(): ItemDao

    companion object {
        @Volatile private var inst: AppDb? = null
        fun get(ctx: Context): AppDb = inst ?: synchronized(this) {
            inst ?: Room.databaseBuilder(ctx.applicationContext, AppDb::class.java, "app.db").build().also { inst = it }
        }
    }
}
