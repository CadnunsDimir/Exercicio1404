package io.github.cadnunsdimir.android.exercicio1404.app.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [DownloadedFile::class], version = 1)
abstract class LocalDatabase: RoomDatabase() {
    abstract fun dowloadedFileRepository(): DownloadedFileRepository
}

object DatabaseProvider {
    @Volatile
    private var INSTANCE: LocalDatabase? = null

    fun getDatabase(context: Context): LocalDatabase {
        return INSTANCE ?: synchronized(this) {
            val instance = Room.databaseBuilder(
                context,
                LocalDatabase::class.java,
                "database"
            ).build()

            INSTANCE = instance
            instance
        }
    }
}