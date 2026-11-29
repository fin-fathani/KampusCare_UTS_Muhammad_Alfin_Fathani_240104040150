package id.ac.uinantasari.kampuscare.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Catatan::class], version = 1, exportSchema = true)
abstract class AppDatabase : RoomDatabase() {
    abstract fun catatanDao(): CatatanDao
    companion object {
        @Volatile private var instance: AppDatabase? = null
        fun get(context: Context): AppDatabase = instance ?: synchronized(this) {
            instance ?: Room.databaseBuilder(context.applicationContext, AppDatabase::class.java, "kampuscare.db")
                .build().also { instance = it }
        }
    }
}
