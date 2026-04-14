package io.github.cadnunsdimir.android.exercicio1404.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.application
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import io.github.cadnunsdimir.android.exercicio1404.app.DatabaseProvider
import io.github.cadnunsdimir.android.exercicio1404.app.DownloadedFile
import io.github.cadnunsdimir.android.exercicio1404.app.file.ImageStoreManager
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class DownloadViewModel(application: Application): AndroidViewModel(application) {
    val imageStoreManager = ImageStoreManager(application)
    val repository = DatabaseProvider.getDatabase(application).dowloadedFileRepository()
    val files = repository.reactiveToList().stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        emptyList()
    )

    fun download(url: String) {
        viewModelScope.launch(Dispatchers.IO) {
            val filePath = imageStoreManager.downloadAndSaveImage(url)
            filePath?.let {
                val file = DownloadedFile(
                    filePath = it,
                    fileName = url.split("/").last()
                )
                repository.insert(file)
            }
        }
    }


}