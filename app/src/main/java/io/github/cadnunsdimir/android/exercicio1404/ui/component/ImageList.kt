package io.github.cadnunsdimir.android.exercicio1404.ui.component

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import coil3.compose.AsyncImage
import io.github.cadnunsdimir.android.exercicio1404.app.db.DownloadedFile

@Composable
fun ImageList(files: List<DownloadedFile>) {
    LazyColumn {
        items(files){
            AsyncImage(
                model = it.filePath,
                contentDescription = it.fileName,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}