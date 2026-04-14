package io.github.cadnunsdimir.android.exercicio1404.app

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class DownloadedFile(
    @PrimaryKey(autoGenerate = true)
    val id: Int? = null,
    val fileName: String,
    val filePath: String
)