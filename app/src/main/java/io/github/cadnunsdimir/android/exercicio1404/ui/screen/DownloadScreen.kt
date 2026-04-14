package io.github.cadnunsdimir.android.exercicio1404.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import io.github.cadnunsdimir.android.exercicio1404.ui.DownloadViewModel
import io.github.cadnunsdimir.android.exercicio1404.ui.component.Form
import io.github.cadnunsdimir.android.exercicio1404.ui.component.ImageList

@Composable
fun DownloadScreen(viewModel: DownloadViewModel = viewModel()) {
    val files = viewModel.files.collectAsStateWithLifecycle()
    Column(modifier = Modifier.fillMaxWidth()) {
        Form {
            viewModel.download(it)
        }
        ImageList(files.value)
    }

}