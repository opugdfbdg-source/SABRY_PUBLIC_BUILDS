package com.sabry.mycardsedu

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Database
import androidx.room.RoomDatabase

@Entity(tableName = "groups")
data class Group(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val cardCount: Int = 0
)

@Entity(tableName = "cards")
data class Card(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val question: String,
    val answer: String,
    val groupId: Long
)

@Database(entities = [Group::class, Card::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun groupDao(): GroupDao
    abstract fun cardDao(): CardDao
}

@Dao
interface GroupDao {
    @Insert
    suspend fun insert(group: Group)

    @Delete
    suspend fun delete(group: Group)

    @Query("SELECT * FROM groups")
    suspend fun getAll(): List<Group>

    @Query("SELECT COUNT(*) FROM cards WHERE groupId = :groupId")
    suspend fun getCardCount(groupId: Long): Int
}

@Dao
interface CardDao {
    @Insert
    suspend fun insert(card: Card)

    @Delete
    suspend fun delete(card: Card)

    @Query("SELECT * FROM cards")
    suspend fun getAll(): List<Card>

    @Query("SELECT * FROM cards WHERE groupId = :groupId")
    suspend fun getByGroup(groupId: Long): List<Card>
}
