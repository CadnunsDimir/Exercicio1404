package io.github.cadnunsdimir.android.exercicio1404.app.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface DownloadedFileRepository {
    @Insert
    fun insert(file: DownloadedFile)

    @Query("select * from DownloadedFile")
    fun reactiveToList(): Flow<List<DownloadedFile>>
}
