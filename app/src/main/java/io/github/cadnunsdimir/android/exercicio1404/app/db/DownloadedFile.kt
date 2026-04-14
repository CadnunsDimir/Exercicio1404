package io.github.cadnunsdimir.android.exercicio1404.app.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class DownloadedFile(
    @PrimaryKey(autoGenerate = true)
    val id: Int? = null,
    val fileName: String,
    val filePath: String
)